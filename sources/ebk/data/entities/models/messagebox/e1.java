package ebk.data.entities.models.messagebox;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e1 implements kotlinx.serialization.internal.b0 {
    public static final e1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e1 e1Var = new e1();
        a = e1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.messagebox.SendChatboxAISuggestedMessageFeedbackRequest", e1Var, 2);
        b1Var.k("action", false);
        b1Var.k("message", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{g1.c[0].getValue(), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.o1.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = g1.c;
        boolean z = true;
        int i = 0;
        m mVar = null;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                mVar = (m) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), mVar);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                str = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new g1(i, mVar, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        g1 g1Var = (g1) obj;
        g1Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlinx.serialization.b bVar = (kotlinx.serialization.b) g1.c[0].getValue();
        m mVar = g1Var.a;
        String str = g1Var.b;
        bVarB.g(eVar, 0, bVar, mVar);
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 1, kotlinx.serialization.internal.o1.a, str);
        }
        bVarB.c(eVar);
    }
}
