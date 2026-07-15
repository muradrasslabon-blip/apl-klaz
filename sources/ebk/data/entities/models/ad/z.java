package ebk.data.entities.models.ad;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z implements kotlinx.serialization.internal.b0 {
    public static final z a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        z zVar = new z();
        a = zVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.AdImage", zVar, 7);
        b1Var.k("url", false);
        b1Var.k("type", false);
        b1Var.k("virtualTourUrl", true);
        b1Var.k("videoId", true);
        b1Var.k("title", true);
        b1Var.k("viewport", true);
        b1Var.k("tags", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = AdImage.h;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), o1Var, io.ktor.utils.io.charsets.b.d(v0.a), hVarArr[6].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = AdImage.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String str = null;
        String str2 = null;
        String strM3 = null;
        AdViewport adViewport = null;
        List list = null;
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
                    str = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) aVarB.A(eVar, 3, kotlinx.serialization.internal.o1.a, str2);
                    i |= 8;
                    break;
                case 4:
                    strM3 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    adViewport = (AdViewport) aVarB.A(eVar, 5, v0.a, adViewport);
                    i |= 32;
                    break;
                case 6:
                    list = (List) aVarB.D(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list);
                    i |= 64;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new AdImage(i, strM, strM2, str, str2, strM3, adViewport, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        AdImage adImage = (AdImage) obj;
        adImage.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = AdImage.h;
        String str = adImage.a;
        List list = adImage.g;
        AdViewport adViewport = adImage.f;
        String str2 = adImage.e;
        String str3 = adImage.d;
        String str4 = adImage.c;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, adImage.b);
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 2, kotlinx.serialization.internal.o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 3, kotlinx.serialization.internal.o1.a, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 4, str2);
        }
        if (bVarB.q(eVar) || adViewport != null) {
            bVarB.k(eVar, 5, v0.a, adViewport);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
