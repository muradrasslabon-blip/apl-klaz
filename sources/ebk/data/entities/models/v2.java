package ebk.data.entities.models;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v2 implements kotlinx.serialization.internal.b0 {
    public static final v2 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        v2 v2Var = new v2();
        a = v2Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.SearchCategoryMetadataResponse.Node", v2Var, 1);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{p2.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        r2 r2Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                r2Var = (r2) aVarB.D(eVar, 0, p2.a, r2Var);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new x2(i, r2Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        x2 x2Var = (x2) obj;
        x2Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.g(eVar, 0, p2.a, x2Var.a);
        bVarB.c(eVar);
    }
}
