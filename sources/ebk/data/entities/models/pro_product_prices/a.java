package ebk.data.entities.models.pro_product_prices;

import androidx.transition.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;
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
        b1 b1Var = new b1("ebk.data.entities.models.pro_product_prices.BookableProductType", aVar, 2);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k("bookableSubscriptionPackage", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = c.c;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = c.c;
        boolean z = true;
        int i = 0;
        ebk.data.entities.models.user_profile.i iVar = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iVar = (ebk.data.entities.models.user_profile.i) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), iVar);
                i |= 1;
            } else {
                if (iN != 1) {
                    l0.e(iN);
                    return null;
                }
                list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new c(i, iVar, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        List list = cVar.b;
        ebk.data.entities.models.user_profile.i iVar = cVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = c.c;
        if (bVarB.q(eVar) || iVar != ebk.data.entities.models.user_profile.i.NO_AD_QUOTA_PRODUCT) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), iVar);
        }
        if (bVarB.q(eVar) || !n.d(list, g0.a)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
