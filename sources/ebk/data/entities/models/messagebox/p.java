package ebk.data.entities.models.messagebox;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements kotlinx.serialization.internal.b0 {
    public static final p a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        p pVar = new p();
        a = pVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.messagebox.ConversationList", pVar, 2);
        b1Var.k("conversations", true);
        b1Var.k("_links", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{r.c[0].getValue(), d0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = r.c;
        boolean z = true;
        int i = 0;
        List list = null;
        f0 f0Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                f0Var = (f0) aVarB.D(eVar, 1, d0.a, f0Var);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new r(i, list, f0Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        r rVar = (r) obj;
        rVar.getClass();
        f0 f0Var = rVar.b;
        List list = rVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = r.c;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(f0Var, new f0())) {
            bVarB.g(eVar, 1, d0.a, f0Var);
        }
        bVarB.c(eVar);
    }
}
