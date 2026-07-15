package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends z {
    public static z f(int i) {
        return i < 0 ? z.b : i > 0 ? z.c : z.a;
    }

    @Override // com.google.common.collect.z
    public final z a(int i, int i2) {
        return f(Integer.compare(i, i2));
    }

    @Override // com.google.common.collect.z
    public final z b(Object obj, Object obj2, a1 a1Var) {
        return f(a1Var.compare(obj, obj2));
    }

    @Override // com.google.common.collect.z
    public final z c(boolean z, boolean z2) {
        return f(Boolean.compare(z, z2));
    }

    @Override // com.google.common.collect.z
    public final z d(boolean z, boolean z2) {
        return f(Boolean.compare(z2, z));
    }

    @Override // com.google.common.collect.z
    public final int e() {
        return 0;
    }
}
