package com.iab.omid.library.amazon.utils;

import com.iab.omid.library.amazon.adsession.j;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[j.values().length];
        a = iArr;
        try {
            iArr[j.NOT_DETECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
    }
}
