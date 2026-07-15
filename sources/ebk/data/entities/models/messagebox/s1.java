package ebk.data.entities.models.messagebox;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s1 implements kotlinx.serialization.internal.b0 {
    public static final s1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        s1 s1Var = new s1();
        a = s1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.messagebox.UserReputation", s1Var, 4);
        b1Var.k("interactionWasRated", true);
        b1Var.k("conversationId", false);
        b1Var.k("feedbackTriggerType", true);
        b1Var.k("ratingPossible", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(gVar);
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{bVarD, o1Var, io.ktor.utils.io.charsets.b.d(o1Var), gVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        Boolean bool = null;
        String strM = null;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                bool = (Boolean) aVarB.A(eVar, 0, kotlinx.serialization.internal.g.a, bool);
                i |= 1;
            } else if (iN == 1) {
                strM = aVarB.m(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                str = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                zX = aVarB.x(eVar, 3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new u1(i, bool, strM, str, zX);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        u1 u1Var = (u1) obj;
        u1Var.getClass();
        Boolean bool = u1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || bool != null) {
            bVarB.k(eVar, 0, kotlinx.serialization.internal.g.a, bool);
        }
        String str = u1Var.b;
        String str2 = u1Var.c;
        bVarB.B(eVar, 1, str);
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 2, kotlinx.serialization.internal.o1.a, str2);
        }
        bVarB.z(eVar, 3, u1Var.d);
        bVarB.c(eVar);
    }
}
