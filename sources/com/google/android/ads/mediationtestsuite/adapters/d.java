package com.google.android.ads.mediationtestsuite.adapters;

import com.google.android.ads.mediationtestsuite.viewmodels.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[n.values().length];
        a = iArr;
        try {
            iArr[n.AD_LOAD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[n.DETAIL_ITEM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[n.HEADER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[n.REGISTER_TEST_DEVICE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[n.INFO_LABEL.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
