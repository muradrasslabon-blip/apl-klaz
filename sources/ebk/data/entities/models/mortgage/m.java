package ebk.data.entities.models.mortgage;

import androidx.transition.l0;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlinx.serialization.internal.a0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements b0 {
    public static final m a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        m mVar = new m();
        a = mVar;
        b1 b1Var = new b1("ebk.data.entities.models.mortgage.MortgageSettings", mVar, 4);
        b1Var.k("additionalCosts", true);
        b1Var.k("equity", true);
        b1Var.k("loanSettings", false);
        b1Var.k("interestRateSettings", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        a0 a0Var = a0.a;
        return new kotlinx.serialization.b[]{a0Var, a0Var, d.a, a.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        float fR = 0.0f;
        float fR2 = 0.0f;
        f fVar = null;
        c cVar2 = null;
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
                fVar = (f) aVarB.D(eVar, 2, d.a, fVar);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                cVar2 = (c) aVarB.D(eVar, 3, a.a, cVar2);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new o(i, fR, fR2, fVar, cVar2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        float f = oVar.b;
        float f2 = oVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || Float.compare(f2, BitmapDescriptorFactory.HUE_RED) != 0) {
            bVarB.v(eVar, 0, f2);
        }
        if (bVarB.q(eVar) || Float.compare(f, BitmapDescriptorFactory.HUE_RED) != 0) {
            bVarB.v(eVar, 1, f);
        }
        bVarB.g(eVar, 2, d.a, oVar.c);
        bVarB.g(eVar, 3, a.a, oVar.d);
        bVarB.c(eVar);
    }
}
