package ebk.data.entities.models.user_profile;

import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements kotlinx.serialization.internal.b0 {
    public static final n a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        n nVar = new n();
        a = nVar;
        b1 b1Var = new b1("ebk.data.entities.models.user_profile.BizStatus", nVar, 7);
        b1Var.k("bizAccountId", true);
        b1Var.k("adQuotaProductName", true);
        b1Var.k("bizAccountType", true);
        b1Var.k("capabilities", true);
        b1Var.k("bizUserType", true);
        b1Var.k("isProBizUserType", true);
        b1Var.k("isRetiBizUserType", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = BizStatus.h;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1.a), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[2].getValue()), l.a, hVarArr[4].getValue(), gVar, gVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = BizStatus.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        String str = null;
        i iVar = null;
        GaUserAccountType gaUserAccountType = null;
        BizCapabilities bizCapabilities = null;
        p pVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str = (String) aVarB.A(eVar, 0, o1.a, str);
                    i |= 1;
                    break;
                case 1:
                    iVar = (i) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), iVar);
                    i |= 2;
                    break;
                case 2:
                    gaUserAccountType = (GaUserAccountType) aVarB.A(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), gaUserAccountType);
                    i |= 4;
                    break;
                case 3:
                    bizCapabilities = (BizCapabilities) aVarB.D(eVar, 3, l.a, bizCapabilities);
                    i |= 8;
                    break;
                case 4:
                    pVar = (p) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), pVar);
                    i |= 16;
                    break;
                case 5:
                    zX = aVarB.x(eVar, 5);
                    i |= 32;
                    continue;
                case 6:
                    zX2 = aVarB.x(eVar, 6);
                    i |= 64;
                    continue;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new BizStatus(i, str, iVar, gaUserAccountType, bizCapabilities, pVar, zX, zX2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r10, java.lang.Object r11) {
        /*
            r9 = this;
            ebk.data.entities.models.user_profile.BizStatus r11 = (ebk.data.entities.models.user_profile.BizStatus) r11
            r11.getClass()
            boolean r9 = r11.g
            boolean r0 = r11.f
            ebk.data.entities.models.user_profile.BizCapabilities r1 = r11.d
            ebk.data.entities.models.user_profile.GaUserAccountType r2 = r11.c
            ebk.data.entities.models.user_profile.i r3 = r11.b
            java.lang.String r4 = r11.a
            ebk.data.entities.models.user_profile.p r11 = r11.e
            kotlinx.serialization.descriptors.e r5 = ebk.data.entities.models.user_profile.n.descriptor
            kotlinx.serialization.encoding.b r10 = r10.b(r5)
            kotlin.h[] r6 = ebk.data.entities.models.user_profile.BizStatus.h
            boolean r7 = r10.q(r5)
            r8 = 0
            if (r7 == 0) goto L23
            goto L25
        L23:
            if (r4 == 0) goto L2a
        L25:
            kotlinx.serialization.internal.o1 r7 = kotlinx.serialization.internal.o1.a
            r10.k(r5, r8, r7, r4)
        L2a:
            boolean r4 = r10.q(r5)
            r7 = 1
            if (r4 == 0) goto L32
            goto L34
        L32:
            if (r3 == 0) goto L3f
        L34:
            r4 = r6[r7]
            java.lang.Object r4 = r4.getValue()
            kotlinx.serialization.b r4 = (kotlinx.serialization.b) r4
            r10.k(r5, r7, r4, r3)
        L3f:
            boolean r3 = r10.q(r5)
            if (r3 == 0) goto L46
            goto L48
        L46:
            if (r2 == 0) goto L54
        L48:
            r3 = 2
            r4 = r6[r3]
            java.lang.Object r4 = r4.getValue()
            kotlinx.serialization.b r4 = (kotlinx.serialization.b) r4
            r10.k(r5, r3, r4, r2)
        L54:
            boolean r2 = r10.q(r5)
            if (r2 == 0) goto L5b
            goto L66
        L5b:
            ebk.data.entities.models.user_profile.BizCapabilities r2 = new ebk.data.entities.models.user_profile.BizCapabilities
            r2.<init>()
            boolean r2 = kotlin.jvm.internal.n.d(r1, r2)
            if (r2 != 0) goto L6c
        L66:
            ebk.data.entities.models.user_profile.l r2 = ebk.data.entities.models.user_profile.l.a
            r3 = 3
            r10.g(r5, r3, r2, r1)
        L6c:
            boolean r1 = r10.q(r5)
            if (r1 == 0) goto L73
            goto L77
        L73:
            ebk.data.entities.models.user_profile.p r1 = ebk.data.entities.models.user_profile.p.UNKNOWN
            if (r11 == r1) goto L83
        L77:
            r1 = 4
            r2 = r6[r1]
            java.lang.Object r2 = r2.getValue()
            kotlinx.serialization.b r2 = (kotlinx.serialization.b) r2
            r10.g(r5, r1, r2, r11)
        L83:
            boolean r1 = r10.q(r5)
            if (r1 == 0) goto L8a
            goto L93
        L8a:
            ebk.data.entities.models.user_profile.p r1 = ebk.data.entities.models.user_profile.p.PRO
            if (r11 != r1) goto L90
            r1 = r7
            goto L91
        L90:
            r1 = r8
        L91:
            if (r0 == r1) goto L97
        L93:
            r1 = 5
            r10.z(r5, r1, r0)
        L97:
            boolean r0 = r10.q(r5)
            if (r0 == 0) goto L9e
            goto La5
        L9e:
            ebk.data.entities.models.user_profile.p r0 = ebk.data.entities.models.user_profile.p.RETI
            if (r11 != r0) goto La3
            r8 = r7
        La3:
            if (r9 == r8) goto La9
        La5:
            r11 = 6
            r10.z(r5, r11, r9)
        La9:
            r10.c(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.user_profile.n.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
