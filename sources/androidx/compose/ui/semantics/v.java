package androidx.compose.ui.semantics;

import androidx.collection.r0;
import androidx.compose.animation.l0;
import androidx.compose.ui.node.g0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.y1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v {
    public final androidx.compose.ui.q a;
    public final boolean b;
    public final g0 c;
    public final p d;
    public boolean e;
    public v f;
    public final int g;

    public v(androidx.compose.ui.q qVar, boolean z, g0 g0Var, p pVar) {
        this.a = qVar;
        this.b = z;
        this.c = g0Var;
        this.d = pVar;
        this.g = g0Var.b;
    }

    public static /* synthetic */ List j(int i, v vVar) {
        return vVar.i((i & 1) != 0 ? !vVar.b : false, (i & 2) == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.b] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.b] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final androidx.compose.ui.geometry.c a(g1 g1Var) {
        ?? E;
        v vVarL = l();
        if (vVarL == null) {
            return androidx.compose.ui.geometry.c.e;
        }
        androidx.compose.ui.q qVar = (androidx.compose.ui.q) vVarL.c.G.g;
        if ((qVar.d & 8) != 0) {
            loop0: while (qVar != null) {
                if ((qVar.c & 8) != 0) {
                    E = qVar;
                    ?? bVar = 0;
                    while (E != 0) {
                        if (E instanceof y1) {
                            if (((y1) E).j()) {
                                break loop0;
                            }
                        } else if ((E.c & 8) != 0 && (E instanceof androidx.compose.ui.node.k)) {
                            androidx.compose.ui.q qVar2 = ((androidx.compose.ui.node.k) E).p;
                            int i = 0;
                            E = E;
                            bVar = bVar;
                            while (qVar2 != null) {
                                if ((qVar2.c & 8) != 0) {
                                    i++;
                                    bVar = bVar;
                                    if (i == 1) {
                                        E = qVar2;
                                    } else {
                                        if (bVar == 0) {
                                            bVar = new androidx.compose.runtime.collection.b(new androidx.compose.ui.q[16], 0);
                                        }
                                        if (E != 0) {
                                            bVar.b(E);
                                            E = 0;
                                        }
                                        bVar.b(qVar2);
                                    }
                                }
                                qVar2 = qVar2.f;
                                E = E;
                                bVar = bVar;
                            }
                            if (i == 1) {
                            }
                        }
                        E = androidx.compose.ui.node.l.e(bVar);
                    }
                }
                if ((qVar.d & 8) == 0) {
                    break;
                }
                qVar = qVar.f;
            }
            E = 0;
        } else {
            E = 0;
        }
        y1 y1Var = (y1) E;
        g1 g1VarT = y1Var != null ? androidx.compose.ui.node.l.t(y1Var, 8) : null;
        return g1VarT == null ? vVarL.a(g1Var) : g1VarT.B(g1Var, true);
    }

    public final v b(l lVar, Function1 function1) {
        p pVar = new p();
        pVar.c = false;
        pVar.d = false;
        function1.invoke(pVar);
        v vVar = new v(new u(function1), false, new g0(true, this.g + (lVar != null ? 1000000000 : 2000000000)), pVar);
        vVar.e = true;
        vVar.f = this;
        return vVar;
    }

    public final void c(g0 g0Var, ArrayList arrayList) {
        androidx.compose.runtime.collection.b bVarZ = g0Var.z();
        Object[] objArr = bVarZ.a;
        int i = bVarZ.c;
        for (int i2 = 0; i2 < i; i2++) {
            g0 g0Var2 = (g0) objArr[i2];
            if (g0Var2.I() && !g0Var2.Z) {
                if (g0Var2.G.p(8)) {
                    arrayList.add(y.a(g0Var2, this.b));
                } else {
                    c(g0Var2, arrayList);
                }
            }
        }
    }

    public final g1 d() {
        if (!this.e) {
            y1 y1VarF = f();
            return y1VarF != null ? androidx.compose.ui.node.l.t(y1VarF, 8) : (androidx.compose.ui.node.t) this.c.G.d;
        }
        v vVarL = l();
        if (vVarL != null) {
            return vVarL.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        p(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            v vVar = (v) arrayList.get(size2);
            if (vVar.m()) {
                arrayList2.add(vVar);
            } else if (!vVar.d.d) {
                vVar.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.b] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.b] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [androidx.compose.runtime.collection.b] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [androidx.compose.runtime.collection.b] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v10 */
    public final y1 f() {
        ?? E;
        boolean z = this.d.c;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        g0 g0Var = this.c;
        if (z) {
            androidx.compose.ui.q qVar = (androidx.compose.ui.q) g0Var.G.g;
            if ((qVar.d & 8) != 0) {
                E = 0;
                while (qVar != null) {
                    if ((qVar.c & 8) != 0) {
                        ?? E2 = qVar;
                        ?? bVar = 0;
                        while (E2 != 0) {
                            if (E2 instanceof y1) {
                                y1 y1Var = (y1) E2;
                                if (y1Var.j()) {
                                    if (y1Var.O0()) {
                                        return y1Var;
                                    }
                                    if (E == 0) {
                                        E = y1Var;
                                    }
                                }
                            } else if ((E2.c & 8) != 0 && (E2 instanceof androidx.compose.ui.node.k)) {
                                androidx.compose.ui.q qVar2 = ((androidx.compose.ui.node.k) E2).p;
                                int i = 0;
                                E2 = E2;
                                bVar = bVar;
                                while (qVar2 != null) {
                                    if ((qVar2.c & 8) != 0) {
                                        i++;
                                        bVar = bVar;
                                        if (i == 1) {
                                            E2 = qVar2;
                                        } else {
                                            if (bVar == 0) {
                                                bVar = new androidx.compose.runtime.collection.b(new androidx.compose.ui.q[16], 0);
                                            }
                                            if (E2 != 0) {
                                                bVar.b(E2);
                                                E2 = 0;
                                            }
                                            bVar.b(qVar2);
                                        }
                                    }
                                    qVar2 = qVar2.f;
                                    E2 = E2;
                                    bVar = bVar;
                                }
                                if (i == 1) {
                                }
                            }
                            E2 = androidx.compose.ui.node.l.e(bVar);
                        }
                    }
                    if ((qVar.d & 8) == 0) {
                        break;
                    }
                    qVar = qVar.f;
                    E = E;
                }
                r4 = E;
            }
        } else {
            androidx.compose.ui.q qVar3 = (androidx.compose.ui.q) g0Var.G.g;
            if ((qVar3.d & 8) != 0) {
                loop3: while (qVar3 != null) {
                    if ((qVar3.c & 8) != 0) {
                        E = qVar3;
                        ?? bVar2 = 0;
                        while (E != 0) {
                            if (E instanceof y1) {
                                if (((y1) E).j()) {
                                    r4 = E;
                                }
                            } else if ((E.c & 8) != 0 && (E instanceof androidx.compose.ui.node.k)) {
                                androidx.compose.ui.q qVar4 = ((androidx.compose.ui.node.k) E).p;
                                int i2 = 0;
                                E = E;
                                bVar2 = bVar2;
                                while (qVar4 != null) {
                                    if ((qVar4.c & 8) != 0) {
                                        i2++;
                                        bVar2 = bVar2;
                                        if (i2 == 1) {
                                            E = qVar4;
                                        } else {
                                            if (bVar2 == 0) {
                                                bVar2 = new androidx.compose.runtime.collection.b(new androidx.compose.ui.q[16], 0);
                                            }
                                            if (E != 0) {
                                                bVar2.b(E);
                                                E = 0;
                                            }
                                            bVar2.b(qVar4);
                                        }
                                    }
                                    qVar4 = qVar4.f;
                                    E = E;
                                    bVar2 = bVar2;
                                }
                                if (i2 == 1) {
                                }
                            }
                            E = androidx.compose.ui.node.l.e(bVar2);
                        }
                    }
                    if ((qVar3.d & 8) == 0) {
                        break;
                    }
                    qVar3 = qVar3.f;
                }
            }
        }
        return (y1) r4;
    }

    public final androidx.compose.ui.geometry.c g() {
        g1 g1VarD = d();
        if (g1VarD != null) {
            if (!g1VarD.a1().n) {
                g1VarD = null;
            }
            if (g1VarD != null) {
                return androidx.compose.ui.layout.e0.j(g1VarD).B(g1VarD, true);
            }
        }
        return androidx.compose.ui.geometry.c.e;
    }

    public final androidx.compose.ui.geometry.c h() {
        g1 g1VarD = d();
        if (g1VarD != null) {
            if (!g1VarD.a1().n) {
                g1VarD = null;
            }
            if (g1VarD != null) {
                return androidx.compose.ui.layout.e0.g(g1VarD, true);
            }
        }
        return androidx.compose.ui.geometry.c.e;
    }

    public final List i(boolean z, boolean z2) {
        if (!z && this.d.d) {
            return kotlin.collections.g0.a;
        }
        ArrayList arrayList = new ArrayList();
        if (!m()) {
            return p(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final p k() {
        boolean zM = m();
        p pVar = this.d;
        if (!zM) {
            return pVar;
        }
        p pVarC = pVar.c();
        o(new ArrayList(), pVarC);
        return pVarC;
    }

    public final v l() {
        g0 g0VarV;
        v vVar = this.f;
        if (vVar != null) {
            return vVar;
        }
        g0 g0Var = this.c;
        boolean z = this.b;
        if (z) {
            g0VarV = g0Var.v();
            while (g0VarV != null) {
                p pVarX = g0VarV.x();
                if (pVarX != null && pVarX.c) {
                    break;
                }
                g0VarV = g0VarV.v();
            }
            g0VarV = null;
        } else {
            g0VarV = null;
        }
        if (g0VarV == null) {
            g0 g0VarV2 = g0Var.v();
            while (true) {
                if (g0VarV2 == null) {
                    g0VarV = null;
                    break;
                }
                if (g0VarV2.G.p(8)) {
                    g0VarV = g0VarV2;
                    break;
                }
                g0VarV2 = g0VarV2.v();
            }
        }
        if (g0VarV == null) {
            return null;
        }
        return y.a(g0VarV, z);
    }

    public final boolean m() {
        return this.b && this.d.c;
    }

    public final boolean n() {
        if (this.e || !j(4, this).isEmpty()) {
            return false;
        }
        g0 g0VarV = this.c.v();
        while (true) {
            if (g0VarV == null) {
                g0VarV = null;
                break;
            }
            p pVarX = g0VarV.x();
            if (pVarX != null && pVarX.c) {
                break;
            }
            g0VarV = g0VarV.v();
        }
        return g0VarV == null;
    }

    public final void o(ArrayList arrayList, p pVar) {
        if (this.d.d) {
            return;
        }
        p(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            v vVar = (v) arrayList.get(size2);
            if (!vVar.m()) {
                pVar.g(vVar.d);
                vVar.o(arrayList, pVar);
            }
        }
    }

    public final List p(ArrayList arrayList, boolean z) {
        if (this.e) {
            return kotlin.collections.g0.a;
        }
        c(this.c, arrayList);
        if (z) {
            p pVar = this.d;
            r0 r0Var = pVar.a;
            Object objG = r0Var.g(z.y);
            if (objG == null) {
                objG = null;
            }
            l lVar = (l) objG;
            if (lVar != null && pVar.c && !arrayList.isEmpty()) {
                arrayList.add(b(lVar, new l0(lVar, 25)));
            }
            c0 c0Var = z.a;
            if (r0Var.c(c0Var) && !arrayList.isEmpty() && pVar.c) {
                Object objG2 = r0Var.g(c0Var);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                String str = list != null ? (String) kotlin.collections.e0.M(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new t(str, 0)));
                }
            }
        }
        return arrayList;
    }
}
