package com.google.android.ads.mediationtestsuite.viewmodels;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public enum n {
    HEADER(1),
    INFO_LABEL(2),
    DETAIL_ITEM(3),
    AD_LOAD(4),
    REGISTER_TEST_DEVICE(5);

    private final int id;

    n(int i) {
        this.id = i;
    }

    public static n b(int i) {
        for (n nVar : values()) {
            if (i == nVar.id) {
                return nVar;
            }
        }
        return null;
    }

    public final int a() {
        return this.id;
    }
}
