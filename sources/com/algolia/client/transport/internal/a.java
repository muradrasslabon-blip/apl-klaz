package com.algolia.client.transport.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[com.algolia.client.configuration.b.values().length];
        try {
            iArr[com.algolia.client.configuration.b.Read.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[com.algolia.client.configuration.b.Write.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
        int[] iArr2 = new int[com.algolia.client.transport.c.values().length];
        try {
            iArr2[com.algolia.client.transport.c.DELETE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[com.algolia.client.transport.c.GET.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[com.algolia.client.transport.c.HEAD.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[com.algolia.client.transport.c.PATCH.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[com.algolia.client.transport.c.PUT.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[com.algolia.client.transport.c.POST.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[com.algolia.client.transport.c.OPTIONS.ordinal()] = 7;
        } catch (NoSuchFieldError unused9) {
        }
        b = iArr2;
    }
}
