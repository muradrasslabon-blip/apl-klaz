package ebk.data.entities.models.notification_center;

import androidx.transition.l0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements kotlinx.serialization.internal.b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.notification_center.Notification", aVar, 6);
        b1Var.k("notificationId", false);
        b1Var.k("notificationType", false);
        b1Var.k("timestamp", true);
        b1Var.k("read", true);
        b1Var.k("seen", true);
        b1Var.k("data", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, kotlinx.serialization.internal.u.a, gVar, gVar, e.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        String strM = null;
        String strM2 = null;
        b0 b0Var = null;
        double dC = 0.0d;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    dC = aVarB.C(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    zX = aVarB.x(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    zX2 = aVarB.x(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    b0Var = (b0) aVarB.D(eVar, 5, e.a, b0Var);
                    i |= 32;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new c(i, strM, strM2, dC, zX, zX2, b0Var);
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
        String str = cVar.a;
        b0 b0Var = cVar.f;
        boolean z = cVar.e;
        boolean z2 = cVar.d;
        double d = cVar.c;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, cVar.b);
        if (bVarB.q(eVar) || Double.compare(d, 0.0d) != 0) {
            bVarB.D(eVar, 2, d);
        }
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 3, z2);
        }
        if (bVarB.q(eVar) || !z) {
            bVarB.z(eVar, 4, z);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(b0Var, new b0())) {
            bVarB.g(eVar, 5, e.a, b0Var);
        }
        bVarB.c(eVar);
    }
}
