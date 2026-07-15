package de.kleinanzeigen.liberty.platinum.model;

import androidx.transition.l0;
import com.zeotap.collect.consent.Consent;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a0 implements kotlinx.serialization.internal.b0 {
    public static final a0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a0 a0Var = new a0();
        a = a0Var;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.platinum.model.UserInfo", a0Var, 7);
        b1Var.k("clientId", false);
        b1Var.k("installationId", false);
        b1Var.k("libertyGroup", false);
        b1Var.k("appVersion", true);
        b1Var.k("consentGdpr", true);
        b1Var.k("consentPersonalizationAllowed", true);
        b1Var.k(Consent.CONSENT_STRING, true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), kotlinx.serialization.internal.g.a, io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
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
                    str = (String) aVarB.A(eVar, 3, o1.a, str);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) aVarB.A(eVar, 4, o1.a, str2);
                    i |= 16;
                    break;
                case 5:
                    zX = aVarB.x(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    str3 = (String) aVarB.A(eVar, 6, o1.a, str3);
                    i |= 64;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new c0(i, strM, strM2, strM3, str, str2, str3, zX);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c0 c0Var = (c0) obj;
        c0Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = c0Var.a;
        String str2 = c0Var.g;
        boolean z = c0Var.f;
        String str3 = c0Var.e;
        String str4 = c0Var.d;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, c0Var.b);
        bVarB.B(eVar, 2, c0Var.c);
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 3, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 4, o1.a, str3);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 5, z);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 6, o1.a, str2);
        }
        bVarB.c(eVar);
    }
}
