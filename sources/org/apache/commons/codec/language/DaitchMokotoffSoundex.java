package org.apache.commons.codec.language;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes21.dex */
public class DaitchMokotoffSoundex implements StringEncoder {
    private static final String COMMENT = "//";
    private static final String DOUBLE_QUOTE = "\"";
    private static final int MAX_LENGTH = 6;
    private static final String MULTILINE_COMMENT_END = "*/";
    private static final String MULTILINE_COMMENT_START = "/*";
    private static final String RESOURCE_FILE = "org/apache/commons/codec/language/dmrules.txt";
    private final boolean folding;
    private static final Map<Character, List<Rule>> RULES = new HashMap();
    private static final Map<Character, Character> FOLDINGS = new HashMap();

    private static final class Branch {
        private final StringBuilder builder;
        private String cachedString;
        private String lastReplacement;

        private Branch() {
            this.builder = new StringBuilder();
            this.lastReplacement = null;
            this.cachedString = null;
        }

        public Branch createBranch() {
            Branch branch = new Branch();
            branch.builder.append(toString());
            branch.lastReplacement = this.lastReplacement;
            return branch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Branch)) {
                return false;
            }
            return toString().equals(((Branch) other).toString());
        }

        public void finish() {
            while (this.builder.length() < 6) {
                this.builder.append('0');
                this.cachedString = null;
            }
        }

        public int hashCode() {
            return toString().hashCode();
        }

        public void processNextReplacement(String replacement, boolean forceAppend) {
            boolean append = this.lastReplacement == null || !this.lastReplacement.endsWith(replacement) || forceAppend;
            if (append && this.builder.length() < 6) {
                this.builder.append(replacement);
                if (this.builder.length() > 6) {
                    this.builder.delete(6, this.builder.length());
                }
                this.cachedString = null;
            }
            this.lastReplacement = replacement;
        }

        public String toString() {
            if (this.cachedString == null) {
                this.cachedString = this.builder.toString();
            }
            return this.cachedString;
        }
    }

    private static final class Rule {
        private final String pattern;
        private final String[] replacementAtStart;
        private final String[] replacementBeforeVowel;
        private final String[] replacementDefault;

        protected Rule(String pattern, String replacementAtStart, String replacementBeforeVowel, String replacementDefault) {
            this.pattern = pattern;
            this.replacementAtStart = replacementAtStart.split("\\|");
            this.replacementBeforeVowel = replacementBeforeVowel.split("\\|");
            this.replacementDefault = replacementDefault.split("\\|");
        }

        public int getPatternLength() {
            return this.pattern.length();
        }

        public String[] getReplacements(String context, boolean atStart) {
            if (atStart) {
                return this.replacementAtStart;
            }
            int nextIndex = getPatternLength();
            boolean nextCharIsVowel = nextIndex < context.length() ? isVowel(context.charAt(nextIndex)) : false;
            if (nextCharIsVowel) {
                return this.replacementBeforeVowel;
            }
            return this.replacementDefault;
        }

        private boolean isVowel(char ch) {
            return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
        }

        public boolean matches(String context) {
            return context.startsWith(this.pattern);
        }

        public String toString() {
            return String.format("%s=(%s,%s,%s)", this.pattern, Arrays.asList(this.replacementAtStart), Arrays.asList(this.replacementBeforeVowel), Arrays.asList(this.replacementDefault));
        }
    }

    static {
        InputStream rulesIS = DaitchMokotoffSoundex.class.getClassLoader().getResourceAsStream(RESOURCE_FILE);
        if (rulesIS == null) {
            throw new IllegalArgumentException("Unable to load resource: org/apache/commons/codec/language/dmrules.txt");
        }
        Scanner scanner = new Scanner(rulesIS, "UTF-8");
        parseRules(scanner, RESOURCE_FILE, RULES, FOLDINGS);
        scanner.close();
        for (Map.Entry<Character, List<Rule>> rule : RULES.entrySet()) {
            List<Rule> ruleList = rule.getValue();
            Collections.sort(ruleList, new Comparator<Rule>() { // from class: org.apache.commons.codec.language.DaitchMokotoffSoundex.1
                @Override // java.util.Comparator
                public int compare(Rule rule1, Rule rule2) {
                    return rule2.getPatternLength() - rule1.getPatternLength();
                }
            });
        }
    }

    private static void parseRules(Scanner scanner, String location, Map<Character, List<Rule>> ruleMapping, Map<Character, Character> asciiFoldings) {
        int currentLine = 0;
        boolean inMultilineComment = false;
        while (scanner.hasNextLine()) {
            currentLine++;
            String rawLine = scanner.nextLine();
            String line = rawLine;
            if (inMultilineComment) {
                if (line.endsWith(MULTILINE_COMMENT_END)) {
                    inMultilineComment = false;
                }
            } else if (line.startsWith(MULTILINE_COMMENT_START)) {
                inMultilineComment = true;
            } else {
                int cmtI = line.indexOf(COMMENT);
                if (cmtI >= 0) {
                    line = line.substring(0, cmtI);
                }
                String line2 = line.trim();
                if (line2.length() != 0) {
                    if (line2.contains("=")) {
                        String[] parts = line2.split("=");
                        if (parts.length != 2) {
                            throw new IllegalArgumentException("Malformed folding statement split into " + parts.length + " parts: " + rawLine + " in " + location);
                        }
                        String leftCharacter = parts[0];
                        String rightCharacter = parts[1];
                        if (leftCharacter.length() == 1 && rightCharacter.length() == 1) {
                            asciiFoldings.put(Character.valueOf(leftCharacter.charAt(0)), Character.valueOf(rightCharacter.charAt(0)));
                        } else {
                            throw new IllegalArgumentException("Malformed folding statement - patterns are not single characters: " + rawLine + " in " + location);
                        }
                    } else {
                        String[] parts2 = line2.split("\\s+");
                        if (parts2.length != 4) {
                            throw new IllegalArgumentException("Malformed rule statement split into " + parts2.length + " parts: " + rawLine + " in " + location);
                        }
                        try {
                            String pattern = stripQuotes(parts2[0]);
                            String replacement1 = stripQuotes(parts2[1]);
                            String replacement2 = stripQuotes(parts2[2]);
                            String replacement3 = stripQuotes(parts2[3]);
                            Rule r = new Rule(pattern, replacement1, replacement2, replacement3);
                            char patternKey = r.pattern.charAt(0);
                            List<Rule> rules = ruleMapping.get(Character.valueOf(patternKey));
                            if (rules == null) {
                                rules = new ArrayList();
                                ruleMapping.put(Character.valueOf(patternKey), rules);
                            }
                            rules.add(r);
                        } catch (IllegalArgumentException e) {
                            throw new IllegalStateException("Problem parsing line '" + currentLine + "' in " + location, e);
                        }
                    }
                }
            }
        }
    }

    private static String stripQuotes(String str) {
        if (str.startsWith(DOUBLE_QUOTE)) {
            str = str.substring(1);
        }
        if (str.endsWith(DOUBLE_QUOTE)) {
            return str.substring(0, str.length() - 1);
        }
        return str;
    }

    public DaitchMokotoffSoundex() {
        this(true);
    }

    public DaitchMokotoffSoundex(boolean folding) {
        this.folding = folding;
    }

    private String cleanup(String input) {
        StringBuilder sb = new StringBuilder();
        char[] arr$ = input.toCharArray();
        for (char ch : arr$) {
            if (!Character.isWhitespace(ch)) {
                char ch2 = Character.toLowerCase(ch);
                if (this.folding && FOLDINGS.containsKey(Character.valueOf(ch2))) {
                    ch2 = FOLDINGS.get(Character.valueOf(ch2)).charValue();
                }
                sb.append(ch2);
            }
        }
        return sb.toString();
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (!(obj instanceof String)) {
            throw new EncoderException("Parameter supplied to DaitchMokotoffSoundex encode is not of type java.lang.String");
        }
        return encode((String) obj);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String source) {
        if (source == null) {
            return null;
        }
        return soundex(source, false)[0];
    }

    public String soundex(String source) {
        String[] branches = soundex(source, true);
        StringBuilder sb = new StringBuilder();
        int index = 0;
        for (String branch : branches) {
            sb.append(branch);
            index++;
            if (index < branches.length) {
                sb.append('|');
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c6 A[LOOP:3: B:36:0x0095->B:54:0x00c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6 A[EDGE_INSN: B:77:0x00d6->B:56:0x00d6 BREAK  A[LOOP:3: B:36:0x0095->B:54:0x00c6], SYNTHETIC] */
    private String[] soundex(String source, boolean branching) {
        String input;
        char lastChar;
        int index;
        char c;
        boolean force;
        if (source == null) {
            return null;
        }
        String input2 = cleanup(source);
        Set<Branch> currentBranches = new LinkedHashSet<>();
        currentBranches.add(new Branch());
        char lastChar2 = 0;
        int index2 = 0;
        while (index2 < input2.length()) {
            char ch = input2.charAt(index2);
            boolean z = true;
            if (Character.isWhitespace(ch)) {
                input = input2;
            } else {
                String inputContext = input2.substring(index2);
                List<Rule> rules = RULES.get(Character.valueOf(ch));
                if (rules == null) {
                    input = input2;
                } else {
                    List<Branch> nextBranches = branching ? new ArrayList<>() : Collections.EMPTY_LIST;
                    Iterator<Rule> it = rules.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            input = input2;
                            break;
                        }
                        Rule rule = it.next();
                        if (rule.matches(inputContext)) {
                            if (branching) {
                                nextBranches.clear();
                            }
                            String[] replacements = rule.getReplacements(inputContext, lastChar2 == 0);
                            boolean branchingRequired = replacements.length > 1 && branching;
                            for (Branch branch : currentBranches) {
                                boolean z2 = z;
                                int len$ = replacements.length;
                                String input3 = input2;
                                int i$ = 0;
                                while (true) {
                                    if (i$ >= len$) {
                                        lastChar = lastChar2;
                                        index = index2;
                                        break;
                                    }
                                    int i$2 = i$;
                                    String nextReplacement = replacements[i$2];
                                    Branch nextBranch = branchingRequired ? branch.createBranch() : branch;
                                    index = index2;
                                    if (lastChar2 == 'm') {
                                        c = 'n';
                                        if (ch == 'n') {
                                            force = z2;
                                        }
                                        lastChar = lastChar2;
                                        nextBranch.processNextReplacement(nextReplacement, force);
                                        if (branching) {
                                            break;
                                        }
                                        nextBranches.add(nextBranch);
                                        i$ = i$2 + 1;
                                        index2 = index;
                                        lastChar2 = lastChar;
                                    } else {
                                        c = 'n';
                                    }
                                    if (lastChar2 == c && ch == 'm') {
                                        force = z2;
                                    } else {
                                        force = false;
                                    }
                                    lastChar = lastChar2;
                                    nextBranch.processNextReplacement(nextReplacement, force);
                                    if (branching) {
                                        break;
                                        break;
                                    }
                                    nextBranches.add(nextBranch);
                                    i$ = i$2 + 1;
                                    index2 = index;
                                    lastChar2 = lastChar;
                                }
                                z = z2;
                                input2 = input3;
                                index2 = index;
                                lastChar2 = lastChar;
                            }
                            input = input2;
                            int index3 = index2;
                            if (branching) {
                                currentBranches.clear();
                                currentBranches.addAll(nextBranches);
                            }
                            index2 = index3 + (rule.getPatternLength() - 1);
                            break;
                        }
                    }
                    lastChar2 = ch;
                }
            }
            index2++;
            input2 = input;
        }
        String[] result = new String[currentBranches.size()];
        int index4 = 0;
        for (Branch branch2 : currentBranches) {
            branch2.finish();
            result[index4] = branch2.toString();
            index4++;
        }
        return result;
    }
}
