package ebk.data.entities.models.verification;

import androidx.transition.l0;
import java.util.Date;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.data.entities.models.verification.SmsVerificationPhone", gVar, 5);
        b1Var.k("countryCallingCode", true);
        b1Var.k("nationalNumber", true);
        b1Var.k("isoCountryCodeAlpha2", true);
        b1Var.k("verificationTimestamp", true);
        b1Var.k("obfuscatedInternationalPhoneNumber", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{j0.a, o1Var, o1Var, ebk.data.entities.serializers.d.a, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        Date date = null;
        String strM3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iK = aVarB.k(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM = aVarB.m(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                strM2 = aVarB.m(eVar, 2);
                i |= 4;
            } else if (iN == 3) {
                date = (Date) aVarB.D(eVar, 3, ebk.data.entities.serializers.d.a, date);
                i |= 8;
            } else {
                if (iN != 4) {
                    l0.e(iN);
                    return null;
                }
                strM3 = aVarB.m(eVar, 4);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new i(i, iK, strM, strM2, date, strM3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        String str = iVar.e;
        Date date = iVar.d;
        String str2 = iVar.c;
        String str3 = iVar.b;
        int i = iVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(0, i, eVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 1, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 2, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(date, new Date(0L))) {
            bVarB.g(eVar, 3, ebk.data.entities.serializers.d.a, date);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 4, str);
        }
        bVarB.c(eVar);
    }
}
