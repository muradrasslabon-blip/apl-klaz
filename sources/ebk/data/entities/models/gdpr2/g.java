package ebk.data.entities.models.gdpr2;

import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements kotlinx.serialization.internal.b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.data.entities.models.gdpr2.Gdpr2ConsentEncoded", gVar, 6);
        b1Var.k("encodedConsentString", true);
        b1Var.k("encodedGoogleConsentString", true);
        b1Var.k("vendorListVersion", true);
        b1Var.k("customVersion", true);
        b1Var.k("consentDecoded", true);
        b1Var.k("consentInterpretation", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, j0Var, j0Var, d.a, l.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        String strM = null;
        String strM2 = null;
        f fVar = null;
        k kVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iK = aVarB.k(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    iK2 = aVarB.k(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    fVar = (f) aVarB.D(eVar, 4, d.a, fVar);
                    i |= 16;
                    break;
                case 5:
                    kVar = (k) aVarB.D(eVar, 5, l.a, kVar);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new i(i, strM, strM2, iK, iK2, fVar, kVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r19, java.lang.Object r20) {
        /*
            r18 = this;
            r0 = r20
            ebk.data.entities.models.gdpr2.i r0 = (ebk.data.entities.models.gdpr2.i) r0
            r0.getClass()
            ebk.data.entities.models.gdpr2.k r1 = r0.f
            ebk.data.entities.models.gdpr2.f r2 = r0.e
            int r3 = r0.d
            int r4 = r0.c
            java.lang.String r5 = r0.b
            java.lang.String r0 = r0.a
            kotlinx.serialization.descriptors.e r6 = ebk.data.entities.models.gdpr2.g.descriptor
            r7 = r19
            kotlinx.serialization.encoding.b r7 = r7.b(r6)
            boolean r8 = r7.q(r6)
            java.lang.String r9 = ""
            if (r8 == 0) goto L24
            goto L2a
        L24:
            boolean r8 = kotlin.jvm.internal.n.d(r0, r9)
            if (r8 != 0) goto L2e
        L2a:
            r8 = 0
            r7.B(r6, r8, r0)
        L2e:
            boolean r0 = r7.q(r6)
            if (r0 == 0) goto L35
            goto L3b
        L35:
            boolean r0 = kotlin.jvm.internal.n.d(r5, r9)
            if (r0 != 0) goto L3f
        L3b:
            r0 = 1
            r7.B(r6, r0, r5)
        L3f:
            boolean r0 = r7.q(r6)
            if (r0 == 0) goto L46
            goto L48
        L46:
            if (r4 == 0) goto L4c
        L48:
            r0 = 2
            r7.w(r0, r4, r6)
        L4c:
            boolean r0 = r7.q(r6)
            if (r0 == 0) goto L53
            goto L55
        L53:
            if (r3 == 0) goto L59
        L55:
            r0 = 3
            r7.w(r0, r3, r6)
        L59:
            boolean r0 = r7.q(r6)
            if (r0 == 0) goto L60
            goto L76
        L60:
            ebk.data.entities.models.gdpr2.f r8 = new ebk.data.entities.models.gdpr2.f
            r16 = 0
            r17 = 2047(0x7ff, float:2.868E-42)
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            boolean r0 = kotlin.jvm.internal.n.d(r2, r8)
            if (r0 != 0) goto L7c
        L76:
            ebk.data.entities.models.gdpr2.d r0 = ebk.data.entities.models.gdpr2.d.a
            r3 = 4
            r7.g(r6, r3, r0, r2)
        L7c:
            boolean r0 = r7.q(r6)
            if (r0 == 0) goto L83
            goto L8e
        L83:
            ebk.data.entities.models.gdpr2.k r0 = new ebk.data.entities.models.gdpr2.k
            r0.<init>()
            boolean r0 = kotlin.jvm.internal.n.d(r1, r0)
            if (r0 != 0) goto L94
        L8e:
            ebk.data.entities.models.gdpr2.l r0 = ebk.data.entities.models.gdpr2.l.a
            r2 = 5
            r7.g(r6, r2, r0, r1)
        L94:
            r7.c(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.gdpr2.g.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
