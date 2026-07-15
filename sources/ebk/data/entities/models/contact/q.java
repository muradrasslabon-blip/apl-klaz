package ebk.data.entities.models.contact;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements kotlinx.serialization.internal.b0 {
    public static final q a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        q qVar = new q();
        a = qVar;
        b1 b1Var = new b1("ebk.data.entities.models.contact.ContactFieldResponse", qVar, 9);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k("displayName", true);
        b1Var.k("trackingName", true);
        b1Var.k("trackingId", true);
        b1Var.k("type", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, true);
        b1Var.k("displayValue", true);
        b1Var.k("mandatory", true);
        b1Var.k("options", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = s.j;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.g.a), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[8].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = s.j;
        List list = null;
        boolean z = true;
        Boolean bool = null;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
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
                    str2 = (String) aVarB.A(eVar, 1, o1.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) aVarB.A(eVar, 2, o1.a, str3);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) aVarB.A(eVar, 3, o1.a, str4);
                    i |= 8;
                    break;
                case 4:
                    str5 = (String) aVarB.A(eVar, 4, o1.a, str5);
                    i |= 16;
                    break;
                case 5:
                    str6 = (String) aVarB.A(eVar, 5, o1.a, str6);
                    i |= 32;
                    break;
                case 6:
                    str7 = (String) aVarB.A(eVar, 6, o1.a, str7);
                    i |= 64;
                    break;
                case 7:
                    bool = (Boolean) aVarB.A(eVar, 7, kotlinx.serialization.internal.g.a, bool);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    list = (List) aVarB.A(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new s(i, str, str2, str3, str4, str5, str6, str7, bool, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        s sVar = (s) obj;
        sVar.getClass();
        List list = sVar.i;
        Boolean bool = sVar.h;
        String str = sVar.g;
        String str2 = sVar.f;
        String str3 = sVar.e;
        String str4 = sVar.d;
        String str5 = sVar.c;
        String str6 = sVar.b;
        String str7 = sVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = s.j;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str7, "")) {
            bVarB.k(eVar, 0, o1.a, str7);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.k(eVar, 1, o1.a, str6);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.k(eVar, 2, o1.a, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.k(eVar, 3, o1.a, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.k(eVar, 4, o1.a, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.k(eVar, 5, o1.a, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.k(eVar, 6, o1.a, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(bool, Boolean.FALSE)) {
            bVarB.k(eVar, 7, kotlinx.serialization.internal.g.a, bool);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.k(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
