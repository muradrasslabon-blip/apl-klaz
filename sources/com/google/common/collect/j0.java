package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class j0 extends q implements Serializable {
    public final transient g1 d;

    public j0(g1 g1Var, int i) {
        this.d = g1Var;
    }

    @Override // com.google.common.collect.p
    public final boolean b(Object obj) {
        return obj != null && super.b(obj);
    }

    @Override // com.google.common.collect.p
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m0 a() {
        return this.d;
    }
}
