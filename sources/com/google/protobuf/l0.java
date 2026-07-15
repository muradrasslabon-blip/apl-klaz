package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l0 extends m0 {
    @Override // com.google.protobuf.m0
    public final void a(long j, Object obj) {
        b bVar = (b) ((f0) x1.c.i(j, obj));
        if (bVar.a) {
            bVar.a = false;
        }
    }

    @Override // com.google.protobuf.m0
    public final void b(Object obj, long j, Object obj2) {
        w1 w1Var = x1.c;
        f0 f0VarB0 = (f0) w1Var.i(j, obj);
        f0 f0Var = (f0) w1Var.i(j, obj2);
        int size = f0VarB0.size();
        int size2 = f0Var.size();
        if (size > 0 && size2 > 0) {
            if (!((b) f0VarB0).a) {
                f0VarB0 = f0VarB0.b0(size2 + size);
            }
            f0VarB0.addAll(f0Var);
        }
        if (size > 0) {
            f0Var = f0VarB0;
        }
        x1.o(obj, j, f0Var);
    }
}
