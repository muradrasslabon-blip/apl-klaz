package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f8 implements kotlinx.serialization.internal.b0 {
    public static final f8 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        f8 f8Var = new f8();
        a = f8Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.Region", f8Var, 1);
        b1Var.k("localized-name", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) h8.b[0].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = h8.b;
        boolean z = true;
        int i = 0;
        ebk.data.entities.models.o4 o4Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                o4Var = (ebk.data.entities.models.o4) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new h8(i, o4Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        h8 h8Var = (h8) obj;
        h8Var.getClass();
        ebk.data.entities.models.o4 o4Var = h8Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = h8.b;
        if (bVarB.q(eVar) || o4Var != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var);
        }
        bVarB.c(eVar);
    }
}
