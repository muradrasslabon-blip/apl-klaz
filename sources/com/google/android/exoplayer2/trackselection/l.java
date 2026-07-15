package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.b1;
import com.google.android.exoplayer2.util.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public final int a;
    public final b1[] b;
    public final b[] c;
    public final Object d;

    public l(b1[] b1VarArr, b[] bVarArr, j jVar) {
        this.b = b1VarArr;
        this.c = (b[]) bVarArr.clone();
        this.d = jVar;
        this.a = b1VarArr.length;
    }

    public final boolean a(l lVar, int i) {
        return lVar != null && v.a(this.b[i], lVar.b[i]) && v.a(this.c[i], lVar.c[i]);
    }

    public final boolean b(int i) {
        return this.b[i] != null;
    }
}
