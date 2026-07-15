package ebk.data.entities.models.user_targeting;

import androidx.transition.l0;
import java.util.Date;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements kotlinx.serialization.internal.b0 {
    public static final q a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        q qVar = new q();
        a = qVar;
        b1 b1Var = new b1("ebk.data.entities.models.user_targeting.UserTargetingNotification", qVar, 6);
        b1Var.k("type", true);
        b1Var.k("creationDate", true);
        b1Var.k("message", true);
        b1Var.k("title", true);
        b1Var.k("receiverCount", true);
        b1Var.k("imageUrlPattern", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(ebk.data.entities.serializers.d.a), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j0.a), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        Date date = null;
        String str2 = null;
        String str3 = null;
        Integer num = null;
        String str4 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.A(eVar, 0, o1.a, str);
                    i |= 1;
                    break;
                case 1:
                    date = (Date) aVarB.A(eVar, 1, ebk.data.entities.serializers.d.a, date);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) aVarB.A(eVar, 2, o1.a, str2);
                    i |= 4;
                    break;
                case 3:
                    str3 = (String) aVarB.A(eVar, 3, o1.a, str3);
                    i |= 8;
                    break;
                case 4:
                    num = (Integer) aVarB.A(eVar, 4, j0.a, num);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) aVarB.A(eVar, 5, o1.a, str4);
                    i |= 32;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new s(i, str, date, str2, str3, num, str4);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        s sVar = (s) obj;
        sVar.getClass();
        String str = sVar.f;
        Integer num = sVar.e;
        String str2 = sVar.d;
        String str3 = sVar.c;
        Date date = sVar.b;
        String str4 = sVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 0, o1.a, str4);
        }
        if (bVarB.q(eVar) || date != null) {
            bVarB.k(eVar, 1, ebk.data.entities.serializers.d.a, date);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 2, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 3, o1.a, str2);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 4, j0.a, num);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 5, o1.a, str);
        }
        bVarB.c(eVar);
    }
}
