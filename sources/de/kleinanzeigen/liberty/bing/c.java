package de.kleinanzeigen.liberty.bing;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Map;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements b0 {
    public static final c a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        c cVar = new c();
        a = cVar;
        b1 b1Var = new b1("bing", cVar, 23);
        b1Var.k("configurationId", true);
        b1Var.k("settings", true);
        b1Var.k("adNetworkType", true);
        b1Var.k("positionCode", true);
        b1Var.k("placeholderResource", true);
        b1Var.k("hasBackfill", true);
        b1Var.k("pageType", true);
        b1Var.k("slotRefreshCount", true);
        b1Var.k("isOverlayEnabled", true);
        b1Var.k("isBingEnabled", true);
        b1Var.k(SearchIntents.EXTRA_QUERY, true);
        b1Var.k("isDarkMode", true);
        b1Var.k("libertyGroup", true);
        b1Var.k("categoryL1", true);
        b1Var.k("categoryL2", true);
        b1Var.k("itemResourcesMap", true);
        b1Var.k("revenueLabsTests", true);
        b1Var.k("lsk", true);
        b1Var.k("categoryName", true);
        b1Var.k("categoryId", true);
        b1Var.k("keyword", true);
        b1Var.k("pageStyle", true);
        b1Var.k("imagePlaceholder", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = e.x;
        o1 o1Var = o1.a;
        j0 j0Var = j0.a;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), m.a, hVarArr[2].getValue(), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j0Var), gVar, io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[6].getValue()), io.ktor.utils.io.charsets.b.d(j0Var), gVar, gVar, o1Var, gVar, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[15].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[16].getValue()), io.ktor.utils.io.charsets.b.d(o1Var), o1Var, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        de.kleinanzeigen.liberty.plugin.base.b bVar;
        String str;
        int i;
        Map map;
        String str2;
        String str3;
        String str4;
        de.kleinanzeigen.liberty.plugin.base.b bVar2;
        int i2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = e.x;
        Map map2 = null;
        Integer num = null;
        Integer num2 = null;
        String str5 = null;
        Map map3 = null;
        Integer num3 = null;
        int i3 = 0;
        String str6 = null;
        Integer num4 = null;
        de.kleinanzeigen.liberty.plugin.base.b bVar3 = null;
        String str7 = null;
        Integer num5 = null;
        String str8 = null;
        de.kleinanzeigen.liberty.ads_configuration.c cVar2 = null;
        boolean zX = false;
        boolean zX2 = false;
        String strM = null;
        boolean zX3 = false;
        boolean z = true;
        boolean zX4 = false;
        String str9 = null;
        o oVar = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    map = map2;
                    str2 = str7;
                    str3 = str9;
                    z = false;
                    num = num;
                    str7 = str2;
                    str9 = str3;
                    map2 = map;
                    break;
                case 0:
                    map = map2;
                    str2 = str7;
                    str3 = (String) aVarB.A(eVar, 0, o1.a, str9);
                    i3 |= 1;
                    num = num;
                    bVar3 = bVar3;
                    str7 = str2;
                    str9 = str3;
                    map2 = map;
                    break;
                case 1:
                    map = map2;
                    str4 = str7;
                    oVar = (o) aVarB.D(eVar, 1, m.a, oVar);
                    i3 |= 2;
                    bVar3 = bVar3;
                    str7 = str4;
                    map2 = map;
                    break;
                case 2:
                    map = map2;
                    str4 = str7;
                    bVar3 = (de.kleinanzeigen.liberty.plugin.base.b) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), bVar3);
                    i3 |= 4;
                    str7 = str4;
                    map2 = map;
                    break;
                case 3:
                    map = map2;
                    str7 = (String) aVarB.A(eVar, 3, o1.a, str7);
                    i3 |= 8;
                    bVar3 = bVar3;
                    map2 = map;
                    break;
                case 4:
                    bVar = bVar3;
                    str = str7;
                    num5 = (Integer) aVarB.A(eVar, 4, j0.a, num5);
                    i3 |= 16;
                    bVar3 = bVar;
                    str7 = str;
                    break;
                case 5:
                    bVar2 = bVar3;
                    zX4 = aVarB.x(eVar, 5);
                    i3 |= 32;
                    bVar3 = bVar2;
                    break;
                case 6:
                    bVar = bVar3;
                    str = str7;
                    cVar2 = (de.kleinanzeigen.liberty.ads_configuration.c) aVarB.A(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), cVar2);
                    i3 |= 64;
                    bVar3 = bVar;
                    str7 = str;
                    break;
                case 7:
                    bVar = bVar3;
                    str = str7;
                    num3 = (Integer) aVarB.A(eVar, 7, j0.a, num3);
                    i3 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    bVar3 = bVar;
                    str7 = str;
                    break;
                case 8:
                    bVar2 = bVar3;
                    zX = aVarB.x(eVar, 8);
                    i3 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    bVar3 = bVar2;
                    break;
                case 9:
                    bVar2 = bVar3;
                    zX2 = aVarB.x(eVar, 9);
                    i3 |= 512;
                    bVar3 = bVar2;
                    break;
                case 10:
                    bVar2 = bVar3;
                    strM = aVarB.m(eVar, 10);
                    i3 |= UserVerificationMethods.USER_VERIFY_ALL;
                    bVar3 = bVar2;
                    break;
                case 11:
                    bVar2 = bVar3;
                    zX3 = aVarB.x(eVar, 11);
                    i3 |= APSEvent.EXCEPTION_LOG_SIZE;
                    bVar3 = bVar2;
                    break;
                case 12:
                    bVar = bVar3;
                    str = str7;
                    str5 = (String) aVarB.A(eVar, 12, o1.a, str5);
                    i3 |= 4096;
                    bVar3 = bVar;
                    str7 = str;
                    break;
                case 13:
                    bVar = bVar3;
                    str = str7;
                    num2 = (Integer) aVarB.A(eVar, 13, j0.a, num2);
                    i3 |= 8192;
                    bVar3 = bVar;
                    str7 = str;
                    break;
                case 14:
                    bVar = bVar3;
                    str = str7;
                    num = (Integer) aVarB.A(eVar, 14, j0.a, num);
                    i3 |= 16384;
                    bVar3 = bVar;
                    str7 = str;
                    break;
                case 15:
                    bVar = bVar3;
                    str = str7;
                    map2 = (Map) aVarB.A(eVar, 15, (kotlinx.serialization.b) hVarArr[15].getValue(), map2);
                    i = 32768;
                    i3 |= i;
                    bVar3 = bVar;
                    str7 = str;
                    break;
                case 16:
                    bVar = bVar3;
                    str = str7;
                    map3 = (Map) aVarB.A(eVar, 16, (kotlinx.serialization.b) hVarArr[16].getValue(), map3);
                    i = 65536;
                    i3 |= i;
                    bVar3 = bVar;
                    str7 = str;
                    break;
                case 17:
                    bVar = bVar3;
                    str = str7;
                    str8 = (String) aVarB.A(eVar, 17, o1.a, str8);
                    i = 131072;
                    i3 |= i;
                    bVar3 = bVar;
                    str7 = str;
                    break;
                case 18:
                    bVar2 = bVar3;
                    strM2 = aVarB.m(eVar, 18);
                    i2 = 262144;
                    i3 |= i2;
                    bVar3 = bVar2;
                    break;
                case 19:
                    bVar2 = bVar3;
                    strM3 = aVarB.m(eVar, 19);
                    i2 = 524288;
                    i3 |= i2;
                    bVar3 = bVar2;
                    break;
                case 20:
                    bVar2 = bVar3;
                    strM4 = aVarB.m(eVar, 20);
                    i2 = 1048576;
                    i3 |= i2;
                    bVar3 = bVar2;
                    break;
                case 21:
                    bVar = bVar3;
                    str = str7;
                    str6 = (String) aVarB.A(eVar, 21, o1.a, str6);
                    i = 2097152;
                    i3 |= i;
                    bVar3 = bVar;
                    str7 = str;
                    break;
                case 22:
                    bVar = bVar3;
                    str = str7;
                    num4 = (Integer) aVarB.A(eVar, 22, j0.a, num4);
                    i = 4194304;
                    i3 |= i;
                    bVar3 = bVar;
                    str7 = str;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        Map map4 = map2;
        String str10 = str7;
        aVarB.c(eVar);
        return new e(i3, str9, oVar, bVar3, str10, num5, zX4, cVar2, num3, zX, zX2, strM, zX3, str5, num2, num, map4, map3, str8, strM2, strM3, strM4, str6, num4);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        e eVar = (e) obj;
        eVar.getClass();
        boolean z = eVar.i;
        String str = eVar.d;
        de.kleinanzeigen.liberty.plugin.base.b bVar = eVar.c;
        String str2 = eVar.a;
        o oVar = eVar.b;
        kotlinx.serialization.descriptors.e eVar2 = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar2);
        kotlin.h[] hVarArr = e.x;
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.k(eVar2, 0, o1.a, str2);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(oVar, new o())) {
            bVarB.g(eVar2, 1, m.a, oVar);
        }
        if (bVarB.q(eVar2) || bVar != de.kleinanzeigen.liberty.plugin.base.b.BING) {
            bVarB.g(eVar2, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), bVar);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.k(eVar2, 3, o1.a, str);
        }
        if (bVarB.q(eVar2) || eVar.e != null) {
            bVarB.k(eVar2, 4, j0.a, eVar.e);
        }
        if (bVarB.q(eVar2) || eVar.f) {
            bVarB.z(eVar2, 5, eVar.f);
        }
        if (bVarB.q(eVar2) || eVar.g != null) {
            bVarB.k(eVar2, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), eVar.g);
        }
        if (bVarB.q(eVar2) || eVar.h != null) {
            bVarB.k(eVar2, 7, j0.a, eVar.h);
        }
        if (bVarB.q(eVar2) || z != (!oVar.m)) {
            bVarB.z(eVar2, 8, z);
        }
        if (bVarB.q(eVar2) || eVar.j) {
            bVarB.z(eVar2, 9, eVar.j);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(eVar.k, "")) {
            bVarB.B(eVar2, 10, eVar.k);
        }
        if (bVarB.q(eVar2) || eVar.l) {
            bVarB.z(eVar2, 11, eVar.l);
        }
        if (bVarB.q(eVar2) || eVar.m != null) {
            bVarB.k(eVar2, 12, o1.a, eVar.m);
        }
        if (bVarB.q(eVar2) || eVar.n != null) {
            bVarB.k(eVar2, 13, j0.a, eVar.n);
        }
        if (bVarB.q(eVar2) || eVar.o != null) {
            bVarB.k(eVar2, 14, j0.a, eVar.o);
        }
        if (bVarB.q(eVar2) || eVar.p != null) {
            bVarB.k(eVar2, 15, (kotlinx.serialization.b) hVarArr[15].getValue(), eVar.p);
        }
        if (bVarB.q(eVar2) || eVar.q != null) {
            bVarB.k(eVar2, 16, (kotlinx.serialization.b) hVarArr[16].getValue(), eVar.q);
        }
        if (bVarB.q(eVar2) || eVar.r != null) {
            bVarB.k(eVar2, 17, o1.a, eVar.r);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(eVar.s, "")) {
            bVarB.B(eVar2, 18, eVar.s);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(eVar.t, "")) {
            bVarB.B(eVar2, 19, eVar.t);
        }
        if (bVarB.q(eVar2) || !kotlin.jvm.internal.n.d(eVar.u, "")) {
            bVarB.B(eVar2, 20, eVar.u);
        }
        if (bVarB.q(eVar2) || eVar.v != null) {
            bVarB.k(eVar2, 21, o1.a, eVar.v);
        }
        if (bVarB.q(eVar2) || eVar.w != null) {
            bVarB.k(eVar2, 22, j0.a, eVar.w);
        }
        bVarB.c(eVar2);
    }
}
