package ebk.data.entities.models.messagebox;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v1 implements kotlinx.serialization.internal.b0 {
    public static final v1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        v1 v1Var = new v1();
        a = v1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.messagebox.Warning", v1Var, 3);
        b1Var.k("message", true);
        b1Var.k("key", true);
        b1Var.k("links", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = x1.d;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, hVarArr[2].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = x1.d;
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        HashMap map = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM2 = aVarB.m(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                map = (HashMap) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), map);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new x1(i, strM, strM2, map);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        x1 x1Var = (x1) obj;
        x1Var.getClass();
        HashMap map = x1Var.c;
        String str = x1Var.b;
        String str2 = x1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = x1.d;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 0, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(map, new HashMap())) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), map);
        }
        bVarB.c(eVar);
    }
}
