package org.apache.commons.codec.language;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.transcoder.JpegTranscoderUtils;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: loaded from: classes21.dex */
public class Metaphone implements StringEncoder {
    private static final String FRONTV = "EIY";
    private static final String VARSON = "CSPTG";
    private static final String VOWELS = "AEIOU";
    private int maxCodeLen = 4;

    public String metaphone(String txt) {
        int txtLength;
        char c;
        boolean hard;
        if (txt == null || (txtLength = txt.length()) == 0) {
            return "";
        }
        boolean z = true;
        if (txtLength == 1) {
            return txt.toUpperCase(Locale.ENGLISH);
        }
        char[] inwd = txt.toUpperCase(Locale.ENGLISH).toCharArray();
        StringBuilder local = new StringBuilder(40);
        StringBuilder code = new StringBuilder(10);
        char c2 = 'H';
        switch (inwd[0]) {
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                if (inwd[1] == 'E') {
                    local.append(inwd, 1, inwd.length - 1);
                } else {
                    local.append(inwd);
                }
                break;
            case 'G':
            case 'K':
            case 'P':
                if (inwd[1] == 'N') {
                    local.append(inwd, 1, inwd.length - 1);
                } else {
                    local.append(inwd);
                }
                break;
            case 'W':
                if (inwd[1] == 'R') {
                    local.append(inwd, 1, inwd.length - 1);
                } else if (inwd[1] == 'H') {
                    local.append(inwd, 1, inwd.length - 1);
                    local.setCharAt(0, 'W');
                } else {
                    local.append(inwd);
                }
                break;
            case 'X':
                inwd[0] = 'S';
                local.append(inwd);
                break;
            default:
                local.append(inwd);
                break;
        }
        int wdsz = local.length();
        int n = 0;
        while (code.length() < getMaxCodeLen() && n < wdsz) {
            char symb = local.charAt(n);
            if (symb != 'C' && isPreviousChar(local, n, symb)) {
                n++;
                c = c2;
            } else {
                switch (symb) {
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                    case 'E':
                    case 'I':
                    case 'O':
                    case JpegTranscoderUtils.DEFAULT_JPEG_QUALITY /* 85 */:
                        c = 'H';
                        if (n == 0) {
                            code.append(symb);
                        }
                        break;
                    case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                        c = 'H';
                        if (!isPreviousChar(local, n, 'M') || !isLastChar(wdsz, n)) {
                            code.append(symb);
                        }
                        break;
                    case 'C':
                        if (!isPreviousChar(local, n, 'S') || isLastChar(wdsz, n) || FRONTV.indexOf(local.charAt(n + 1)) < 0) {
                            if (regionMatch(local, n, "CIA")) {
                                code.append('X');
                                c = 'H';
                            } else if (!isLastChar(wdsz, n) && FRONTV.indexOf(local.charAt(n + 1)) >= 0) {
                                code.append('S');
                                c = 'H';
                            } else {
                                if (isPreviousChar(local, n, 'S')) {
                                    c = 'H';
                                    if (isNextChar(local, n, 'H')) {
                                        code.append('K');
                                    }
                                } else {
                                    c = 'H';
                                }
                                if (isNextChar(local, n, c)) {
                                    if (n == 0 && wdsz >= 3 && isVowel(local, 2)) {
                                        code.append('K');
                                    } else {
                                        code.append('X');
                                    }
                                } else {
                                    code.append('K');
                                }
                            }
                        } else {
                            c = 'H';
                        }
                        break;
                    case 'D':
                        if (!isLastChar(wdsz, n + 1) && isNextChar(local, n, 'G') && FRONTV.indexOf(local.charAt(n + 2)) >= 0) {
                            code.append('J');
                            n += 2;
                            c = 'H';
                        } else {
                            code.append('T');
                            c = 'H';
                        }
                        break;
                    case 'F':
                    case 'J':
                    case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                    case 'M':
                    case 'N':
                    case 'R':
                        code.append(symb);
                        c = 'H';
                        break;
                    case 'G':
                        if (!isLastChar(wdsz, n + 1) || !isNextChar(local, n, 'H')) {
                            if (!isLastChar(wdsz, n + 1) && isNextChar(local, n, 'H') && !isVowel(local, n + 2)) {
                                c = 'H';
                            } else if (n <= 0 || (!regionMatch(local, n, "GN") && !regionMatch(local, n, "GNED"))) {
                                if (isPreviousChar(local, n, 'G')) {
                                    hard = true;
                                } else {
                                    hard = false;
                                }
                                if (!isLastChar(wdsz, n) && FRONTV.indexOf(local.charAt(n + 1)) >= 0 && !hard) {
                                    code.append('J');
                                } else {
                                    code.append('K');
                                }
                                c = 'H';
                            } else {
                                c = 'H';
                            }
                        } else {
                            c = 'H';
                        }
                        break;
                    case 'H':
                        if (isLastChar(wdsz, n)) {
                            c = 'H';
                        } else if ((n > 0 && VARSON.indexOf(local.charAt(n - 1)) >= 0) || !isVowel(local, n + 1)) {
                            c = 'H';
                        } else {
                            c = 'H';
                            code.append('H');
                        }
                        break;
                    case 'K':
                        if (n > 0 && isPreviousChar(local, n, 'C')) {
                            c = 'H';
                        } else {
                            code.append(symb);
                            c = 'H';
                        }
                        break;
                    case 'P':
                        if (isNextChar(local, n, 'H')) {
                            code.append('F');
                            c = 'H';
                        } else {
                            code.append(symb);
                            c = 'H';
                        }
                        break;
                    case 'Q':
                        code.append('K');
                        c = 'H';
                        break;
                    case 'S':
                        if (regionMatch(local, n, "SH") || regionMatch(local, n, "SIO") || regionMatch(local, n, "SIA")) {
                            code.append('X');
                            c = 'H';
                        } else {
                            code.append('S');
                            c = 'H';
                        }
                        break;
                    case 'T':
                        if (!regionMatch(local, n, "TIA") && !regionMatch(local, n, "TIO")) {
                            if (!regionMatch(local, n, "TCH")) {
                                if (regionMatch(local, n, "TH")) {
                                    code.append('0');
                                    c = 'H';
                                } else {
                                    code.append('T');
                                    c = 'H';
                                }
                            } else {
                                c = 'H';
                            }
                        } else {
                            code.append('X');
                            c = 'H';
                        }
                        break;
                    case 'V':
                        code.append('F');
                        c = 'H';
                        break;
                    case 'W':
                    case 'Y':
                        if (isLastChar(wdsz, n) || !isVowel(local, n + 1)) {
                            c = 'H';
                        } else {
                            code.append(symb);
                            c = 'H';
                        }
                        break;
                    case 'X':
                        code.append('K');
                        code.append('S');
                        c = 'H';
                        break;
                    case RotationOptions.ROTATE_90 /* 90 */:
                        code.append('S');
                        c = 'H';
                        break;
                    default:
                        c = 'H';
                        break;
                }
                n++;
            }
            if (code.length() > getMaxCodeLen()) {
                code.setLength(getMaxCodeLen());
            }
            c2 = c;
            z = z;
        }
        return code.toString();
    }

