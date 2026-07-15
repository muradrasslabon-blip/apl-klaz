package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.l1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f extends l1 {
    public final l1 b;

    public f(l1 l1Var) {
        this.b = l1Var;
    }

    @Override // com.google.android.exoplayer2.l1
    public final int a(boolean z) {
        return this.b.a(z);
    }

    @Override // com.google.android.exoplayer2.l1
    public int b(Object obj) {
        return this.b.b(obj);
    }

    @Override // com.google.android.exoplayer2.l1
    public final int c(boolean z) {
        return this.b.c(z);
    }

    @Override // com.google.android.exoplayer2.l1
    public final int e(int i, int i2, boolean z) {
        return this.b.e(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.l1
    public final int h() {
        return this.b.h();
    }

    @Override // com.google.android.exoplayer2.l1
    public final int k(int i, int i2, boolean z) {
        return this.b.k(i, i2, z);
    }

    @Override // com.google.android.exoplayer2.l1
    public Object l(int i) {
        return this.b.l(i);
    }

    @Override // com.google.android.exoplayer2.l1
    public final int o() {
        return this.b.o();
    }
}
