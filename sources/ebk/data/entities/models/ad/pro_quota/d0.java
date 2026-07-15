package ebk.data.entities.models.ad.pro_quota;

import androidx.transition.l0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0 implements kotlinx.serialization.internal.b0 {
    public static final d0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d0 d0Var = new d0();
        a = d0Var;
        b1 b1Var = new b1("ebk.data.entities.models.ad.pro_quota.UserQuotaAccount", d0Var, 5);
        b1Var.k("userId", true);
        b1Var.k("bizAccountId", true);
        b1Var.k("productType", true);
        b1Var.k("allowance", true);
        b1Var.k("usage", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(g.a), io.ktor.utils.io.charsets.b.d(j.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        i iVar = null;
        l lVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                str = (String) aVarB.A(eVar, 0, o1.a, str);
                i |= 1;
            } else if (iN == 1) {
                str2 = (String) aVarB.A(eVar, 1, o1.a, str2);
                i |= 2;
            } else if (iN == 2) {
                str3 = (String) aVarB.A(eVar, 2, o1.a, str3);
                i |= 4;
            } else if (iN == 3) {
                iVar = (i) aVarB.A(eVar, 3, g.a, iVar);
                i |= 8;
            } else {
                if (iN != 4) {
                    l0.e(iN);
                    return null;
                }
                lVar = (l) aVarB.A(eVar, 4, j.a, lVar);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new f0(i, str, str2, str3, iVar, lVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f0 f0Var = (f0) obj;
        f0Var.getClass();
        l lVar = f0Var.e;
        i iVar = f0Var.d;
        String str = f0Var.c;
        String str2 = f0Var.b;
        String str3 = f0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 0, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 1, o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 2, o1.a, str);
        }
        if (bVarB.q(eVar) || iVar != null) {
            bVarB.k(eVar, 3, g.a, iVar);
        }
        if (bVarB.q(eVar) || lVar != null) {
            bVarB.k(eVar, 4, j.a, lVar);
        }
        bVarB.c(eVar);
    }
}
