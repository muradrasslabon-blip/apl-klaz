package ebk.data.entities.models.tab_content;

import com.adjust.sdk.plugin.AdjustSociomantic;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements kotlinx.serialization.internal.b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.data.entities.models.tab_content.ContentBlockItem", gVar, 13);
        b1Var.k("adId", true);
        b1Var.k("title", true);
        b1Var.k("categoryId", true);
        b1Var.k("image", true);
        b1Var.k("locationName", true);
        b1Var.k(AdjustSociomantic.SCMSalePrice, true);
        b1Var.k("originalPrice", true);
        b1Var.k("priceType", true);
        b1Var.k("follows", true);
        b1Var.k("attributes", true);
        b1Var.k("seller", true);
        b1Var.k("badges", true);
        b1Var.k("source", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = i.n;
        o1 o1Var = o1.a;
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, kotlinx.serialization.internal.p0.a, o1Var, o1Var, j0Var, j0Var, o1Var, j0Var, hVarArr[9].getValue(), s0.a, hVarArr[11].getValue(), hVarArr[12].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlin.h[] hVarArr;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr2 = i.n;
        long jG = 0;
        List list = null;
        List list2 = null;
        boolean z = true;
        List list3 = null;
        u0 u0Var = null;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        int iK = 0;
        int iK2 = 0;
        String strM5 = null;
        int iK3 = 0;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    hVarArr = hVarArr2;
                    z = false;
                    break;
                case 0:
                    hVarArr = hVarArr2;
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    hVarArr = hVarArr2;
                    strM2 = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    hVarArr = hVarArr2;
                    jG = aVarB.g(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    hVarArr = hVarArr2;
                    strM3 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    hVarArr = hVarArr2;
                    strM4 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    hVarArr = hVarArr2;
                    iK = aVarB.k(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    hVarArr = hVarArr2;
                    iK2 = aVarB.k(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    hVarArr = hVarArr2;
                    strM5 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    hVarArr = hVarArr2;
                    iK3 = aVarB.k(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    hVarArr = hVarArr2;
                    list3 = (List) aVarB.D(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), list3);
                    i |= 512;
                    break;
                case 10:
                    hVarArr = hVarArr2;
                    u0Var = (u0) aVarB.D(eVar, 10, s0.a, u0Var);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                case 11:
                    hVarArr = hVarArr2;
                    list2 = (List) aVarB.D(eVar, 11, (kotlinx.serialization.b) hVarArr[11].getValue(), list2);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    break;
                case 12:
                    hVarArr = hVarArr2;
                    list = (List) aVarB.D(eVar, 12, (kotlinx.serialization.b) hVarArr2[12].getValue(), list);
                    i |= 4096;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
            hVarArr2 = hVarArr;
        }
        aVarB.c(eVar);
        return new i(i, strM, strM2, jG, strM3, strM4, iK, iK2, strM5, iK3, list3, u0Var, list2, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011f  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r21, java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.tab_content.g.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
