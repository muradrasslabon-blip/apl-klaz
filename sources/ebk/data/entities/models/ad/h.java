package ebk.data.entities.models.ad;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements kotlinx.serialization.internal.b0 {
    public static final h a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h hVar = new h();
        a = hVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.AdAddress", hVar, 8);
        b1Var.k("street", true);
        b1Var.k("state", true);
        b1Var.l(new g(0, new String[]{"city"}));
        b1Var.k("zip-code", true);
        b1Var.k("latitude", true);
        b1Var.k("longitude", true);
        b1Var.k("radius", true);
        b1Var.k("availability-radius-in-km", true);
        b1Var.k("show-full-address", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = j.i;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[0].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[2].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[3].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[4].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[5].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[6].getValue()), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.g.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = j.i;
        Object obj = null;
        boolean z = true;
        Boolean bool = null;
        ebk.data.entities.models.o4 o4Var = null;
        ebk.data.entities.models.o4 o4Var2 = null;
        ebk.data.entities.models.o4 o4Var3 = null;
        ebk.data.entities.models.o4 o4Var4 = null;
        ebk.data.entities.models.o4 o4Var5 = null;
        ebk.data.entities.models.o4 o4Var6 = null;
        ebk.data.entities.models.o4 o4Var7 = null;
        int i = 0;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    o4Var = (ebk.data.entities.models.o4) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var);
                    i |= 1;
                    break;
                case 1:
                    o4Var2 = (ebk.data.entities.models.o4) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var2);
                    i |= 2;
                    break;
                case 2:
                    o4Var3 = (ebk.data.entities.models.o4) aVarB.A(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), o4Var3);
                    i |= 4;
                    break;
                case 3:
                    o4Var4 = (ebk.data.entities.models.o4) aVarB.A(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), o4Var4);
                    i |= 8;
                    break;
                case 4:
                    o4Var5 = (ebk.data.entities.models.o4) aVarB.A(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), o4Var5);
                    i |= 16;
                    break;
                case 5:
                    o4Var6 = (ebk.data.entities.models.o4) aVarB.A(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), o4Var6);
                    i |= 32;
                    break;
                case 6:
                    o4Var7 = (ebk.data.entities.models.o4) aVarB.A(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), o4Var7);
                    i |= 64;
                    break;
                case 7:
                    bool = (Boolean) aVarB.A(eVar, 7, kotlinx.serialization.internal.g.a, bool);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new j(i, o4Var, o4Var2, o4Var3, o4Var4, o4Var5, o4Var6, o4Var7, bool);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        j jVar = (j) obj;
        jVar.getClass();
        Boolean bool = jVar.h;
        ebk.data.entities.models.o4 o4Var = jVar.g;
        ebk.data.entities.models.o4 o4Var2 = jVar.f;
        ebk.data.entities.models.o4 o4Var3 = jVar.e;
        ebk.data.entities.models.o4 o4Var4 = jVar.d;
        ebk.data.entities.models.o4 o4Var5 = jVar.c;
        ebk.data.entities.models.o4 o4Var6 = jVar.b;
        ebk.data.entities.models.o4 o4Var7 = jVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = j.i;
        if (bVarB.q(eVar) || o4Var7 != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var7);
        }
        if (bVarB.q(eVar) || o4Var6 != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var6);
        }
        if (bVarB.q(eVar) || o4Var5 != null) {
            bVarB.k(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), o4Var5);
        }
        if (bVarB.q(eVar) || o4Var4 != null) {
            bVarB.k(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), o4Var4);
        }
        if (bVarB.q(eVar) || o4Var3 != null) {
            bVarB.k(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), o4Var3);
        }
        if (bVarB.q(eVar) || o4Var2 != null) {
            bVarB.k(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), o4Var2);
        }
        if (bVarB.q(eVar) || o4Var != null) {
            bVarB.k(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), o4Var);
        }
        if (bVarB.q(eVar) || bool != null) {
            bVarB.k(eVar, 7, kotlinx.serialization.internal.g.a, bool);
        }
        bVarB.c(eVar);
    }
}
