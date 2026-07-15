package androidx.compose.ui.node;

import com.confiant.android.sdk.i5;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends androidx.compose.ui.q {
    public final int o = h1.e(this);
    public androidx.compose.ui.q p;

    @Override // androidx.compose.ui.q
    public final void U0() {
        super.U0();
        for (androidx.compose.ui.q qVar = this.p; qVar != null; qVar = qVar.f) {
            qVar.d1(this.h);
            if (!qVar.n) {
                qVar.U0();
            }
        }
    }

    @Override // androidx.compose.ui.q
    public final void V0() {
        for (androidx.compose.ui.q qVar = this.p; qVar != null; qVar = qVar.f) {
            qVar.V0();
        }
        super.V0();
    }

    @Override // androidx.compose.ui.q
    public final void Z0() {
        super.Z0();
        for (androidx.compose.ui.q qVar = this.p; qVar != null; qVar = qVar.f) {
            qVar.Z0();
        }
    }

    @Override // androidx.compose.ui.q
    public final void a1() {
        for (androidx.compose.ui.q qVar = this.p; qVar != null; qVar = qVar.f) {
            qVar.a1();
        }
        super.a1();
    }

    @Override // androidx.compose.ui.q
    public final void b1() {
        super.b1();
        for (androidx.compose.ui.q qVar = this.p; qVar != null; qVar = qVar.f) {
            qVar.b1();
        }
    }

    @Override // androidx.compose.ui.q
    public final void c1(androidx.compose.ui.q qVar) {
        this.a = qVar;
        for (androidx.compose.ui.q qVar2 = this.p; qVar2 != null; qVar2 = qVar2.f) {
            qVar2.c1(qVar);
        }
    }

    @Override // androidx.compose.ui.q
    public final void d1(g1 g1Var) {
        this.h = g1Var;
        for (androidx.compose.ui.q qVar = this.p; qVar != null; qVar = qVar.f) {
            qVar.d1(g1Var);
        }
    }

    public final j e1(j jVar) {
        androidx.compose.ui.q qVar = ((androidx.compose.ui.q) jVar).a;
        if (qVar != jVar) {
            androidx.compose.ui.q qVar2 = jVar instanceof androidx.compose.ui.q ? (androidx.compose.ui.q) jVar : null;
            androidx.compose.ui.q qVar3 = qVar2 != null ? qVar2.e : null;
            if (qVar != this.a || !kotlin.jvm.internal.n.d(qVar3, this)) {
                com.braze.l1.a("Cannot delegate to an already delegated node");
                return null;
            }
        } else {
            if (qVar.n) {
                androidx.compose.ui.internal.a.b("Cannot delegate to an already attached node");
            }
            qVar.c1(this.a);
            int i = this.c;
            int iF = h1.f(qVar);
            qVar.c = iF;
            int i2 = this.c;
            int i3 = iF & 2;
            if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof x)) {
                androidx.compose.ui.internal.a.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + qVar);
            }
            qVar.f = this.p;
            this.p = qVar;
            qVar.e = this;
            g1(iF | this.c, false);
            if (this.n) {
                if (i3 == 0 || (i & 2) != 0) {
                    d1(this.h);
                } else {
                    i5 i5Var = l.v(this).G;
                    this.a.d1(null);
                    i5Var.w();
                }
                qVar.U0();
                qVar.a1();
                if (!qVar.n) {
                    androidx.compose.ui.internal.a.b("autoInvalidateInsertedNode called on unattached node");
                }
                h1.a(qVar, -1, 1);
            }
        }
        return jVar;
    }

    public final void f1(j jVar) {
        androidx.compose.ui.q qVar = null;
        for (androidx.compose.ui.q qVar2 = this.p; qVar2 != null; qVar2 = qVar2.f) {
            if (qVar2 == jVar) {
                boolean z = qVar2.n;
                if (z) {
                    androidx.collection.i0 i0Var = h1.a;
                    if (!z) {
                        androidx.compose.ui.internal.a.b("autoInvalidateRemovedNode called on unattached node");
                    }
                    h1.a(qVar2, -1, 2);
                    qVar2.b1();
                    qVar2.V0();
                }
                qVar2.c1(qVar2);
                qVar2.d = 0;
                androidx.compose.ui.q qVar3 = qVar2.f;
                if (qVar == null) {
                    this.p = qVar3;
                } else {
                    qVar.f = qVar3;
                }
                qVar2.f = null;
                qVar2.e = null;
                int i = this.c;
                int iF = h1.f(this);
                g1(iF, true);
                if (this.n && (i & 2) != 0 && (iF & 2) == 0) {
                    i5 i5Var = l.v(this).G;
                    this.a.d1(null);
                    i5Var.w();
                    return;
                }
                return;
            }
            qVar = qVar2;
        }
        com.google.gson.internal.b.l(jVar, "Could not find delegate: ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void g1(int i, boolean z) {
        androidx.compose.ui.q qVar;
        int i2 = this.c;
        this.c = i;
        if (i2 != i) {
            androidx.compose.ui.q qVar2 = this.a;
            if (qVar2 == this) {
                this.d = i;
            }
            boolean z2 = this.n;
            ?? r2 = this;
            if (z2) {
                while (r2 != 0) {
                    i |= r2.c;
                    r2.c = i;
                    if (r2 == qVar2) {
                        break;
                    } else {
                        r2 = r2.e;
                    }
                }
                if (z && r2 == qVar2) {
                    i = h1.f(qVar2);
                    qVar2.c = i;
                }
                int i3 = i | ((r2 == 0 || (qVar = r2.f) == null) ? 0 : qVar.d);
                for (?? r22 = r2; r22 != 0; r22 = r22.e) {
                    i3 |= r22.c;
                    r22.d = i3;
                }
            }
        }
    }
}
