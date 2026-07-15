package de.kleinanzeigen.liberty.platinum.model;

import androidx.transition.l0;
import java.util.List;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements kotlinx.serialization.internal.b0 {
    public static final i a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        i iVar = new i();
        a = iVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.platinum.model.PlatinumRequestBody", iVar, 4);
        b1Var.k("userInfo", false);
        b1Var.k("requestInfo", false);
        b1Var.k("searchQueries", false);
        b1Var.k("tracking", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{a0.a, r.a, k.e[2].getValue(), x.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = k.e;
        boolean z = true;
        int i = 0;
        c0 c0Var = null;
        t tVar = null;
        List list = null;
        z zVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                c0Var = (c0) aVarB.D(eVar, 0, a0.a, c0Var);
                i |= 1;
            } else if (iN == 1) {
                tVar = (t) aVarB.D(eVar, 1, r.a, tVar);
                i |= 2;
            } else if (iN == 2) {
                list = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                zVar = (z) aVarB.D(eVar, 3, x.a, zVar);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new k(i, c0Var, tVar, list, zVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        k kVar = (k) obj;
        kVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = k.e;
        bVarB.g(eVar, 0, a0.a, kVar.a);
        bVarB.g(eVar, 1, r.a, kVar.b);
        bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), kVar.c);
        bVarB.g(eVar, 3, x.a, kVar.d);
        bVarB.c(eVar);
    }
}
