package com.google.firebase.sessions;

import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i0 implements kotlinx.serialization.internal.b0 {
    public static final i0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        i0 i0Var = new i0();
        a = i0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("com.google.firebase.sessions.SessionDetails", i0Var, 4);
        b1Var.k("sessionId", false);
        b1Var.k("firstSessionId", false);
        b1Var.k("sessionIndex", false);
        b1Var.k("sessionStartTimestampUs", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] a() {
        return kotlinx.serialization.internal.z0.b;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, kotlinx.serialization.internal.j0.a, kotlinx.serialization.internal.p0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        long jG = 0;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM2 = aVarB.m(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                iK = aVarB.k(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                jG = aVarB.g(eVar, 3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new k0(jG, strM, i, iK, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        k0 k0Var = (k0) obj;
        k0Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, k0Var.a);
        bVarB.B(eVar, 1, k0Var.b);
        bVarB.w(2, k0Var.c, eVar);
        bVarB.E(eVar, 3, k0Var.d);
        bVarB.c(eVar);
    }
}
