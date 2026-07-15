package ebk.data.entities.models.notification_center;

import androidx.transition.l0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.p0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements kotlinx.serialization.internal.b0 {
    public static final v a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        v vVar = new v();
        a = vVar;
        b1 b1Var = new b1("ebk.data.entities.models.notification_center.NotificationData.StoreData", vVar, 2);
        b1Var.k("id", false);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{p0.a, io.ktor.utils.io.charsets.b.d(o1.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        long jG = 0;
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                jG = aVarB.g(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    l0.e(iN);
                    return null;
                }
                str = (String) aVarB.A(eVar, 1, o1.a, str);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new x(i, jG, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        x xVar = (x) obj;
        xVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        long j = xVar.a;
        String str = xVar.b;
        bVarB.E(eVar, 0, j);
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 1, o1.a, str);
        }
        bVarB.c(eVar);
    }
}