    private boolean isVowel(StringBuilder string, int index) {
        return VOWELS.indexOf(string.charAt(index)) >= 0;
    }

    private boolean isPreviousChar(StringBuilder string, int index, char c) {
        if (index <= 0 || index >= string.length()) {
            return false;
        }
        boolean matches = string.charAt(index + (-1)) == c;
        return matches;
    }

    private boolean isNextChar(StringBuilder string, int index, char c) {
        if (index < 0) {
            return false;
        }
        if (index >= string.length() - 1) {
            return false;
        }
        boolean matches = string.charAt(index + 1) == c;
        return matches;
    }

    private boolean regionMatch(StringBuilder string, int index, String test) {
        if (index < 0 || (test.length() + index) - 1 >= string.length()) {
            return false;
        }
        String substring = string.substring(index, test.length() + index);
        boolean matches = substring.equals(test);
        return matches;
    }

    private boolean isLastChar(int wdsz, int n) {
        return n + 1 == wdsz;
    }

    @Override // org.apache.commons.codec.Encoder
    public Object encode(Object obj) throws EncoderException {
        if (!(obj instanceof String)) {
            throw new EncoderException("Parameter supplied to Metaphone encode is not of type java.lang.String");
        }
        return metaphone((String) obj);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public String encode(String str) {
        return metaphone(str);
    }

    public boolean isMetaphoneEqual(String str1, String str2) {
        return metaphone(str1).equals(metaphone(str2));
    }

    public int getMaxCodeLen() {
        return this.maxCodeLen;
    }

    public void setMaxCodeLen(int maxCodeLen) {
        this.maxCodeLen = maxCodeLen;
    }
}
