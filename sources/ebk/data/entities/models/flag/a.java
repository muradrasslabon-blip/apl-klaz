package ebk.data.entities.models.flag;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.flag.FlagReason", aVar, 12);
        b1Var.k("id", false);
        b1Var.k("title", false);
        b1Var.k("hint", true);
        b1Var.k("submittable", true);
        b1Var.k("textRequired", true);
        b1Var.k("infoUrl", true);
        b1Var.k("redirectUrl", true);
        b1Var.k("allowAnonymous", true);
        b1Var.k("textPrinciples", true);
        b1Var.k("textIndicate", true);
        b1Var.k("textMinLength", true);
        b1Var.k("subreasons", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = c.m;
        o1 o1Var = o1.a;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, gVar, hVarArr[4].getValue(), o1Var, o1Var, gVar, o1Var, o1Var, j0.a, hVarArr[11].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = c.m;
        Object obj = null;
        boolean z = true;
        List list = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        d dVar = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        int iK = 0;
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
                    zX = aVarB.x(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    dVar = (d) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), dVar);
                    i |= 16;
                    break;
                case 5:
                    strM4 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    strM5 = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    zX2 = aVarB.x(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    strM6 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    strM7 = aVarB.m(eVar, 9);
                    i |= 512;
                    break;
                case 10:
                    iK = aVarB.k(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                case 11:
                    list = (List) aVarB.D(eVar, 11, (kotlinx.serialization.b) hVarArr[11].getValue(), list);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    break;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new c(i, strM, strM2, strM3, zX, dVar, strM4, strM5, zX2, strM6, strM7, iK, list);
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
        kotlin.h[] hVarArr = c.m;
        String str = cVar.a;
        List list = cVar.l;
        int i = cVar.k;
        String str2 = cVar.j;
        String str3 = cVar.i;
        boolean z = cVar.h;
        String str4 = cVar.g;
        String str5 = cVar.f;
        d dVar2 = cVar.e;
        boolean z2 = cVar.d;
        String str6 = cVar.c;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, cVar.b);
        if (bVarB.q(eVar) || !n.d(str6, "")) {
            bVarB.B(eVar, 2, str6);
        }
        if (bVarB.q(eVar) || !z2) {
            bVarB.z(eVar, 3, z2);
        }
        if (bVarB.q(eVar) || dVar2 != d.NEVER) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), dVar2);
        }
        if (bVarB.q(eVar) || !n.d(str5, "")) {
            bVarB.B(eVar, 5, str5);
        }
        if (bVarB.q(eVar) || !n.d(str4, "")) {
            bVarB.B(eVar, 6, str4);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 7, z);
        }
        if (bVarB.q(eVar) || !n.d(str3, "")) {
            bVarB.B(eVar, 8, str3);
        }
        if (bVarB.q(eVar) || !n.d(str2, "")) {
            bVarB.B(eVar, 9, str2);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(10, i, eVar);
        }
        if (bVarB.q(eVar) || !n.d(list, g0.a)) {
            bVarB.g(eVar, 11, (kotlinx.serialization.b) hVarArr[11].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
