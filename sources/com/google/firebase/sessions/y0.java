package com.google.firebase.sessions;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y0 implements kotlinx.serialization.internal.b0 {
    public static final y0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        y0 y0Var = new y0();
        a = y0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("com.google.firebase.sessions.Time", y0Var, 3);
        b1Var.k("ms", false);
        b1Var.k("us", true);
        b1Var.k("seconds", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] a() {
        return kotlinx.serialization.internal.z0.b;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.p0 p0Var = kotlinx.serialization.internal.p0.a;
        return new kotlinx.serialization.b[]{p0Var, p0Var, p0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        long jG = 0;
        long jG2 = 0;
        long jG3 = 0;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                jG = aVarB.g(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                jG2 = aVarB.g(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                jG3 = aVarB.g(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new a1(i, jG, jG2, jG3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        a1 a1Var = (a1) obj;
        a1Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        long j = a1Var.a;
        long j2 = a1Var.c;
        long j3 = a1Var.b;
        bVarB.E(eVar, 0, j);
        if (bVarB.q(eVar) || j3 != j * 1000) {
            bVarB.E(eVar, 1, j3);
        }
        if (bVarB.q(eVar) || j2 != j / 1000) {
            bVarB.E(eVar, 2, j2);
        }
        bVarB.c(eVar);
    }
}
