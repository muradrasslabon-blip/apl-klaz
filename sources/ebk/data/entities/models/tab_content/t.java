package ebk.data.entities.models.tab_content;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import ebk.data.entities.models.tab_content.FilterOption;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements kotlinx.serialization.internal.b0 {
    public static final t a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        t tVar = new t();
        a = tVar;
        b1 b1Var = new b1("NumberInput", tVar, 6);
        b1Var.k("id", false);
        b1Var.k("localizedLabel", true);
        b1Var.k("unit", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.VALUE, true);
        b1Var.k("placeholder", true);
        b1Var.k("isAttribute", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), o1Var, kotlinx.serialization.internal.g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String strM2 = null;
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
                    str = (String) aVarB.A(eVar, 1, o1.a, str);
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
                    strM2 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    zX = aVarB.x(eVar, 5);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new FilterOption.NumberInput(strM, str, i, zX, str2, str3, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        FilterOption.NumberInput numberInput = (FilterOption.NumberInput) obj;
        numberInput.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = numberInput.b;
        boolean z = numberInput.g;
        String str2 = numberInput.f;
        String str3 = numberInput.e;
        String str4 = numberInput.d;
        String str5 = numberInput.c;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || str5 != null) {
            bVarB.k(eVar, 1, o1.a, str5);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 2, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 3, o1.a, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 4, str2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 5, z);
        }
        bVarB.c(eVar);
    }
}
