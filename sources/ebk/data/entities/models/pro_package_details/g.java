package ebk.data.entities.models.pro_package_details;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.data.entities.models.pro_package_details.ProductOverview", gVar, 9);
        b1Var.k("title", true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("iconUrl", true);
        b1Var.k("groupingKey", true);
        b1Var.k("claims", true);
        b1Var.k("hints", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, true);
        b1Var.k("upgradeable", true);
        b1Var.k("image", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = ProductOverview.j;
        o1 o1Var = o1.a;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), hVarArr[4].getValue(), hVarArr[5].getValue(), gVar, gVar, io.ktor.utils.io.charsets.b.d(i.c)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = ProductOverview.j;
        Object obj = null;
        boolean z = true;
        byte[] bArr = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        List list = null;
        List list2 = null;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.A(eVar, 0, o1.a, str);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.A(eVar, 1, o1.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) aVarB.A(eVar, 2, o1.a, str3);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) aVarB.A(eVar, 3, o1.a, str4);
                    i |= 8;
                    break;
                case 4:
                    list = (List) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list);
                    i |= 16;
                    break;
                case 5:
                    list2 = (List) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list2);
                    i |= 32;
                    break;
                case 6:
                    zX = aVarB.x(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    zX2 = aVarB.x(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    bArr = (byte[]) aVarB.A(eVar, 8, i.c, bArr);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new ProductOverview(i, str, str2, str3, str4, list, list2, zX, zX2, bArr);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        ProductOverview productOverview = (ProductOverview) obj;
        productOverview.getClass();
        byte[] bArr = productOverview.i;
        boolean z = productOverview.h;
        boolean z2 = productOverview.g;
        List list = productOverview.f;
        List list2 = productOverview.e;
        String str = productOverview.d;
        String str2 = productOverview.c;
        String str3 = productOverview.b;
        String str4 = productOverview.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = ProductOverview.j;
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 0, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 1, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 2, o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 3, o1.a, str);
        }
        boolean zQ = bVarB.q(eVar);
        g0 g0Var = g0.a;
        if (zQ || !n.d(list2, g0Var)) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list2);
        }
        if (bVarB.q(eVar) || !n.d(list, g0Var)) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list);
        }
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 6, z2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 7, z);
        }
        if (bVarB.q(eVar) || bArr != null) {
            bVarB.k(eVar, 8, i.c, bArr);
        }
        bVarB.c(eVar);
    }
}
