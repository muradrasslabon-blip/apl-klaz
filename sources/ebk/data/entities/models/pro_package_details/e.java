package ebk.data.entities.models.pro_package_details;

import androidx.transition.l0;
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
public final /* synthetic */ class e implements b0 {
    public static final e a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e eVar = new e();
        a = eVar;
        b1 b1Var = new b1("ebk.data.entities.models.pro_package_details.ProPackageDetails", eVar, 8);
        b1Var.k("packageName", true);
        b1Var.k("packageQuota", true);
        b1Var.k("packageQuotaUsed", true);
        b1Var.k("featurePackageType", true);
        b1Var.k("featureUsageList", true);
        b1Var.k("additionalPrices", true);
        b1Var.k("productType", true);
        b1Var.k("productName", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = ProPackageDetails.i;
        o1 o1Var = o1.a;
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{o1Var, j0Var, j0Var, o1Var, hVarArr[4].getValue(), io.ktor.utils.io.charsets.b.d(c.a), o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = ProPackageDetails.i;
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        String strM = null;
        String strM2 = null;
        List list = null;
        ProPackageAdditionalPrices proPackageAdditionalPrices = null;
        String strM3 = null;
        String strM4 = null;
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
                    iK = aVarB.k(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iK2 = aVarB.k(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM2 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    list = (List) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list);
                    i |= 16;
                    break;
                case 5:
                    proPackageAdditionalPrices = (ProPackageAdditionalPrices) aVarB.A(eVar, 5, c.a, proPackageAdditionalPrices);
                    i |= 32;
                    break;
                case 6:
                    strM3 = aVarB.m(eVar, 6);
                    i |= 64;
                    continue;
                case 7:
                    strM4 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    continue;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new ProPackageDetails(i, strM, iK, iK2, strM2, list, proPackageAdditionalPrices, strM3, strM4);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        ProPackageDetails proPackageDetails = (ProPackageDetails) obj;
        proPackageDetails.getClass();
        String str = proPackageDetails.h;
        String str2 = proPackageDetails.g;
        ProPackageAdditionalPrices proPackageAdditionalPrices = proPackageDetails.f;
        List list = proPackageDetails.e;
        String str3 = proPackageDetails.d;
        int i = proPackageDetails.c;
        int i2 = proPackageDetails.b;
        String str4 = proPackageDetails.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = ProPackageDetails.i;
        if (bVarB.q(eVar) || !n.d(str4, "")) {
            bVarB.B(eVar, 0, str4);
        }
        if (bVarB.q(eVar) || i2 != 0) {
            bVarB.w(1, i2, eVar);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(2, i, eVar);
        }
        if (bVarB.q(eVar) || !n.d(str3, "")) {
            bVarB.B(eVar, 3, str3);
        }
        if (bVarB.q(eVar) || !n.d(list, g0.a)) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list);
        }
        if (bVarB.q(eVar) || proPackageAdditionalPrices != null) {
            bVarB.k(eVar, 5, c.a, proPackageAdditionalPrices);
        }
        if (bVarB.q(eVar) || !n.d(str2, "")) {
            bVarB.B(eVar, 6, str2);
        }
        if (bVarB.q(eVar) || !n.d(str, "")) {
            bVarB.B(eVar, 7, str);
        }
        bVarB.c(eVar);
    }
}
