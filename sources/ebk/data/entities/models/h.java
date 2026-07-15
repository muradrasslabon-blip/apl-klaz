package ebk.data.entities.models;

import ebk.data.entities.models.payment.w7;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements kotlinx.serialization.internal.b0 {
    public static final h a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h hVar = new h();
        a = hVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.AdditionalButton", hVar, 5);
        b1Var.k("link", true);
        b1Var.k("text", true);
        b1Var.k("variant", true);
        b1Var.k("trackingIdentifier", true);
        b1Var.k("icPlacementTrackingIdentifier", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = AdditionalButton.f;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, hVarArr[2].getValue(), o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = AdditionalButton.f;
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        w7 w7Var = null;
        String strM3 = null;
        String strM4 = null;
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
                w7Var = (w7) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), w7Var);
                i |= 4;
            } else if (iN == 3) {
                strM3 = aVarB.m(eVar, 3);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM4 = aVarB.m(eVar, 4);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new AdditionalButton(i, strM, strM2, w7Var, strM3, strM4);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        AdditionalButton additionalButton = (AdditionalButton) obj;
        additionalButton.getClass();
        String str = additionalButton.e;
        String str2 = additionalButton.d;
        w7 w7Var = additionalButton.c;
        String str3 = additionalButton.b;
        String str4 = additionalButton.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = AdditionalButton.f;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 0, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 1, str3);
        }
        if (bVarB.q(eVar) || w7Var != w7.UNKNOWN) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), w7Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 3, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 4, str);
        }
        bVarB.c(eVar);
    }
}
