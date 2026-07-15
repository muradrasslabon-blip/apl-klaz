package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f5 implements kotlinx.serialization.internal.b0 {
    public static final f5 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        f5 f5Var = new f5();
        a = f5Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.Media", f5Var, 2);
        b1Var.k("media-link", true);
        b1Var.k("title", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(i5.a), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) h5.c[1].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = h5.c;
        boolean z = true;
        int i = 0;
        k5 k5Var = null;
        ebk.data.entities.models.o4 o4Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                k5Var = (k5) aVarB.A(eVar, 0, i5.a, k5Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                o4Var = (ebk.data.entities.models.o4) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new h5(i, k5Var, o4Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        h5 h5Var = (h5) obj;
        h5Var.getClass();
        ebk.data.entities.models.o4 o4Var = h5Var.b;
        k5 k5Var = h5Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = h5.c;
        if (bVarB.q(eVar) || k5Var != null) {
            bVarB.k(eVar, 0, i5.a, k5Var);
        }
        if (bVarB.q(eVar) || o4Var != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var);
        }
        bVarB.c(eVar);
    }
}
