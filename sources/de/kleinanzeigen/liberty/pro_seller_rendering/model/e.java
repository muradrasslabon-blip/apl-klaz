package de.kleinanzeigen.liberty.pro_seller_rendering.model;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlin.h;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements b0 {
    public static final e a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e eVar = new e();
        a = eVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.pro_seller_rendering.model.ProSellerResponse", eVar, 8);
        b1Var.k("brandingId", false);
        b1Var.k("userId", false);
        b1Var.k("brandingTitle", false);
        b1Var.k("brandingLogoUrl", false);
        b1Var.k("totalNumberOfAds", false);
        b1Var.k("brandingUrl", false);
        b1Var.k("brandingLocation", false);
        b1Var.k("ads", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        h[] hVarArr = g.i;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, j0.a, o1Var, o1Var, hVarArr[7].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        h[] hVarArr = g.i;
        Object obj = null;
        boolean z = true;
        List list = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        int i = 0;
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
                    strM4 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    iK = aVarB.k(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM5 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    strM6 = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    list = (List) aVarB.D(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), list);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new g(i, strM, strM2, strM3, strM4, iK, strM5, strM6, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        g gVar = (g) obj;
        gVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        h[] hVarArr = g.i;
        bVarB.B(eVar, 0, gVar.a);
        bVarB.B(eVar, 1, gVar.b);
        bVarB.B(eVar, 2, gVar.c);
        bVarB.B(eVar, 3, gVar.d);
        bVarB.w(4, gVar.e, eVar);
        bVarB.B(eVar, 5, gVar.f);
        bVarB.B(eVar, 6, gVar.g);
        bVarB.g(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), gVar.h);
        bVarB.c(eVar);
    }
}
