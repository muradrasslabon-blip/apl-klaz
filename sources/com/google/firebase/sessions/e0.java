package com.google.firebase.sessions;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e0 implements kotlinx.serialization.internal.b0 {
    public static final e0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e0 e0Var = new e0();
        a = e0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("com.google.firebase.sessions.SessionData", e0Var, 3);
        b1Var.k("sessionDetails", false);
        b1Var.k("backgroundTime", true);
        b1Var.k("processDataMap", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] a() {
        return kotlinx.serialization.internal.z0.b;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{i0.a, io.ktor.utils.io.charsets.b.d(y0.a), io.ktor.utils.io.charsets.b.d(g0.d[2])};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlinx.serialization.b[] bVarArr = g0.d;
        boolean z = true;
        int i = 0;
        k0 k0Var = null;
        a1 a1Var = null;
        Map map = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                k0Var = (k0) aVarB.D(eVar, 0, i0.a, k0Var);
                i |= 1;
            } else if (iN == 1) {
                a1Var = (a1) aVarB.A(eVar, 1, y0.a, a1Var);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                map = (Map) aVarB.A(eVar, 2, bVarArr[2], map);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new g0(i, k0Var, a1Var, map);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        g0 g0Var = (g0) obj;
        g0Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlinx.serialization.b[] bVarArr = g0.d;
        i0 i0Var = i0.a;
        k0 k0Var = g0Var.a;
        Map map = g0Var.c;
        a1 a1Var = g0Var.b;
        bVarB.g(eVar, 0, i0Var, k0Var);
        if (bVarB.q(eVar) || a1Var != null) {
            bVarB.k(eVar, 1, y0.a, a1Var);
        }
        if (bVarB.q(eVar) || map != null) {
            bVarB.k(eVar, 2, bVarArr[2], map);
        }
        bVarB.c(eVar);
    }
}
