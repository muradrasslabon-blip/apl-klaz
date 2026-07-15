package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public enum z {
    NOT_SET(0),
    EVENT_OVERRIDE(5);

    private static final SparseArray<z> valueMap;
    private final int value;

    static {
        z zVar = NOT_SET;
        z zVar2 = EVENT_OVERRIDE;
        SparseArray<z> sparseArray = new SparseArray<>();
        valueMap = sparseArray;
        sparseArray.put(0, zVar);
        sparseArray.put(5, zVar2);
    }

    z(int i) {
        this.value = i;
    }
}
