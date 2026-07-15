package ebk.data.entities.models.product_safety;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements b0 {
    public static final q a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        q qVar = new q();
        a = qVar;
        b1 b1Var = new b1("ebk.data.entities.models.product_safety.SafetyWarning", qVar, 3);
        b1Var.k("id", true);
        b1Var.k("text", true);
        b1Var.k("isChecked", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, kotlinx.serialization.internal.g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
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
                    l0.e(iN);
                    return null;
                }
                zX = aVarB.x(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new SafetyWarning(strM, i, strM2, zX);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r4, java.lang.Object r5) {
        /*
            r3 = this;
            ebk.data.entities.models.product_safety.SafetyWarning r5 = (ebk.data.entities.models.product_safety.SafetyWarning) r5
            r5.getClass()
            boolean r3 = r5.c
            java.lang.String r0 = r5.b
            java.lang.String r5 = r5.a
            kotlinx.serialization.descriptors.e r1 = ebk.data.entities.models.product_safety.q.descriptor
            kotlinx.serialization.encoding.b r4 = r4.b(r1)
            boolean r2 = r4.q(r1)
            if (r2 == 0) goto L18
            goto L29
        L18:
            java.util.UUID r2 = java.util.UUID.randomUUID()
            java.lang.String r2 = r2.toString()
            r2.getClass()
            boolean r2 = kotlin.jvm.internal.n.d(r5, r2)
            if (r2 != 0) goto L2d
        L29:
            r2 = 0
            r4.B(r1, r2, r5)
        L2d:
            boolean r5 = r4.q(r1)
            if (r5 == 0) goto L34
            goto L3c
        L34:
            java.lang.String r5 = ""
            boolean r5 = kotlin.jvm.internal.n.d(r0, r5)
            if (r5 != 0) goto L40
        L3c:
            r5 = 1
            r4.B(r1, r5, r0)
        L40:
            boolean r5 = r4.q(r1)
            if (r5 == 0) goto L47
            goto L49
        L47:
            if (r3 == 0) goto L4d
        L49:
            r5 = 2
            r4.z(r1, r5, r3)
        L4d:
            r4.c(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.product_safety.q.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
