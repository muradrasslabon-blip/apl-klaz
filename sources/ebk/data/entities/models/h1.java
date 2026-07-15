package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h1 implements kotlinx.serialization.internal.b0 {
    public static final h1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h1 h1Var = new h1();
        a = h1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.FollowingUsersTotal", h1Var, 1);
        b1Var.k("total", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.j0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                iK = aVarB.k(eVar, 0);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new j1(i, iK);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        j1 j1Var = (j1) obj;
        j1Var.getClass();
        int i = j1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(0, i, eVar);
        }
        bVarB.c(eVar);
    }
}
