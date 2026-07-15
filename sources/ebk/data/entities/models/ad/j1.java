package ebk.data.entities.models.ad;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j1 implements kotlinx.serialization.internal.b0 {
    public static final j1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j1 j1Var = new j1();
        a = j1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.AttributeValue", j1Var, 3);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, true);
        b1Var.k("range", true);
        b1Var.k("localized-label", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = l1.d;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = l1.d;
        boolean z = true;
        int i = 0;
        String str = null;
        ebk.data.entities.models.l4 l4Var = null;
        String str2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                str = (String) aVarB.A(eVar, 0, kotlinx.serialization.internal.o1.a, str);
                i |= 1;
            } else if (iN == 1) {
                l4Var = (ebk.data.entities.models.l4) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), l4Var);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                str2 = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new l1(i, str, l4Var, str2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        l1 l1Var = (l1) obj;
        l1Var.getClass();
        String str = l1Var.c;
        ebk.data.entities.models.l4 l4Var = l1Var.b;
        String str2 = l1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = l1.d;
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 0, kotlinx.serialization.internal.o1.a, str2);
        }
        if (bVarB.q(eVar) || l4Var != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), l4Var);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 2, kotlinx.serialization.internal.o1.a, str);
        }
        bVarB.c(eVar);
    }
}
