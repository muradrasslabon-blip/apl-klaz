package ebk.data.entities.models.ad;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k2 implements kotlinx.serialization.internal.b0 {
    public static final k2 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        k2 k2Var = new k2();
        a = k2Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.CurrencyIsoCodeValue", k2Var, 2);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, true);
        b1Var.k("localized-label", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                str = (String) aVarB.A(eVar, 0, kotlinx.serialization.internal.o1.a, str);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                str2 = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str2);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new m2(i, str, str2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        m2 m2Var = (m2) obj;
        m2Var.getClass();
        String str = m2Var.b;
        String str2 = m2Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 0, kotlinx.serialization.internal.o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 1, kotlinx.serialization.internal.o1.a, str);
        }
        bVarB.c(eVar);
    }
}
