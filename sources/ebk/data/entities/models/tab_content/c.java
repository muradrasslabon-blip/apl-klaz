package ebk.data.entities.models.tab_content;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements kotlinx.serialization.internal.b0 {
    public static final c a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        c cVar = new c();
        a = cVar;
        b1 b1Var = new b1("ebk.data.entities.models.tab_content.ContentBlock", cVar, 9);
        b1Var.k("id", true);
        b1Var.k("title", true);
        b1Var.k("subtitle", true);
        b1Var.k("type", true);
        b1Var.k("link", true);
        b1Var.k("linkTitle", true);
        b1Var.k("component", true);
        b1Var.k("showSurvey", true);
        b1Var.k("items", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = e.j;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, kotlinx.serialization.internal.g.a, hVarArr[8].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = e.j;
        Object obj = null;
        boolean z = true;
        List list = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        int i = 0;
        boolean zX = false;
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
                    strM6 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    strM7 = aVarB.m(eVar, 6);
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
        return new e(i, strM, strM2, strM3, strM4, strM5, strM6, strM7, zX, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        List list = eVar.i;
        boolean z = eVar.h;
        String str = eVar.g;
        String str2 = eVar.f;
        String str3 = eVar.e;
        String str4 = eVar.d;
        String str5 = eVar.c;
        String str6 = eVar.b;
        String str7 = eVar.a;
        kotlinx.serialization.descriptors.e eVar2 = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar2);
        kotlin.h[] hVarArr = e.j;
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(str7, "")) {
            bVarB.B(eVar2, 0, str7);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.B(eVar2, 1, str6);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar2, 2, str5);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar2, 3, str4);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar2, 4, str3);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar2, 5, str2);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar2, 6, str);
        }
        if (bVarB.q(eVar2) || !z) {
            bVarB.z(eVar2, 7, z);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar2, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list);
        }
        bVarB.c(eVar2);
    }
}
