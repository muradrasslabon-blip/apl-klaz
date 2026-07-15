package ebk.data.entities.models.ces;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.amazon.device.ads.DtbConstants;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.ces.CESComment", aVar, 7);
        b1Var.k("touchpoint", false);
        b1Var.k("platform", true);
        b1Var.k("categoryId", false);
        b1Var.k(AdjustSociomantic.SCMScore, false);
        b1Var.k("text", true);
        b1Var.k("userType", true);
        b1Var.k("userDetails", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{c.h[0].getValue(), o1Var, j0Var, j0Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = c.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        h hVar = null;
        String strM = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    hVar = (h) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), hVar);
                    i |= 1;
                    break;
                case 1:
                    strM = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iK = aVarB.k(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    iK2 = aVarB.k(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    str = (String) aVarB.A(eVar, 4, o1.a, str);
                    i |= 16;
                    break;
                case 5:
                    str2 = (String) aVarB.A(eVar, 5, o1.a, str2);
                    i |= 32;
                    break;
                case 6:
                    str3 = (String) aVarB.A(eVar, 6, o1.a, str3);
                    i |= 64;
                    break;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new c(i, hVar, strM, iK, iK2, str, str2, str3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlinx.serialization.b bVar = (kotlinx.serialization.b) c.h[0].getValue();
        h hVar = cVar.a;
        String str = cVar.g;
        String str2 = cVar.f;
        String str3 = cVar.e;
        String str4 = cVar.b;
        bVarB.g(eVar, 0, bVar, hVar);
        if (bVarB.q(eVar) || !n.d(str4, DtbConstants.NATIVE_OS_NAME)) {
            bVarB.B(eVar, 1, str4);
        }
        bVarB.w(2, cVar.c, eVar);
        bVarB.w(3, cVar.d, eVar);
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 4, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 5, o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 6, o1.a, str);
        }
        bVarB.c(eVar);
    }
}
