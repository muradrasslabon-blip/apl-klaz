package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 implements v0 {
    public v0[] a;

    @Override // com.google.protobuf.v0
    public final g1 a(Class cls) {
        for (v0 v0Var : this.a) {
            if (v0Var.b(cls)) {
                return v0Var.a(cls);
            }
        }
        UjDApXYJO.a.i("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // com.google.protobuf.v0
    public final boolean b(Class cls) {
        for (v0 v0Var : this.a) {
            if (v0Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
