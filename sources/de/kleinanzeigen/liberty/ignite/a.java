package de.kleinanzeigen.liberty.ignite;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Map;
import kotlin.collections.h0;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.u;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ignite", aVar, 31);
        b1Var.k("configurationId", true);
        b1Var.k("settings", true);
        b1Var.k("adNetworkType", true);
        b1Var.k("positionCode", true);
        b1Var.k("placeholderResource", true);
        b1Var.k("hasBackfill", true);
        b1Var.k("pageType", true);
        b1Var.k("slotRefreshCount", true);
        b1Var.k("isOverlayEnabled", true);
        b1Var.k("itemResourcesMap", true);
        b1Var.k("categoryId", true);
        b1Var.k("installationId", true);
        b1Var.k("icasClientExperimentTags", true);
        b1Var.k(SearchIntents.EXTRA_QUERY, true);
        b1Var.k("libertyGroup", true);
        b1Var.k("attributionCode", true);
        b1Var.k("radius", true);
        b1Var.k("latitude", true);
        b1Var.k("longitude", true);
        b1Var.k("sessionId", true);
        b1Var.k("browserAgent", true);
        b1Var.k("clientId", true);
        b1Var.k("priceMin", true);
        b1Var.k("priceMax", true);
        b1Var.k("lastSearchedKeywords", true);
        b1Var.k("lastSearchedCategories", true);
        b1Var.k("userId", true);
        b1Var.k("categoryPaths", true);
        b1Var.k("consentGdpr", true);
        b1Var.k("attributes", true);
        b1Var.k("positionForBackFill", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = c.F;
        o1 o1Var = o1.a;
        j0 j0Var = j0.a;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        u uVar = u.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), i.a, hVarArr[2].getValue(), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j0Var), gVar, io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[6].getValue()), io.ktor.utils.io.charsets.b.d(j0Var), gVar, hVarArr[9].getValue(), o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(uVar), io.ktor.utils.io.charsets.b.d(uVar), o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, hVarArr[29].getValue(), io.ktor.utils.io.charsets.b.d(j0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        Double d;
        Double d2;
        String str;
        String str2;
        k kVar;
        int i;
        int i2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = c.F;
        Double d3 = null;
        Double d4 = null;
        Integer num = null;
        Map map = null;
        Map map2 = null;
        Integer num2 = null;
        int i3 = 0;
        String str3 = null;
        k kVar2 = null;
        de.kleinanzeigen.liberty.plugin.base.b bVar = null;
        String str4 = null;
        Integer num3 = null;
        Integer num4 = null;
        de.kleinanzeigen.liberty.ads_configuration.c cVar2 = null;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        boolean z = true;
        boolean zX2 = false;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        String strM10 = null;
        String strM11 = null;
        String strM12 = null;
        String strM13 = null;
        String strM14 = null;
        String strM15 = null;
        String strM16 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    d = d3;
                    d2 = d4;
                    z = false;
                    d3 = d;
                    d4 = d2;
                    break;
                case 0:
                    d = d3;
                    d2 = d4;
                    str3 = (String) aVarB.A(eVar, 0, o1.a, str3);
                    i3 |= 1;
                    d3 = d;
                    d4 = d2;
                    break;
                case 1:
                    str = str3;
                    kVar2 = (k) aVarB.D(eVar, 1, i.a, kVar2);
                    i3 |= 2;
                    d3 = d3;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 2:
                    str2 = str3;
                    kVar = kVar2;
                    bVar = (de.kleinanzeigen.liberty.plugin.base.b) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), bVar);
                    i3 |= 4;
                    str3 = str2;
                    kVar2 = kVar;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 3:
                    str2 = str3;
                    kVar = kVar2;
                    str4 = (String) aVarB.A(eVar, 3, o1.a, str4);
                    i3 |= 8;
                    str3 = str2;
                    kVar2 = kVar;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 4:
                    str2 = str3;
                    kVar = kVar2;
                    num3 = (Integer) aVarB.A(eVar, 4, j0.a, num3);
                    i3 |= 16;
                    str3 = str2;
                    kVar2 = kVar;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 5:
                    str = str3;
                    i3 |= 32;
                    zX2 = aVarB.x(eVar, 5);
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 6:
                    str2 = str3;
                    kVar = kVar2;
                    cVar2 = (de.kleinanzeigen.liberty.ads_configuration.c) aVarB.A(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), cVar2);
                    i3 |= 64;
                    str3 = str2;
                    kVar2 = kVar;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 7:
                    str2 = str3;
                    kVar = kVar2;
                    num2 = (Integer) aVarB.A(eVar, 7, j0.a, num2);
                    i3 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    str3 = str2;
                    kVar2 = kVar;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 8:
                    str = str3;
                    zX = aVarB.x(eVar, 8);
                    i3 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 9:
                    str2 = str3;
                    kVar = kVar2;
                    map = (Map) aVarB.D(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), map);
                    i3 |= 512;
                    str3 = str2;
                    kVar2 = kVar;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 10:
                    str = str3;
                    strM = aVarB.m(eVar, 10);
                    i3 |= UserVerificationMethods.USER_VERIFY_ALL;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 11:
                    str = str3;
                    strM2 = aVarB.m(eVar, 11);
                    i3 |= APSEvent.EXCEPTION_LOG_SIZE;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 12:
                    str = str3;
                    strM3 = aVarB.m(eVar, 12);
                    i3 |= 4096;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 13:
                    str = str3;
                    strM4 = aVarB.m(eVar, 13);
                    i3 |= 8192;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 14:
                    str = str3;
                    strM5 = aVarB.m(eVar, 14);
                    i3 |= 16384;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 15:
                    str = str3;
                    strM6 = aVarB.m(eVar, 15);
                    i = 32768;
                    i3 |= i;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 16:
                    str2 = str3;
                    kVar = kVar2;
                    num = (Integer) aVarB.A(eVar, 16, j0.a, num);
                    i2 = 65536;
                    i3 |= i2;
                    str3 = str2;
                    kVar2 = kVar;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 17:
                    str2 = str3;
                    kVar = kVar2;
                    d4 = (Double) aVarB.A(eVar, 17, u.a, d4);
                    i2 = 131072;
                    i3 |= i2;
                    str3 = str2;
                    kVar2 = kVar;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 18:
                    str2 = str3;
                    kVar = kVar2;
                    d3 = (Double) aVarB.A(eVar, 18, u.a, d3);
                    i2 = 262144;
                    i3 |= i2;
                    str3 = str2;
                    kVar2 = kVar;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 19:
                    str = str3;
                    strM7 = aVarB.m(eVar, 19);
                    i = 524288;
                    i3 |= i;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 20:
                    str = str3;
                    strM8 = aVarB.m(eVar, 20);
                    i = 1048576;
                    i3 |= i;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 21:
                    str = str3;
                    strM9 = aVarB.m(eVar, 21);
                    i = 2097152;
                    i3 |= i;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 22:
                    str = str3;
                    strM10 = aVarB.m(eVar, 22);
                    i = 4194304;
                    i3 |= i;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 23:
                    str = str3;
                    strM11 = aVarB.m(eVar, 23);
                    i = 8388608;
                    i3 |= i;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 24:
                    str = str3;
                    strM12 = aVarB.m(eVar, 24);
                    i = 16777216;
                    i3 |= i;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 25:
                    str = str3;
                    strM13 = aVarB.m(eVar, 25);
                    i = 33554432;
                    i3 |= i;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 26:
                    str = str3;
                    strM14 = aVarB.m(eVar, 26);
                    i = 67108864;
                    i3 |= i;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 27:
                    str = str3;
                    strM15 = aVarB.m(eVar, 27);
                    i = 134217728;
                    i3 |= i;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 28:
                    str = str3;
                    strM16 = aVarB.m(eVar, 28);
                    i = 268435456;
                    i3 |= i;
                    str3 = str;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 29:
                    str2 = str3;
                    kVar = kVar2;
                    map2 = (Map) aVarB.D(eVar, 29, (kotlinx.serialization.b) hVarArr[29].getValue(), map2);
                    i2 = 536870912;
                    i3 |= i2;
                    str3 = str2;
                    kVar2 = kVar;
                    d2 = d4;
                    d4 = d2;
                    break;
                case 30:
                    str2 = str3;
                    kVar = kVar2;
                    num4 = (Integer) aVarB.A(eVar, 30, j0.a, num4);
                    i2 = 1073741824;
                    i3 |= i2;
                    str3 = str2;
                    kVar2 = kVar;
                    d2 = d4;
                    d4 = d2;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        Double d5 = d4;
        aVarB.c(eVar);
        return new c(i3, str3, kVar2, bVar, str4, num3, zX2, cVar2, num2, zX, map, strM, strM2, strM3, strM4, strM5, strM6, num, d5, d3, strM7, strM8, strM9, strM10, strM11, strM12, strM13, strM14, strM15, strM16, map2, num4);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        String str = cVar.k;
        boolean z = cVar.i;
        String str2 = cVar.d;
        de.kleinanzeigen.liberty.plugin.base.b bVar = cVar.c;
        k kVar = cVar.b;
        String str3 = cVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = c.F;
        if (bVarB.q(eVar) || !n.d(str3, "")) {
            bVarB.k(eVar, 0, o1.a, str3);
        }
        if (bVarB.q(eVar) || !n.d(kVar, new k())) {
            bVarB.g(eVar, 1, i.a, kVar);
        }
        if (bVarB.q(eVar) || bVar != de.kleinanzeigen.liberty.plugin.base.b.ECG_NATIVE) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), bVar);
        }
        if (bVarB.q(eVar) || !n.d(str2, "")) {
            bVarB.k(eVar, 3, o1.a, str2);
        }
        if (bVarB.q(eVar) || cVar.e != null) {
            bVarB.k(eVar, 4, j0.a, cVar.e);
        }
        if (bVarB.q(eVar) || cVar.f) {
            bVarB.z(eVar, 5, cVar.f);
        }
        if (bVarB.q(eVar) || cVar.g != null) {
            bVarB.k(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), cVar.g);
        }
        if (bVarB.q(eVar) || cVar.h != null) {
            bVarB.k(eVar, 7, j0.a, cVar.h);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 8, z);
        }
        boolean zQ = bVarB.q(eVar);
        h0 h0Var = h0.a;
        if (zQ || !n.d(cVar.j, h0Var)) {
            bVarB.g(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), cVar.j);
        }
        if (bVarB.q(eVar) || !n.d(str, "")) {
            bVarB.B(eVar, 10, str);
        }
        if (bVarB.q(eVar) || !n.d(cVar.l, "")) {
            bVarB.B(eVar, 11, cVar.l);
        }
        if (bVarB.q(eVar) || !n.d(cVar.m, "")) {
            bVarB.B(eVar, 12, cVar.m);
        }
        if (bVarB.q(eVar) || !n.d(cVar.n, "")) {
            bVarB.B(eVar, 13, cVar.n);
        }
        if (bVarB.q(eVar) || !n.d(cVar.o, "")) {
            bVarB.B(eVar, 14, cVar.o);
        }
        if (bVarB.q(eVar) || !n.d(cVar.p, "")) {
            bVarB.B(eVar, 15, cVar.p);
        }
        if (bVarB.q(eVar) || cVar.q != null) {
            bVarB.k(eVar, 16, j0.a, cVar.q);
        }
        if (bVarB.q(eVar) || cVar.r != null) {
            bVarB.k(eVar, 17, u.a, cVar.r);
        }
        if (bVarB.q(eVar) || cVar.s != null) {
            bVarB.k(eVar, 18, u.a, cVar.s);
        }
        if (bVarB.q(eVar) || !n.d(cVar.t, "")) {
            bVarB.B(eVar, 19, cVar.t);
        }
        if (bVarB.q(eVar) || !n.d(cVar.u, "")) {
            bVarB.B(eVar, 20, cVar.u);
        }
        if (bVarB.q(eVar) || !n.d(cVar.v, "")) {
            bVarB.B(eVar, 21, cVar.v);
        }
        if (bVarB.q(eVar) || !n.d(cVar.w, "")) {
            bVarB.B(eVar, 22, cVar.w);
        }
        if (bVarB.q(eVar) || !n.d(cVar.x, "")) {
            bVarB.B(eVar, 23, cVar.x);
        }
        if (bVarB.q(eVar) || !n.d(cVar.y, "")) {
            bVarB.B(eVar, 24, cVar.y);
        }
        if (bVarB.q(eVar) || !n.d(cVar.z, "")) {
            bVarB.B(eVar, 25, cVar.z);
        }
        if (bVarB.q(eVar) || !n.d(cVar.A, "")) {
            bVarB.B(eVar, 26, cVar.A);
        }
        if (bVarB.q(eVar) || !n.d(cVar.B, "")) {
            bVarB.B(eVar, 27, cVar.B);
        }
        if (bVarB.q(eVar) || !n.d(cVar.C, "")) {
            bVarB.B(eVar, 28, cVar.C);
        }
        if (bVarB.q(eVar) || !n.d(cVar.D, h0Var)) {
            bVarB.g(eVar, 29, (kotlinx.serialization.b) hVarArr[29].getValue(), cVar.D);
        }
        if (bVarB.q(eVar) || cVar.E != null) {
            bVarB.k(eVar, 30, j0.a, cVar.E);
        }
        bVarB.c(eVar);
    }
}
