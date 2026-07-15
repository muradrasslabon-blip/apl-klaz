package com.caverock.androidsvg;

import android.graphics.Matrix;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class h0 extends n1 implements j0, k1 {
    public HashSet i = null;
    public String j = null;
    public HashSet k = null;
    public HashSet l = null;
    public HashSet m = null;
    public Matrix n;

    @Override // com.caverock.androidsvg.k1
    public final Set a() {
        return this.k;
    }

    @Override // com.caverock.androidsvg.k1
    public final String b() {
        return this.j;
    }

    @Override // com.caverock.androidsvg.k1
    public final void d(HashSet hashSet) {
        this.i = hashSet;
    }

    @Override // com.caverock.androidsvg.k1
    public final void f(HashSet hashSet) {
        this.k = hashSet;
    }

    @Override // com.caverock.androidsvg.k1
    public final Set getRequiredFeatures() {
        return this.i;
    }

    @Override // com.caverock.androidsvg.k1
    public final void h(HashSet hashSet) {
        this.m = hashSet;
    }

    @Override // com.caverock.androidsvg.k1
    public final void i(String str) {
        this.j = str;
    }

    @Override // com.caverock.androidsvg.k1
    public final void j(HashSet hashSet) {
        this.l = hashSet;
    }

    @Override // com.caverock.androidsvg.j0
    public final void k(Matrix matrix) {
        this.n = matrix;
    }

    @Override // com.caverock.androidsvg.k1
    public final Set l() {
        return this.l;
    }

    @Override // com.caverock.androidsvg.k1
    public final Set m() {
        return this.m;
    }
}
