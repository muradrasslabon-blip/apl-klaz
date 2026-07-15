package ebk.data.entities.models;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i0 implements kotlinx.serialization.internal.b0 {
    public static final i0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        i0 i0Var = new i0();
        a = i0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ClickableOption", i0Var, 7);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
        b1Var.k("unit", true);
        b1Var.k("write", true);
        b1Var.k("type", true);
        b1Var.k("groupName", true);
        b1Var.k("groupLocalizedLabel", true);
        b1Var.k("localizedLabel", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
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
                    str = (String) aVarB.A(eVar, 0, kotlinx.serialization.internal.o1.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str3);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) aVarB.A(eVar, 3, kotlinx.serialization.internal.o1.a, str4);
                    i |= 8;
                    break;
                case 4:
                    str5 = (String) aVarB.A(eVar, 4, kotlinx.serialization.internal.o1.a, str5);
                    i |= 16;
                    break;
                case 5:
                    str6 = (String) aVarB.A(eVar, 5, kotlinx.serialization.internal.o1.a, str6);
                    i |= 32;
                    break;
                case 6:
                    str7 = (String) aVarB.A(eVar, 6, kotlinx.serialization.internal.o1.a, str7);
                    i |= 64;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new ClickableOption(i, str, str2, str3, str4, str5, str6, str7);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        ClickableOption clickableOption = (ClickableOption) obj;
        clickableOption.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        String str = clickableOption.a;
        String str2 = clickableOption.g;
        String str3 = clickableOption.f;
        String str4 = clickableOption.e;
        String str5 = clickableOption.d;
        String str6 = clickableOption.c;
        String str7 = clickableOption.b;
        bVarB.k(eVar, 0, o1Var, str);
        if (bVarB.q(eVar) || str7 != null) {
            bVarB.k(eVar, 1, o1Var, str7);
        }
        if (bVarB.q(eVar) || str6 != null) {
            bVarB.k(eVar, 2, o1Var, str6);
        }
        if (bVarB.q(eVar) || str5 != null) {
            bVarB.k(eVar, 3, o1Var, str5);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 4, o1Var, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 5, o1Var, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 6, o1Var, str2);
        }
        bVarB.c(eVar);
    }
}
