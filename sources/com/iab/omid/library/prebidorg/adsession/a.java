package com.iab.omid.library.prebidorg.adsession;

import com.surveymonkey.surveymonkeyandroidsdk.utils.SMConstants;

/* JADX INFO: loaded from: classes4.dex */
public enum a {
    HTML(SMConstants.HTML),
    NATIVE("native"),
    JAVASCRIPT("javascript");

    private final String typeString;

    a(String str) {
        this.typeString = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.typeString;
    }
}
