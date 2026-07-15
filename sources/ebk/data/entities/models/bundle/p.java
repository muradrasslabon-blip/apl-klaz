package ebk.data.entities.models.bundle;

import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements kotlinx.serialization.internal.b0 {
    public static final p a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        p pVar = new p();
        a = pVar;
        b1 b1Var = new b1("ebk.data.entities.models.bundle.AmountDomain", pVar, 3);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
        b1Var.k("localizedValue", false);
        b1Var.k(AdjustSociomantic.SCMCurrency, false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.u.a, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        double dC = 0.0d;
        String strM = null;
        String strM2 = null;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                dC = aVarB.C(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM = aVarB.m(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM2 = aVarB.m(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new AmountDomain(i, dC, strM, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        AmountDomain amountDomain = (AmountDomain) obj;
        amountDomain.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.D(eVar, 0, amountDomain.a);
        bVarB.B(eVar, 1, amountDomain.b);
        bVarB.B(eVar, 2, amountDomain.c);
        bVarB.c(eVar);
    }
}
