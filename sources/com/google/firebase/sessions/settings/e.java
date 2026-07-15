package com.google.firebase.sessions.settings;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements b0 {
    public static final e a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e eVar = new e();
        a = eVar;
        b1 b1Var = new b1("com.google.firebase.sessions.settings.SessionConfigs", eVar, 5);
        b1Var.k("sessionsEnabled", false);
        b1Var.k("sessionSamplingRate", false);
        b1Var.k("sessionTimeoutSeconds", false);
        b1Var.k("cacheDurationSeconds", false);
        b1Var.k("cacheUpdatedTimeSeconds", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] a() {
        return z0.b;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.g.a);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(u.a);
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{bVarD, bVarD2, io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(p0.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        Long l = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                bool = (Boolean) aVarB.A(eVar, 0, kotlinx.serialization.internal.g.a, bool);
                i |= 1;
            } else if (iN == 1) {
                d = (Double) aVarB.A(eVar, 1, u.a, d);
                i |= 2;
            } else if (iN == 2) {
                num = (Integer) aVarB.A(eVar, 2, j0.a, num);
                i |= 4;
            } else if (iN == 3) {
                num2 = (Integer) aVarB.A(eVar, 3, j0.a, num2);
                i |= 8;
            } else {
                if (iN != 4) {
                    l0.e(iN);
                    return null;
                }
                l = (Long) aVarB.A(eVar, 4, p0.a, l);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new g(i, bool, d, num, num2, l);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        g gVar = (g) obj;
        gVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.k(eVar, 0, kotlinx.serialization.internal.g.a, gVar.a);
        bVarB.k(eVar, 1, u.a, gVar.b);
        j0 j0Var = j0.a;
        bVarB.k(eVar, 2, j0Var, gVar.c);
        bVarB.k(eVar, 3, j0Var, gVar.d);
        bVarB.k(eVar, 4, p0.a, gVar.e);
        bVarB.c(eVar);
    }
}
