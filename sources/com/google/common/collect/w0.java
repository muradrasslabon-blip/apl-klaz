package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 implements com.google.common.base.l, Serializable {
    public final int a;

    public w0() {
        r.c(2, "expectedValuesPerKey");
        this.a = 2;
    }

    @Override // com.google.common.base.l
    public final Object get() {
        return new ArrayList(this.a);
    }
}
