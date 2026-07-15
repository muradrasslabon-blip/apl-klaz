package de.kleinanzeigen.liberty.pro_seller_rendering.model;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import java.util.Map;
import kotlin.h;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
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
        b1 b1Var = new b1("de.kleinanzeigen.liberty.pro_seller_rendering.model.ProSellerAd", aVar, 10);
        b1Var.k("adId", false);
        b1Var.k("priceAmount", false);
        b1Var.k("priceType", false);
        b1Var.k("title", false);
        b1Var.k(AdjustSociomantic.SCMDescription, false);
        b1Var.k("imageMap", false);
        b1Var.k("attributeList", false);
        b1Var.k("cityName", false);
        b1Var.k("postCode", false);
        b1Var.k("adUrl", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        h[] hVarArr = c.k;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, u.a, o1Var, o1Var, o1Var, hVarArr[5].getValue(), hVarArr[6].getValue(), o1Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        h[] hVarArr = c.k;
        Object obj = null;
        List list = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        double dC = 0.0d;
        int i = 0;
        boolean z = true;
        Map map = null;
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
                    dC = aVarB.C(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM3 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM4 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    map = (Map) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), map);
                    i |= 32;
                    break;
                case 6:
                    list = (List) aVarB.D(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list);
                    i |= 64;
                    break;
                case 7:
                    strM5 = aVarB.m(eVar, 7);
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
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new c(i, strM, dC, strM2, strM3, strM4, map, list, strM5, strM6, strM7);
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
        h[] hVarArr = c.k;
        bVarB.B(eVar, 0, cVar.a);
        bVarB.D(eVar, 1, cVar.b);
        bVarB.B(eVar, 2, cVar.c);
        bVarB.B(eVar, 3, cVar.d);
        bVarB.B(eVar, 4, cVar.e);
        bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), cVar.f);
        bVarB.g(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), cVar.g);
        bVarB.B(eVar, 7, cVar.h);
        bVarB.B(eVar, 8, cVar.i);
        bVarB.B(eVar, 9, cVar.j);
        bVarB.c(eVar);
    }
}
