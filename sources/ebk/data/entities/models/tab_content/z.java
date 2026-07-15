package ebk.data.entities.models.tab_content;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.tab_content.FilterOption;
import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z implements kotlinx.serialization.internal.b0 {
    public static final z a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        z zVar = new z();
        a = zVar;
        b1 b1Var = new b1("Slider", zVar, 9);
        b1Var.k("id", false);
        b1Var.k("localizedLabel", true);
        b1Var.k("selectedValue", true);
        b1Var.k("step", false);
        b1Var.k("min", false);
        b1Var.k("max", false);
        b1Var.k("unit", true);
        b1Var.k("isAttribute", true);
        b1Var.k("values", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = FilterOption.Slider.k;
        o1 o1Var = o1.a;
        kotlinx.serialization.internal.a0 a0Var = kotlinx.serialization.internal.a0.a;
        return new kotlinx.serialization.b[]{o1Var, io.ktor.utils.io.charsets.b.d(o1Var), kotlinx.serialization.internal.j0.a, a0Var, a0Var, a0Var, io.ktor.utils.io.charsets.b.d(o1Var), kotlinx.serialization.internal.g.a, hVarArr[8].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = FilterOption.Slider.k;
        Object obj = null;
        List list = null;
        String strM = null;
        String str = null;
        String str2 = null;
        float fR = 0.0f;
        float fR2 = 0.0f;
        float fR3 = 0.0f;
        int i = 0;
        int iK = 0;
        boolean zX = false;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    str = (String) aVarB.A(eVar, 1, o1.a, str);
                    i |= 2;
                    break;
                case 2:
                    iK = aVarB.k(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    fR = aVarB.r(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    fR2 = aVarB.r(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    fR3 = aVarB.r(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    str2 = (String) aVarB.A(eVar, 6, o1.a, str2);
                    i |= 64;
                    break;
                case 7:
                    zX = aVarB.x(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    list = (List) aVarB.D(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new FilterOption.Slider(i, strM, str, iK, fR, fR2, fR3, str2, zX, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        FilterOption.Slider slider = (FilterOption.Slider) obj;
        slider.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = FilterOption.Slider.k;
        String str = slider.b;
        List list = slider.j;
        boolean z = slider.i;
        String str2 = slider.h;
        float f = slider.g;
        float f2 = slider.f;
        float f3 = slider.e;
        int i = slider.d;
        String str3 = slider.c;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 1, o1.a, str3);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(2, i, eVar);
        }
        bVarB.v(eVar, 3, f3);
        bVarB.v(eVar, 4, f2);
        bVarB.v(eVar, 5, f);
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 6, o1.a, str2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 7, z);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, FilterOption.a(f2, f, f3))) {
            bVarB.g(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
