package de.kleinanzeigen.liberty.dfp;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlin.collections.g0;
import kotlin.collections.v;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements b0 {
    public static final j a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j jVar = new j();
        a = jVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.dfp.DfpSettings", jVar, 14);
        b1Var.k("usePrefetching", true);
        b1Var.k("isFullWidth", true);
        b1Var.k("isHideOnFailedLoad", true);
        b1Var.k("refreshOnImages", true);
        b1Var.k("loadBefore", true);
        b1Var.k("layoutName", true);
        b1Var.k("adUnitIdAndroid", true);
        b1Var.k("tabletSize", true);
        b1Var.k("size", true);
        b1Var.k("placeholderSize", true);
        b1Var.k("collapsible", true);
        b1Var.k("subtype", true);
        b1Var.k("page", true);
        b1Var.k("prefetchPriority", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = l.o;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        j0 j0Var = j0.a;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{gVar, gVar, gVar, io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(de.kleinanzeigen.liberty.utils.serializers.b.a), o1Var, hVarArr[7].getValue(), hVarArr[8].getValue(), o1Var, gVar, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(j0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        Integer num;
        kotlin.h[] hVarArr;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr2 = l.o;
        Integer num2 = null;
        List list = null;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        boolean zX3 = false;
        Integer num3 = null;
        Integer num4 = null;
        de.kleinanzeigen.liberty.model.f fVar = null;
        String strM = null;
        List list2 = null;
        String strM2 = null;
        boolean zX4 = false;
        String strM3 = null;
        String strM4 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    hVarArr = hVarArr2;
                    z = false;
                    break;
                case 0:
                    hVarArr = hVarArr2;
                    zX = aVarB.x(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    hVarArr = hVarArr2;
                    zX2 = aVarB.x(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    hVarArr = hVarArr2;
                    zX3 = aVarB.x(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    hVarArr = hVarArr2;
                    num3 = (Integer) aVarB.A(eVar, 3, j0.a, num3);
                    i |= 8;
                    break;
                case 4:
                    hVarArr = hVarArr2;
                    num4 = (Integer) aVarB.A(eVar, 4, j0.a, num4);
                    i |= 16;
                    break;
                case 5:
                    hVarArr = hVarArr2;
                    fVar = (de.kleinanzeigen.liberty.model.f) aVarB.A(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar);
                    i |= 32;
                    break;
                case 6:
                    hVarArr = hVarArr2;
                    strM = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    hVarArr = hVarArr2;
                    list2 = (List) aVarB.D(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), list2);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    hVarArr = hVarArr2;
                    list = (List) aVarB.D(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    hVarArr = hVarArr2;
                    strM2 = aVarB.m(eVar, 9);
                    i |= 512;
                    break;
                case 10:
                    hVarArr = hVarArr2;
                    zX4 = aVarB.x(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                case 11:
                    hVarArr = hVarArr2;
                    strM3 = aVarB.m(eVar, 11);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    break;
                case 12:
                    hVarArr = hVarArr2;
                    strM4 = aVarB.m(eVar, 12);
                    i |= 4096;
                    break;
                case 13:
                    hVarArr = hVarArr2;
                    num2 = (Integer) aVarB.A(eVar, 13, j0.a, num2);
                    i |= 8192;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
            hVarArr2 = hVarArr;
        }
        aVarB.c(eVar);
        l lVar = new l();
        if ((i & 1) == 0) {
            lVar.a = false;
        } else {
            lVar.a = zX;
        }
        if ((i & 2) == 0) {
            lVar.b = false;
        } else {
            lVar.b = zX2;
        }
        if ((i & 4) == 0) {
            lVar.c = false;
        } else {
            lVar.c = zX3;
        }
        if ((i & 8) == 0) {
            num = null;
            lVar.d = null;
        } else {
            num = null;
            lVar.d = num3;
        }
        if ((i & 16) == 0) {
            lVar.e = num;
        } else {
            lVar.e = num4;
        }
        if ((i & 32) == 0) {
            lVar.f = de.kleinanzeigen.liberty.model.f.DEFAULT;
        } else {
            lVar.f = fVar;
        }
        if ((i & 64) == 0) {
            lVar.g = "";
        } else {
            lVar.g = strM;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            lVar.h = g0.a;
        } else {
            lVar.h = list2;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0) {
            lVar.i = v.c(AdSize.BANNER);
        } else {
            lVar.i = list;
        }
        if ((i & 512) == 0) {
            lVar.j = "";
        } else {
            lVar.j = strM2;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_ALL) == 0) {
            lVar.k = false;
        } else {
            lVar.k = zX4;
        }
        if ((i & APSEvent.EXCEPTION_LOG_SIZE) == 0) {
            lVar.l = "";
        } else {
            lVar.l = strM3;
        }
        if ((i & 4096) == 0) {
            lVar.m = "";
        } else {
            lVar.m = strM4;
        }
        if ((i & 8192) == 0) {
            lVar.n = null;
            return lVar;
        }
        lVar.n = num2;
        return lVar;
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        kotlin.h[] hVarArr;
        l lVar = (l) obj;
        lVar.getClass();
        Integer num = lVar.n;
        String str = lVar.m;
        String str2 = lVar.l;
        boolean z = lVar.k;
        String str3 = lVar.j;
        List list = lVar.h;
        de.kleinanzeigen.liberty.model.f fVar = lVar.f;
        Integer num2 = lVar.e;
        Integer num3 = lVar.d;
        boolean z2 = lVar.c;
        boolean z3 = lVar.b;
        boolean z4 = lVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr2 = l.o;
        if (bVarB.q(eVar) || z4) {
            hVarArr = hVarArr2;
            bVarB.z(eVar, 0, z4);
        } else {
            hVarArr = hVarArr2;
        }
        if (bVarB.q(eVar) || z3) {
            bVarB.z(eVar, 1, z3);
        }
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 2, z2);
        }
        if (bVarB.q(eVar) || num3 != null) {
            bVarB.k(eVar, 3, j0.a, num3);
        }
        if (bVarB.q(eVar) || num2 != null) {
            bVarB.k(eVar, 4, j0.a, num2);
        }
        if (bVarB.q(eVar) || fVar != de.kleinanzeigen.liberty.model.f.DEFAULT) {
            bVarB.k(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar);
        }
        if (bVarB.q(eVar) || !n.d(lVar.g, "")) {
            bVarB.B(eVar, 6, lVar.g);
        }
        if (bVarB.q(eVar) || !n.d(list, g0.a)) {
            bVarB.g(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), list);
        }
        if (bVarB.q(eVar) || !n.d(lVar.i, v.c(AdSize.BANNER))) {
            bVarB.g(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), lVar.i);
        }
        if (bVarB.q(eVar) || !n.d(str3, "")) {
            bVarB.B(eVar, 9, str3);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 10, z);
        }
        if (bVarB.q(eVar) || !n.d(str2, "")) {
            bVarB.B(eVar, 11, str2);
        }
        if (bVarB.q(eVar) || !n.d(str, "")) {
            bVarB.B(eVar, 12, str);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 13, j0.a, num);
        }
        bVarB.c(eVar);
    }
}
