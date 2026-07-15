package com.caverock.androidsvg;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l1 extends n1 implements m1, k1 {
    public List i = new ArrayList();
    public HashSet j = null;
    public String k = null;
    public HashSet l = null;
    public HashSet m = null;

    @Override // com.caverock.androidsvg.k1
    public final Set a() {
        return null;
    }

    @Override // com.caverock.androidsvg.k1
    public final String b() {
        return this.k;
    }

    @Override // com.caverock.androidsvg.k1
    public final void d(HashSet hashSet) {
        this.j = hashSet;
    }

    @Override // com.caverock.androidsvg.m1
    public final List e() {
        return this.i;
    }

    public void g(q1 q1Var) {
        this.i.add(q1Var);
    }

    @Override // com.caverock.androidsvg.k1
    public final Set getRequiredFeatures() {
        return this.j;
    }

    @Override // com.caverock.androidsvg.k1
    public final void h(HashSet hashSet) {
        this.m = hashSet;
    }

    @Override // com.caverock.androidsvg.k1
    public final void i(String str) {
        this.k = str;
    }

    @Override // com.caverock.androidsvg.k1
    public final void j(HashSet hashSet) {
        this.l = hashSet;
    }

    @Override // com.caverock.androidsvg.k1
    public final Set l() {
        return this.l;
    }

    @Override // com.caverock.androidsvg.k1
    public final Set m() {
        return this.m;
    }

    @Override // com.caverock.androidsvg.k1
    public final void f(HashSet hashSet) {
    }
}
