package ebk.data.entities.models.location;

import androidx.transition.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements kotlinx.serialization.internal.b0 {
    public static final t a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        t tVar = new t();
        a = tVar;
        b1 b1Var = new b1("ebk.data.entities.models.location.LocationsResponse.Node", tVar, 1);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{o.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        q qVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    l0.e(iN);
                    return null;
                }
                qVar = (q) aVarB.D(eVar, 0, o.a, qVar);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new v(i, qVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        v vVar = (v) obj;
        vVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.g(eVar, 0, o.a, vVar.a);
        bVarB.c(eVar);
    }
}
