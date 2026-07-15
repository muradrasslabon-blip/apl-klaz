package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements kotlinx.serialization.internal.b0 {
    public static final x a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        x xVar = new x();
        a = xVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.Dac7StatusResponse", xVar, 3);
        b1Var.k("status", true);
        b1Var.k("dataFormLink", true);
        b1Var.k("bannerMessage", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{z.d[0].getValue(), kotlinx.serialization.internal.o1.a, t.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = z.d;
        boolean z = true;
        int i = 0;
        w wVar = null;
        String strM = null;
        v vVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                wVar = (w) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), wVar);
                i |= 1;
            } else if (iN == 1) {
                strM = aVarB.m(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                vVar = (v) aVarB.D(eVar, 2, t.a, vVar);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new z(i, wVar, strM, vVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        z zVar = (z) obj;
        zVar.getClass();
        v vVar = zVar.c;
        String str = zVar.b;
        w wVar = zVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = z.d;
        if (bVarB.q(eVar) || wVar != w.NOT_AFFECTED) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), wVar);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(vVar, new v())) {
            bVarB.g(eVar, 2, t.a, vVar);
        }
        bVarB.c(eVar);
    }
}
