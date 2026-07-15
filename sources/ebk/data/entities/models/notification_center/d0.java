package ebk.data.entities.models.notification_center;

import androidx.transition.l0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0 implements kotlinx.serialization.internal.b0 {
    public static final d0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d0 d0Var = new d0();
        a = d0Var;
        b1 b1Var = new b1("ebk.data.entities.models.notification_center.NotificationsCount", d0Var, 1);
        b1Var.k("count", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{j0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    l0.e(iN);
                    return null;
                }
                iK = aVarB.k(eVar, 0);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new f0(i, iK);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f0 f0Var = (f0) obj;
        f0Var.getClass();
        int i = f0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(0, i, eVar);
        }
        bVarB.c(eVar);
    }
}
