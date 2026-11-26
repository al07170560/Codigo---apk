package com.facebook.hermes.intl;

import android.icu.text.RuleBasedCollator;
import android.icu.util.ULocale;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PlatformCollatorICU implements IPlatformCollator {
    private RuleBasedCollator mCollator = null;

    PlatformCollatorICU() {
    }

    @Override // com.facebook.hermes.intl.IPlatformCollator
    public IPlatformCollator configure(ILocaleObject<?> localeObject) throws JSRangeErrorException {
        LocaleObjectICU mLocale = (LocaleObjectICU) localeObject;
        this.mCollator = (RuleBasedCollator) RuleBasedCollator.getInstance(mLocale.getLocale());
        this.mCollator.setDecomposition(17);
        return this;
    }

    @Override // com.facebook.hermes.intl.IPlatformCollator
    public int compare(String source, String target) {
        return this.mCollator.compare(source, target);
    }

    @Override // com.facebook.hermes.intl.IPlatformCollator
    public IPlatformCollator.Sensitivity getSensitivity() {
        if (this.mCollator == null) {
            return IPlatformCollator.Sensitivity.LOCALE;
        }
        int strength = this.mCollator.getStrength();
        if (strength == 0) {
            return this.mCollator.isCaseLevel() ? IPlatformCollator.Sensitivity.CASE : IPlatformCollator.Sensitivity.BASE;
        }
        return strength == 1 ? IPlatformCollator.Sensitivity.ACCENT : IPlatformCollator.Sensitivity.VARIANT;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.facebook.hermes.intl.IPlatformCollator
    public IPlatformCollator setSensitivity(IPlatformCollator.Sensitivity sensitivity) {
        switch (sensitivity) {
            case BASE:
                this.mCollator.setStrength(0);
                return this;
            case ACCENT:
                this.mCollator.setStrength(1);
                return this;
            case CASE:
                this.mCollator.setStrength(0);
                this.mCollator.setCaseLevel(true);
                return this;
            case VARIANT:
                this.mCollator.setStrength(2);
                return this;
            default:
                return this;
        }
    }

    @Override // com.facebook.hermes.intl.IPlatformCollator
    public IPlatformCollator setIgnorePunctuation(boolean ignore) {
        if (ignore) {
            this.mCollator.setAlternateHandlingShifted(true);
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.IPlatformCollator
    public IPlatformCollator setNumericAttribute(boolean numeric) {
        if (numeric) {
            this.mCollator.setNumericCollation(JSObjects.getJavaBoolean(true));
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.IPlatformCollator
    public IPlatformCollator setCaseFirstAttribute(IPlatformCollator.CaseFirst caseFirst) {
        switch (caseFirst) {
            case UPPER:
                this.mCollator.setUpperCaseFirst(true);
                return this;
            case LOWER:
                this.mCollator.setLowerCaseFirst(true);
                return this;
            default:
                this.mCollator.setCaseFirstDefault();
                return this;
        }
    }

    @Override // com.facebook.hermes.intl.IPlatformCollator
    public String[] getAvailableLocales() {
        ArrayList<String> availableLocaleIds = new ArrayList<>();
        ULocale[] availableLocales = ULocale.getAvailableLocales();
        for (ULocale locale : availableLocales) {
            availableLocaleIds.add(locale.toLanguageTag());
        }
        String[] availableLocaleIdsArray = new String[availableLocaleIds.size()];
        return (String[]) availableLocaleIds.toArray(availableLocaleIdsArray);
    }
}
