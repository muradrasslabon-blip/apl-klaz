package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u implements Cloneable {
    public final x a;
    public x b;

    public u(x xVar) {
        this.a = xVar;
        if (xVar.o()) {
            com.google.gson.internal.b.n("Default instance must be immutable.");
            throw null;
        }
        this.b = (x) xVar.l(w.NEW_MUTABLE_INSTANCE);
    }

    public final Object clone() {
        u uVar = (u) this.a.l(w.NEW_BUILDER);
        boolean zO = this.b.o();
        x xVar = this.b;
        if (zO) {
            xVar.getClass();
            e1 e1Var = e1.c;
            e1Var.getClass();
            e1Var.a(xVar.getClass()).b(xVar);
            xVar.p();
            xVar = this.b;
        }
        uVar.b = xVar;
        return uVar;
    }

    public final x g() {
        boolean zO = this.b.o();
        x xVar = this.b;
        if (zO) {
            xVar.getClass();
            e1 e1Var = e1.c;
            e1Var.getClass();
            e1Var.a(xVar.getClass()).b(xVar);
            xVar.p();
            xVar = this.b;
        }
        xVar.getClass();
        byte bByteValue = ((Byte) xVar.l(w.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        boolean zC = true;
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                zC = false;
            } else {
                e1 e1Var2 = e1.c;
                e1Var2.getClass();
                zC = e1Var2.a(xVar.getClass()).c(xVar);
                xVar.l(w.SET_MEMOIZED_IS_INITIALIZED);
            }
        }
        if (zC) {
            return xVar;
        }
        throw new UninitializedMessageException("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final void h() {
        if (this.b.o()) {
            return;
        }
        x xVar = (x) this.a.l(w.NEW_MUTABLE_INSTANCE);
        x xVar2 = this.b;
        e1 e1Var = e1.c;
        e1Var.getClass();
        e1Var.a(xVar.getClass()).a(xVar, xVar2);
        this.b = xVar;
    }
}
