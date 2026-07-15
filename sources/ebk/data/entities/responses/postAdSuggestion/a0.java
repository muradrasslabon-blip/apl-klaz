package ebk.data.entities.responses.postAdSuggestion;

import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a0 implements kotlinx.serialization.internal.b0 {
    public static final a0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a0 a0Var = new a0();
        a = a0Var;
        b1 b1Var = new b1("ebk.data.entities.responses.postAdSuggestion.PostAdCategorySuggestionResponseData", a0Var, 1);
        b1Var.k("categorySuggestionResponse", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(g.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        i iVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                iVar = (i) aVarB.A(eVar, 0, g.a, iVar);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new c0(i, iVar);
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
        bVarB.k(eVar, 0, g.a, c0Var.a);
        bVarB.c(eVar);
    }
}
