package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b1 extends i0 {
    public static final b1 e = new b1(new Object[0], 0);
    public final transient Object[] c;
    public final transient int d;

    public b1(Object[] objArr, int i) {
        this.c = objArr;
        this.d = i;
    }

    @Override // com.google.common.collect.i0, com.google.common.collect.c0
    public final int c(int i, Object[] objArr) {
        Object[] objArr2 = this.c;
        int i2 = this.d;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // com.google.common.collect.c0
    public final Object[] d() {
        return this.c;
    }

    @Override // com.google.common.collect.c0
    public final int f() {
        return this.d;
    }

    @Override // com.google.common.collect.c0
    public final int g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ebk.data.repository.messagebox.j.M(i, this.d);
        Object obj = this.c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.common.collect.c0
    public final boolean h() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
