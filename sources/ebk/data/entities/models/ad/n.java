package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements kotlinx.serialization.internal.b0 {
    public static final n a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        n nVar = new n();
        a = nVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.AdDisplayOptionAction", nVar, 2);
        b1Var.k("type", false);
        b1Var.k("data", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{AdDisplayOptionAction.c[0].getValue(), kotlinx.serialization.internal.o1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = AdDisplayOptionAction.c;
        boolean z = true;
        int i = 0;
        p pVar = null;
        String strM = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                pVar = (p) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), pVar);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM = aVarB.m(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new AdDisplayOptionAction(i, pVar, strM);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        AdDisplayOptionAction adDisplayOptionAction = (AdDisplayOptionAction) obj;
        adDisplayOptionAction.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlinx.serialization.b bVar = (kotlinx.serialization.b) AdDisplayOptionAction.c[0].getValue();
        p pVar = adDisplayOptionAction.a;
        String str = adDisplayOptionAction.b;
        bVarB.g(eVar, 0, bVar, pVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        bVarB.c(eVar);
    }
}
