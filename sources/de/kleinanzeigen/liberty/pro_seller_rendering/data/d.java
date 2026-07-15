package de.kleinanzeigen.liberty.pro_seller_rendering.data;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.g;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements b0 {
    public static final d a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d dVar = new d();
        a = dVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.pro_seller_rendering.data.ProSellerRenderingRemoteSettings", dVar, 8);
        b1Var.k("usePrefetching", false);
        b1Var.k("isFullWidth", false);
        b1Var.k("isHideOnFailedLoad", false);
        b1Var.k("refreshOnImages", false);
        b1Var.k("loadBefore", false);
        b1Var.k("layoutName", false);
        b1Var.k("baseURL", false);
        b1Var.k("prefetchPriority", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        g gVar = g.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(gVar);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(gVar);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(gVar);
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{bVarD, bVarD2, bVarD3, io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(de.kleinanzeigen.liberty.utils.serializers.b.a), io.ktor.utils.io.charsets.b.d(o1.a), io.ktor.utils.io.charsets.b.d(j0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Integer num = null;
        Integer num2 = null;
        de.kleinanzeigen.liberty.model.f fVar = null;
        String str = null;
        Integer num3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    bool = (Boolean) aVarB.A(eVar, 0, g.a, bool);
                    i |= 1;
                    break;
                case 1:
                    bool2 = (Boolean) aVarB.A(eVar, 1, g.a, bool2);
                    i |= 2;
                    break;
                case 2:
                    bool3 = (Boolean) aVarB.A(eVar, 2, g.a, bool3);
                    i |= 4;
                    break;
                case 3:
                    num = (Integer) aVarB.A(eVar, 3, j0.a, num);
                    i |= 8;
                    break;
                case 4:
                    num2 = (Integer) aVarB.A(eVar, 4, j0.a, num2);
                    i |= 16;
                    break;
                case 5:
                    fVar = (de.kleinanzeigen.liberty.model.f) aVarB.A(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar);
                    i |= 32;
                    break;
                case 6:
                    str = (String) aVarB.A(eVar, 6, o1.a, str);
                    i |= 64;
                    break;
                case 7:
                    num3 = (Integer) aVarB.A(eVar, 7, j0.a, num3);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new f(i, bool, bool2, bool3, num, num2, fVar, str, num3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        g gVar = g.a;
        bVarB.k(eVar, 0, gVar, fVar.a);
        bVarB.k(eVar, 1, gVar, fVar.b);
        bVarB.k(eVar, 2, gVar, fVar.c);
        j0 j0Var = j0.a;
        bVarB.k(eVar, 3, j0Var, fVar.d);
        bVarB.k(eVar, 4, j0Var, fVar.e);
        bVarB.k(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar.f);
        bVarB.k(eVar, 6, o1.a, fVar.g);
        bVarB.k(eVar, 7, j0Var, fVar.h);
        bVarB.c(eVar);
    }
}
