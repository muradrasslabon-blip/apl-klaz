package ebk.data.entities.models.ad.shipping;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.jvm.internal.n;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.g;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.ad.shipping.ShippingOption", aVar, 10);
        b1Var.k("id", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("carrierId", true);
        b1Var.k("carrierName", true);
        b1Var.k("packageSize", true);
        b1Var.k("priceInEuroCent", true);
        b1Var.k("oldPriceInEuroCent", true);
        b1Var.k("liabilityLimitInEuroCent", true);
        b1Var.k("tracking", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        j0 j0Var = j0.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(j0Var);
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, j0Var, bVarD, j0Var, g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        Integer num = null;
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
                    strM5 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM6 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    iK = aVarB.k(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    num = (Integer) aVarB.A(eVar, 7, j0.a, num);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    iK2 = aVarB.k(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    continue;
                case 9:
                    zX = aVarB.x(eVar, 9);
                    i |= 512;
                    continue;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new ShippingOption(i, strM, strM2, strM3, strM4, strM5, strM6, iK, num, iK2, zX);
    }

    @Override // kotlinx.serialization.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        ShippingOption shippingOption = (ShippingOption) obj;
        shippingOption.getClass();
        boolean z = shippingOption.j;
        int i = shippingOption.i;
        Integer num = shippingOption.h;
        int i2 = shippingOption.g;
        String str = shippingOption.f;
        String str2 = shippingOption.e;
        String str3 = shippingOption.d;
        String str4 = shippingOption.c;
        String str5 = shippingOption.b;
        String str6 = shippingOption.a;
        e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !n.d(str6, "")) {
            bVarB.B(eVar, 0, str6);
        }
        if (bVarB.q(eVar) || !n.d(str5, "")) {
            bVarB.B(eVar, 1, str5);
        }
        if (bVarB.q(eVar) || !n.d(str4, "")) {
            bVarB.B(eVar, 2, str4);
        }
        if (bVarB.q(eVar) || !n.d(str3, "")) {
            bVarB.B(eVar, 3, str3);
        }
        if (bVarB.q(eVar) || !n.d(str2, "")) {
            bVarB.B(eVar, 4, str2);
        }
        if (bVarB.q(eVar) || !n.d(str, "")) {
            bVarB.B(eVar, 5, str);
        }
        if (bVarB.q(eVar) || i2 != 0) {
            bVarB.w(6, i2, eVar);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 7, j0.a, num);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(8, i, eVar);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 9, z);
        }
        bVarB.c(eVar);
    }
}
