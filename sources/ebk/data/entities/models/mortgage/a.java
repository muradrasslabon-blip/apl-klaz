package ebk.data.entities.models.mortgage;

import androidx.transition.l0;
import kotlinx.serialization.internal.a0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.mortgage.InterestRateSettings", aVar, 4);
        b1Var.k("defaultValue", false);
        b1Var.k("min", false);
        b1Var.k("max", false);
        b1Var.k("step", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        a0 a0Var = a0.a;
        return new kotlinx.serialization.b[]{a0Var, a0Var, a0Var, a0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        float fR = 0.0f;
        float fR2 = 0.0f;
        float fR3 = 0.0f;
        float fR4 = 0.0f;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                fR = aVarB.r(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                fR2 = aVarB.r(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                fR3 = aVarB.r(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                fR4 = aVarB.r(eVar, 3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new c(fR, fR2, fR3, fR4, i);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.v(eVar, 0, cVar.a);
        bVarB.v(eVar, 1, cVar.b);
        bVarB.v(eVar, 2, cVar.c);
        bVarB.v(eVar, 3, cVar.d);
        bVarB.c(eVar);
    }
}
