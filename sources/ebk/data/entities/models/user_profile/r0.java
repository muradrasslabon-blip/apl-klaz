package ebk.data.entities.models.user_profile;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.ad.k7;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r0 implements kotlinx.serialization.internal.b0 {
    public static final r0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        r0 r0Var = new r0();
        a = r0Var;
        b1 b1Var = new b1("ebk.data.entities.models.user_profile.UserPreferences", r0Var, 8);
        b1Var.k("address", true);
        b1Var.k("contactName", true);
        b1Var.k("initials", true);
        b1Var.k("phoneNumber", true);
        b1Var.k("posterType", true);
        b1Var.k("imprint", true);
        b1Var.k("postAdConstraints", true);
        b1Var.k("invoice", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = UserPreferences.i;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(h0.a), o1Var, o1Var, o1Var, hVarArr[4].getValue(), o1Var, x.a, io.ktor.utils.io.charsets.b.d(u.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = UserPreferences.i;
        Object obj = null;
        boolean z = true;
        InvoiceAddress invoiceAddress = null;
        UserAddress userAddress = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        k7 k7Var = null;
        String strM4 = null;
        PostAdConstraints postAdConstraints = null;
        int i = 0;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    userAddress = (UserAddress) aVarB.A(eVar, 0, h0.a, userAddress);
                    i |= 1;
                    break;
                case 1:
                    strM = aVarB.m(eVar, 1);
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
                    k7Var = (k7) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), k7Var);
                    i |= 16;
                    break;
                case 5:
                    strM4 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    postAdConstraints = (PostAdConstraints) aVarB.D(eVar, 6, x.a, postAdConstraints);
                    i |= 64;
                    break;
                case 7:
                    invoiceAddress = (InvoiceAddress) aVarB.A(eVar, 7, u.a, invoiceAddress);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new UserPreferences(i, userAddress, strM, strM2, strM3, k7Var, strM4, postAdConstraints, invoiceAddress);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        UserPreferences userPreferences = (UserPreferences) obj;
        userPreferences.getClass();
        InvoiceAddress invoiceAddress = userPreferences.h;
        PostAdConstraints postAdConstraints = userPreferences.g;
        String str = userPreferences.f;
        k7 k7Var = userPreferences.e;
        String str2 = userPreferences.d;
        String str3 = userPreferences.c;
        String str4 = userPreferences.b;
        UserAddress userAddress = userPreferences.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = UserPreferences.i;
        if (bVarB.q(eVar) || userAddress != null) {
            bVarB.k(eVar, 0, h0.a, userAddress);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 1, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 2, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 3, str2);
        }
        if (bVarB.q(eVar) || k7Var != k7.PRIVATE) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), k7Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 5, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(postAdConstraints, new PostAdConstraints())) {
            bVarB.g(eVar, 6, x.a, postAdConstraints);
        }
        if (bVarB.q(eVar) || invoiceAddress != null) {
            bVarB.k(eVar, 7, u.a, invoiceAddress);
        }
        bVarB.c(eVar);
    }
}
