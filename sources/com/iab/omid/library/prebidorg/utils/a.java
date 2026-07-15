package com.iab.omid.library.prebidorg.utils;

import com.iab.omid.library.prebidorg.adsession.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[f.values().length];
        a = iArr;
        try {
            iArr[f.NOT_DETECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
    }
}
