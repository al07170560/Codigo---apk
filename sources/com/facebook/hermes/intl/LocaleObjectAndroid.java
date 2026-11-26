package com.facebook.hermes.intl;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class LocaleObjectAndroid implements ILocaleObject<Locale> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Locale mLocale = null;
    private ParsedLocaleIdentifier mParsedLocaleIdentifier = null;
    private boolean mIsDirty = false;

    private LocaleObjectAndroid(Locale locale) {
        throw new AssertionError();
    }

    private LocaleObjectAndroid(String localeId) throws JSRangeErrorException {
        throw new AssertionError();
    }

    private LocaleObjectAndroid(ParsedLocaleIdentifier parsedLocaleIdentifier) throws JSRangeErrorException {
        throw new AssertionError();
    }

    private void ensureParsedLocaleIdentifier() throws JSRangeErrorException {
        if (this.mParsedLocaleIdentifier == null) {
            this.mParsedLocaleIdentifier = LocaleIdentifier.parseLocaleId(this.mLocale.toLanguageTag());
        }
    }

    private void reInitFromParsedLocaleIdentifier() throws JSRangeErrorException {
        StringBuffer localeIdBuffer = new StringBuffer();
        StringBuffer languageSubtagBuffer = new StringBuffer();
        StringBuffer scriptSubtagBuffer = new StringBuffer();
        StringBuffer regionSubtagBuffer = new StringBuffer();
        if (this.mParsedLocaleIdentifier.languageIdentifier.languageSubtag != null && !this.mParsedLocaleIdentifier.languageIdentifier.languageSubtag.isEmpty()) {
            languageSubtagBuffer.append(this.mParsedLocaleIdentifier.languageIdentifier.languageSubtag);
        }
        if (this.mParsedLocaleIdentifier.languageIdentifier.scriptSubtag != null && !this.mParsedLocaleIdentifier.languageIdentifier.scriptSubtag.isEmpty()) {
            scriptSubtagBuffer.append(this.mParsedLocaleIdentifier.languageIdentifier.scriptSubtag);
        }
        if (this.mParsedLocaleIdentifier.languageIdentifier.regionSubtag != null && !this.mParsedLocaleIdentifier.languageIdentifier.regionSubtag.isEmpty()) {
            regionSubtagBuffer.append(this.mParsedLocaleIdentifier.languageIdentifier.regionSubtag);
        }
        LocaleIdentifier.replaceLanguageSubtagIfNeeded(languageSubtagBuffer, scriptSubtagBuffer, regionSubtagBuffer);
        if (languageSubtagBuffer.length() > 0) {
            localeIdBuffer.append(languageSubtagBuffer.toString());
        }
        if (scriptSubtagBuffer.length() > 0) {
            localeIdBuffer.append("-");
            localeIdBuffer.append(scriptSubtagBuffer.toString());
        }
        if (regionSubtagBuffer.length() > 0) {
            localeIdBuffer.append("-");
            localeIdBuffer.append(LocaleIdentifier.replaceRegionSubtagIfNeeded(regionSubtagBuffer));
        }
        if (this.mParsedLocaleIdentifier.languageIdentifier.variantSubtagList != null && !this.mParsedLocaleIdentifier.languageIdentifier.variantSubtagList.isEmpty()) {
            localeIdBuffer.append("-");
            localeIdBuffer.append(TextUtils.join("-", this.mParsedLocaleIdentifier.languageIdentifier.variantSubtagList));
        }
        if (this.mParsedLocaleIdentifier.otherExtensionsMap != null) {
            for (Map.Entry<Character, ArrayList<String>> entry : this.mParsedLocaleIdentifier.otherExtensionsMap.entrySet()) {
                localeIdBuffer.append("-");
                localeIdBuffer.append(entry.getKey());
                localeIdBuffer.append("-");
                localeIdBuffer.append(TextUtils.join("-", entry.getValue()));
            }
        }
        if (this.mParsedLocaleIdentifier.transformedLanguageIdentifier != null || this.mParsedLocaleIdentifier.transformedExtensionFields != null) {
            localeIdBuffer.append("-");
            localeIdBuffer.append('t');
            localeIdBuffer.append("-");
            StringBuffer transformedExtension = new StringBuffer();
            if (this.mParsedLocaleIdentifier.transformedLanguageIdentifier != null) {
                transformedExtension.append(this.mParsedLocaleIdentifier.transformedLanguageIdentifier.languageSubtag);
                if (this.mParsedLocaleIdentifier.transformedLanguageIdentifier.scriptSubtag != null) {
                    transformedExtension.append("-");
                    transformedExtension.append(this.mParsedLocaleIdentifier.transformedLanguageIdentifier.scriptSubtag);
                }
                if (this.mParsedLocaleIdentifier.transformedLanguageIdentifier.regionSubtag != null) {
                    transformedExtension.append("-");
                    transformedExtension.append(this.mParsedLocaleIdentifier.transformedLanguageIdentifier.regionSubtag);
                }
                if (this.mParsedLocaleIdentifier.transformedLanguageIdentifier.variantSubtagList != null && !this.mParsedLocaleIdentifier.transformedLanguageIdentifier.variantSubtagList.isEmpty()) {
                    transformedExtension.append("-");
                    transformedExtension.append(TextUtils.join("-", this.mParsedLocaleIdentifier.transformedLanguageIdentifier.variantSubtagList));
                }
            }
            if (this.mParsedLocaleIdentifier.transformedExtensionFields != null) {
                for (Map.Entry<String, ArrayList<String>> entry2 : this.mParsedLocaleIdentifier.transformedExtensionFields.entrySet()) {
                    String key = entry2.getKey();
                    ArrayList<String> values = entry2.getValue();
                    transformedExtension.append("-" + key);
                    for (String value : values) {
                        transformedExtension.append("-" + value);
                    }
                }
                if (transformedExtension.length() > 0 && transformedExtension.charAt(0) == '-') {
                    transformedExtension.deleteCharAt(0);
                }
            }
            localeIdBuffer.append(transformedExtension.toString());
        }
        if (this.mParsedLocaleIdentifier.unicodeExtensionAttributes != null || this.mParsedLocaleIdentifier.unicodeExtensionKeywords != null) {
            localeIdBuffer.append("-");
            localeIdBuffer.append('u');
            localeIdBuffer.append("-");
            StringBuffer extension = new StringBuffer();
            if (this.mParsedLocaleIdentifier.unicodeExtensionAttributes != null) {
                extension.append(TextUtils.join("-", this.mParsedLocaleIdentifier.unicodeExtensionAttributes));
            }
            if (this.mParsedLocaleIdentifier.unicodeExtensionKeywords != null) {
                for (Map.Entry<String, ArrayList<String>> entry3 : this.mParsedLocaleIdentifier.unicodeExtensionKeywords.entrySet()) {
                    String key2 = entry3.getKey();
                    ArrayList<String> values2 = entry3.getValue();
                    extension.append("-" + key2);
                    for (String value2 : values2) {
                        extension.append("-" + value2);
                    }
                }
            }
            if (extension.length() > 0 && extension.charAt(0) == '-') {
                extension.deleteCharAt(0);
            }
            localeIdBuffer.append(extension.toString());
        }
        if (this.mParsedLocaleIdentifier.puExtensions != null) {
            localeIdBuffer.append("-");
            localeIdBuffer.append('x');
            localeIdBuffer.append("-");
            localeIdBuffer.append(TextUtils.join("-", this.mParsedLocaleIdentifier.puExtensions));
        }
        try {
            this.mLocale = Locale.forLanguageTag(localeIdBuffer.toString());
            this.mIsDirty = false;
        } catch (RuntimeException ex) {
            throw new JSRangeErrorException(ex.getMessage());
        }
    }

    private void ensureNotDirty() throws JSRangeErrorException {
        if (this.mIsDirty) {
            try {
                reInitFromParsedLocaleIdentifier();
                this.mIsDirty = false;
            } catch (RuntimeException ex) {
                throw new JSRangeErrorException(ex.getMessage());
            }
        }
    }

    @Override // com.facebook.hermes.intl.ILocaleObject
    public ArrayList<String> getUnicodeExtensions(String key) throws JSRangeErrorException {
        ArrayList<String> extensions;
        ensureNotDirty();
        ensureParsedLocaleIdentifier();
        return (this.mParsedLocaleIdentifier.unicodeExtensionKeywords == null || (extensions = this.mParsedLocaleIdentifier.unicodeExtensionKeywords.get(key)) == null) ? new ArrayList<>() : extensions;
    }

    @Override // com.facebook.hermes.intl.ILocaleObject
    public HashMap<String, String> getUnicodeExtensions() throws JSRangeErrorException {
        HashMap<String, String> extensions = new HashMap<>();
        if (this.mParsedLocaleIdentifier.unicodeExtensionKeywords != null) {
            for (String key : this.mParsedLocaleIdentifier.unicodeExtensionKeywords.keySet()) {
                ArrayList<String> values = this.mParsedLocaleIdentifier.unicodeExtensionKeywords.get(key);
                extensions.put(key, TextUtils.join("-", values));
            }
        }
        return extensions;
    }

    @Override // com.facebook.hermes.intl.ILocaleObject
    public void setUnicodeExtensions(String key, ArrayList<String> value) throws JSRangeErrorException {
        ensureNotDirty();
        ensureParsedLocaleIdentifier();
        if (this.mParsedLocaleIdentifier.unicodeExtensionKeywords == null) {
            this.mParsedLocaleIdentifier.unicodeExtensionKeywords = new TreeMap<>();
        }
        if (!this.mParsedLocaleIdentifier.unicodeExtensionKeywords.containsKey(key)) {
            this.mParsedLocaleIdentifier.unicodeExtensionKeywords.put(key, new ArrayList<>());
        }
        this.mParsedLocaleIdentifier.unicodeExtensionKeywords.get(key).clear();
        this.mParsedLocaleIdentifier.unicodeExtensionKeywords.get(key).addAll(value);
        this.mIsDirty = true;
    }

    @Override // com.facebook.hermes.intl.ILocaleObject
    public Locale getLocale() throws JSRangeErrorException {
        ensureNotDirty();
        return this.mLocale;
    }

    @Override // com.facebook.hermes.intl.ILocaleObject
    public Locale getLocaleWithoutExtensions() throws JSRangeErrorException {
        ensureNotDirty();
        ensureParsedLocaleIdentifier();
        ParsedLocaleIdentifier modified = new ParsedLocaleIdentifier();
        modified.languageIdentifier = this.mParsedLocaleIdentifier.languageIdentifier;
        return new LocaleObjectAndroid(modified).getLocale();
    }

    @Override // com.facebook.hermes.intl.ILocaleObject
    public String toCanonicalTag() throws JSRangeErrorException {
        return getLocale().toLanguageTag();
    }

    @Override // com.facebook.hermes.intl.ILocaleObject
    public String toCanonicalTagWithoutExtensions() throws JSRangeErrorException {
        return getLocaleWithoutExtensions().toLanguageTag();
    }

    public static ILocaleObject<Locale> createFromLocaleId(String localeId) throws JSRangeErrorException {
        return new LocaleObjectAndroid(localeId);
    }

    public static ILocaleObject<Locale> createFromLocale(Locale locale) {
        return new LocaleObjectAndroid(locale);
    }

    public static ILocaleObject<Locale> createDefault() {
        return new LocaleObjectAndroid(Locale.getDefault());
    }

    @Override // com.facebook.hermes.intl.ILocaleObject
    public ILocaleObject<Locale> cloneObject() throws JSRangeErrorException {
        ensureNotDirty();
        return new LocaleObjectAndroid(this.mLocale);
    }
}
