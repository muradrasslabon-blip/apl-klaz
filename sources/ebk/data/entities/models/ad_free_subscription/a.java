package ebk.data.entities.models.ad_free_subscription;

import androidx.transition.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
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
        b1 b1Var = new b1("ebk.data.entities.models.ad_free_subscription.AdFreeSubscriptionResponse", aVar, 3);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, false);
        b1Var.k("status", false);
        b1Var.k("currentPeriodEnd", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = c.d;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(gVar), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d(gVar)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = c.d;
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        e eVar2 = null;
        Boolean bool2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                bool = (Boolean) aVarB.A(eVar, 0, kotlinx.serialization.internal.g.a, bool);
                i |= 1;
            } else if (iN == 1) {
                eVar2 = (e) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), eVar2);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                bool2 = (Boolean) aVarB.A(eVar, 2, kotlinx.serialization.internal.g.a, bool2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new c(i, bool, eVar2, bool2);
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
        kotlin.h[] hVarArr = c.d;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        bVarB.k(eVar, 0, gVar, cVar.a);
        bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), cVar.b);
        bVarB.k(eVar, 2, gVar, cVar.c);
        bVarB.c(eVar);
    }
}
