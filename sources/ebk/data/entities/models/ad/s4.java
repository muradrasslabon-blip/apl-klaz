package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s4 implements kotlinx.serialization.internal.b0 {
    public static final s4 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        s4 s4Var = new s4();
        a = s4Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.LastElementCta", s4Var, 3);
        b1Var.k("show-type", true);
        b1Var.k("number", true);
        b1Var.k("text", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) LastElementCta.d[0].getValue()), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.j0.a), kotlinx.serialization.internal.o1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = LastElementCta.d;
        boolean z = true;
        int i = 0;
        v4 v4Var = null;
        Integer num = null;
        String strM = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                v4Var = (v4) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), v4Var);
                i |= 1;
            } else if (iN == 1) {
                num = (Integer) aVarB.A(eVar, 1, kotlinx.serialization.internal.j0.a, num);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM = aVarB.m(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new LastElementCta(i, v4Var, num, strM);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        LastElementCta lastElementCta = (LastElementCta) obj;
        lastElementCta.getClass();
        String str = lastElementCta.c;
        Integer num = lastElementCta.b;
        v4 v4Var = lastElementCta.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = LastElementCta.d;
        if (bVarB.q(eVar) || v4Var != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), v4Var);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 1, kotlinx.serialization.internal.j0.a, num);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 2, str);
        }
        bVarB.c(eVar);
    }
}
