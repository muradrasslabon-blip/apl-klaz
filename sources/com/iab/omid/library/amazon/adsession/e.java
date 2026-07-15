package com.iab.omid.library.amazon.adsession;

import com.surveymonkey.surveymonkeyandroidsdk.utils.SMConstants;

/* JADX INFO: loaded from: classes4.dex */
public enum e {
    HTML(SMConstants.HTML),
    NATIVE("native"),
    JAVASCRIPT("javascript");

    private final String typeString;

    e(String str) {
        this.typeString = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.typeString;
    }
}
