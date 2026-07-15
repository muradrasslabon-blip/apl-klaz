package de.kleinanzeigen.liberty.bing.model;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements b0 {
    public static final d a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d dVar = new d();
        a = dVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.bing.model.BingRequestBody", dVar, 17);
        b1Var.k(SearchIntents.EXTRA_QUERY, false);
        b1Var.k("adUnitId", false);
        b1Var.k("mkt", false);
        b1Var.k("supportedProductAdExtensions", false);
        b1Var.k("textDecorations", false);
        b1Var.k("textFormat", false);
        b1Var.k("totalNumberOfAds", false);
        b1Var.k("libertyGroup", false);
        b1Var.k("pageType", false);
        b1Var.k("categoryL1", false);
        b1Var.k("categoryL2", false);
        b1Var.k("darkMode", false);
        b1Var.k("backfill", false);
        b1Var.k("revenueLabsTests", false);
        b1Var.k("platform", false);
        b1Var.k("style", false);
        b1Var.k("pageNumber", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = f.r;
        o1 o1Var = o1.a;
        j0 j0Var = j0.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[3].getValue());
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD4 = io.ktor.utils.io.charsets.b.d(j0Var);
        kotlinx.serialization.b bVarD5 = io.ktor.utils.io.charsets.b.d(j0Var);
        kotlinx.serialization.b bVarD6 = io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[13].getValue());
        kotlinx.serialization.b bVarD7 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD8 = io.ktor.utils.io.charsets.b.d(j0Var);
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{o1Var, j0Var, o1Var, bVarD, gVar, bVarD2, j0Var, bVarD3, o1Var, bVarD4, bVarD5, gVar, gVar, bVarD6, o1Var, bVarD7, bVarD8};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        int i;
        String str;
        int i2;
        String str2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = f.r;
        String str3 = null;
        List list = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        String str4 = null;
        int i3 = 0;
        String strM = null;
        int iK = 0;
        String strM2 = null;
        List list2 = null;
        boolean zX = false;
        String str5 = null;
        int iK2 = 0;
        String strM3 = null;
        boolean z = true;
        boolean zX2 = false;
        boolean zX3 = false;
        String strM4 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    i = iK;
                    z = false;
                    iK = i;
                    break;
                case 0:
                    i = iK;
                    i3 |= 1;
                    strM = aVarB.m(eVar, 0);
                    iK = i;
                    break;
                case 1:
                    str2 = strM;
                    iK = aVarB.k(eVar, 1);
                    i3 |= 2;
                    strM = str2;
                    break;
                case 2:
                    str2 = strM;
                    strM2 = aVarB.m(eVar, 2);
                    i3 |= 4;
                    strM = str2;
                    break;
                case 3:
                    str = strM;
                    i = iK;
                    list2 = (List) aVarB.A(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list2);
                    i3 |= 8;
                    strM = str;
                    iK = i;
                    break;
                case 4:
                    str2 = strM;
                    zX = aVarB.x(eVar, 4);
                    i3 |= 16;
                    strM = str2;
                    break;
                case 5:
                    str = strM;
                    i = iK;
                    str5 = (String) aVarB.A(eVar, 5, o1.a, str5);
                    i3 |= 32;
                    strM = str;
                    iK = i;
                    break;
                case 6:
                    str2 = strM;
                    iK2 = aVarB.k(eVar, 6);
                    i3 |= 64;
                    strM = str2;
                    break;
                case 7:
                    str = strM;
                    i = iK;
                    str4 = (String) aVarB.A(eVar, 7, o1.a, str4);
                    i3 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    strM = str;
                    iK = i;
                    break;
                case 8:
                    str2 = strM;
                    strM3 = aVarB.m(eVar, 8);
                    i3 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    strM = str2;
                    break;
                case 9:
                    str = strM;
                    i = iK;
                    num2 = (Integer) aVarB.A(eVar, 9, j0.a, num2);
                    i3 |= 512;
                    strM = str;
                    iK = i;
                    break;
                case 10:
                    str = strM;
                    i = iK;
                    num = (Integer) aVarB.A(eVar, 10, j0.a, num);
                    i3 |= UserVerificationMethods.USER_VERIFY_ALL;
                    strM = str;
                    iK = i;
                    break;
                case 11:
                    str2 = strM;
                    zX2 = aVarB.x(eVar, 11);
                    i3 |= APSEvent.EXCEPTION_LOG_SIZE;
                    strM = str2;
                    break;
                case 12:
                    str2 = strM;
                    zX3 = aVarB.x(eVar, 12);
                    i3 |= 4096;
                    strM = str2;
                    break;
                case 13:
                    str = strM;
                    i = iK;
                    list = (List) aVarB.A(eVar, 13, (kotlinx.serialization.b) hVarArr[13].getValue(), list);
                    i3 |= 8192;
                    strM = str;
                    iK = i;
                    break;
                case 14:
                    str2 = strM;
                    strM4 = aVarB.m(eVar, 14);
                    i3 |= 16384;
                    strM = str2;
                    break;
                case 15:
                    str = strM;
                    i = iK;
                    str3 = (String) aVarB.A(eVar, 15, o1.a, str3);
                    i2 = 32768;
                    i3 |= i2;
                    strM = str;
                    iK = i;
                    break;
                case 16:
                    str = strM;
                    i = iK;
                    num3 = (Integer) aVarB.A(eVar, 16, j0.a, num3);
                    i2 = 65536;
                    i3 |= i2;
                    strM = str;
                    iK = i;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new f(i3, strM, iK, strM2, list2, zX, str5, iK2, str4, strM3, num2, num, zX2, zX3, list, strM4, str3, num3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = f.r;
        bVarB.B(eVar, 0, fVar.a);
        bVarB.w(1, fVar.b, eVar);
        bVarB.B(eVar, 2, fVar.c);
        bVarB.k(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), fVar.d);
        bVarB.z(eVar, 4, fVar.e);
        o1 o1Var = o1.a;
        bVarB.k(eVar, 5, o1Var, fVar.f);
        bVarB.w(6, fVar.g, eVar);
        bVarB.k(eVar, 7, o1Var, fVar.h);
        bVarB.B(eVar, 8, fVar.i);
        j0 j0Var = j0.a;
        bVarB.k(eVar, 9, j0Var, fVar.j);
        bVarB.k(eVar, 10, j0Var, fVar.k);
        bVarB.z(eVar, 11, fVar.l);
        bVarB.z(eVar, 12, fVar.m);
        bVarB.k(eVar, 13, (kotlinx.serialization.b) hVarArr[13].getValue(), fVar.n);
        bVarB.B(eVar, 14, fVar.o);
        bVarB.k(eVar, 15, o1Var, fVar.p);
        bVarB.k(eVar, 16, j0Var, fVar.q);
        bVarB.c(eVar);
    }
}
