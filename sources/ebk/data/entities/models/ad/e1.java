package ebk.data.entities.models.ad;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e1 implements kotlinx.serialization.internal.b0 {
    public static final e1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e1 e1Var = new e1();
        a = e1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.Attribute", e1Var, 9);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, true);
        b1Var.k("internalValue", true);
        b1Var.k("label", true);
        b1Var.k("unit", true);
        b1Var.k("isDateType", true);
        b1Var.k("showInSearch", true);
        b1Var.k("groupName", true);
        b1Var.k("groupLocalizedLabel", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, gVar, gVar, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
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
                    strM3 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM4 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM5 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    zX = aVarB.x(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    zX2 = aVarB.x(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    strM6 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    strM7 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new Attribute(i, strM, strM2, strM3, strM4, strM5, zX, zX2, strM6, strM7);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        Attribute attribute = (Attribute) obj;
        attribute.getClass();
        String str = attribute.i;
        String str2 = attribute.h;
        boolean z = attribute.g;
        boolean z2 = attribute.f;
        String str3 = attribute.e;
        String str4 = attribute.d;
        String str5 = attribute.c;
        String str6 = attribute.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.B(eVar, 0, str6);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(attribute.b, "")) {
            bVarB.B(eVar, 1, attribute.b);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 2, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 3, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 4, str3);
        }
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 5, z2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 6, z);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 7, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 8, str);
        }
        bVarB.c(eVar);
    }
}
