package ebk.data.entities.models.ad;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l3 implements kotlinx.serialization.internal.b0 {
    public static final l3 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l3 l3Var = new l3();
        a = l3Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.ExtendAdStatus", l3Var, 7);
        b1Var.k("adId", true);
        b1Var.k("extendAdStatus", true);
        b1Var.k("eligibleToExtend", true);
        b1Var.k("extensionPrice", true);
        b1Var.k("articlePriceId", true);
        b1Var.k("adEndDate", true);
        b1Var.k("adExtendedEndDate", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = ExtendAdStatus.i;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        ebk.data.entities.serializers.d dVar = ebk.data.entities.serializers.d.a;
        return new kotlinx.serialization.b[]{o1Var, hVarArr[1].getValue(), io.ktor.utils.io.charsets.b.d(dVar), o1Var, kotlinx.serialization.internal.p0.a, io.ktor.utils.io.charsets.b.d(dVar), io.ktor.utils.io.charsets.b.d(dVar)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = ExtendAdStatus.i;
        Object obj = null;
        Date date = null;
        String strM = null;
        n3 n3Var = null;
        Date date2 = null;
        String strM2 = null;
        long jG = 0;
        int i = 0;
        boolean z = true;
        Date date3 = null;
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
                    n3Var = (n3) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), n3Var);
                    i |= 2;
                    break;
                case 2:
                    date2 = (Date) aVarB.A(eVar, 2, ebk.data.entities.serializers.d.a, date2);
                    i |= 4;
                    break;
                case 3:
                    strM2 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    jG = aVarB.g(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    date3 = (Date) aVarB.A(eVar, 5, ebk.data.entities.serializers.d.a, date3);
                    i |= 32;
                    break;
                case 6:
                    date = (Date) aVarB.A(eVar, 6, ebk.data.entities.serializers.d.a, date);
                    i |= 64;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new ExtendAdStatus(i, strM, n3Var, date2, strM2, jG, date3, date);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        ExtendAdStatus extendAdStatus = (ExtendAdStatus) obj;
        extendAdStatus.getClass();
        Date date = extendAdStatus.g;
        Date date2 = extendAdStatus.f;
        long j = extendAdStatus.e;
        String str = extendAdStatus.d;
        Date date3 = extendAdStatus.c;
        n3 n3Var = extendAdStatus.b;
        String str2 = extendAdStatus.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = ExtendAdStatus.i;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 0, str2);
        }
        if (bVarB.q(eVar) || n3Var != n3.CANNOT_BE_EXTENDED) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), n3Var);
        }
        if (bVarB.q(eVar) || date3 != null) {
            bVarB.k(eVar, 2, ebk.data.entities.serializers.d.a, date3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 3, str);
        }
        if (bVarB.q(eVar) || j != 0) {
            bVarB.E(eVar, 4, j);
        }
        if (bVarB.q(eVar) || date2 != null) {
            bVarB.k(eVar, 5, ebk.data.entities.serializers.d.a, date2);
        }
        if (bVarB.q(eVar) || date != null) {
            bVarB.k(eVar, 6, ebk.data.entities.serializers.d.a, date);
        }
        bVarB.c(eVar);
    }
}
