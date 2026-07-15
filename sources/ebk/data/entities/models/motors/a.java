package ebk.data.entities.models.motors;

import androidx.transition.l0;
import kotlin.jvm.internal.n;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.g;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.motors.CallTrackingRequest", aVar, 3);
        b1Var.k("mobileDeAdId", false);
        b1Var.k("channel", true);
        b1Var.k("onClick", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM2 = aVarB.m(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                zX = aVarB.x(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new c(strM, i, strM2, zX);
    }

    @Override // kotlinx.serialization.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = cVar.a;
        boolean z = cVar.c;
        String str2 = cVar.b;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || !n.d(str2, "ANDROID")) {
            bVarB.B(eVar, 1, str2);
        }
        if (bVarB.q(eVar) || !z) {
            bVarB.z(eVar, 2, z);
        }
        bVarB.c(eVar);
    }
}
