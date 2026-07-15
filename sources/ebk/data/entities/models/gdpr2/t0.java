package ebk.data.entities.models.gdpr2;

import java.util.Map;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t0 implements kotlinx.serialization.internal.b0 {
    public static final t0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        t0 t0Var = new t0();
        a = t0Var;
        b1 b1Var = new b1("ebk.data.entities.models.gdpr2.Gdpr2VendorListResponse", t0Var, 5);
        b1Var.k("vendorList", false);
        b1Var.k("customPurposes", true);
        b1Var.k("googleAdditionalConsent", true);
        b1Var.k("googleVendors", true);
        b1Var.k("consentDecoded", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = v0.f;
        return new kotlinx.serialization.b[]{n0.a, hVarArr[1].getValue(), hVarArr[2].getValue(), hVarArr[3].getValue(), d.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = v0.f;
        boolean z = true;
        int i = 0;
        p0 p0Var = null;
        Map map = null;
        Map map2 = null;
        Map map3 = null;
        f fVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                p0Var = (p0) aVarB.D(eVar, 0, n0.a, p0Var);
                i |= 1;
            } else if (iN == 1) {
                map = (Map) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), map);
                i |= 2;
            } else if (iN == 2) {
                map2 = (Map) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), map2);
                i |= 4;
            } else if (iN == 3) {
                map3 = (Map) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), map3);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                fVar = (f) aVarB.D(eVar, 4, d.a, fVar);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new v0(i, p0Var, map, map2, map3, fVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r18, java.lang.Object r19) {
        /*
            r17 = this;
            r0 = r19
            ebk.data.entities.models.gdpr2.v0 r0 = (ebk.data.entities.models.gdpr2.v0) r0
            r0.getClass()
            kotlinx.serialization.descriptors.e r1 = ebk.data.entities.models.gdpr2.t0.descriptor
            r2 = r18
            kotlinx.serialization.encoding.b r2 = r2.b(r1)
            kotlin.h[] r3 = ebk.data.entities.models.gdpr2.v0.f
            ebk.data.entities.models.gdpr2.n0 r4 = ebk.data.entities.models.gdpr2.n0.a
            ebk.data.entities.models.gdpr2.p0 r5 = r0.a
            ebk.data.entities.models.gdpr2.f r6 = r0.e
            java.util.Map r7 = r0.d
            java.util.Map r8 = r0.c
            java.util.Map r0 = r0.b
            r9 = 0
            r2.g(r1, r9, r4, r5)
            boolean r4 = r2.q(r1)
            kotlin.collections.h0 r5 = kotlin.collections.h0.a
            if (r4 == 0) goto L2a
            goto L30
        L2a:
            boolean r4 = kotlin.jvm.internal.n.d(r0, r5)
            if (r4 != 0) goto L3c
        L30:
            r4 = 1
            r9 = r3[r4]
            java.lang.Object r9 = r9.getValue()
            kotlinx.serialization.b r9 = (kotlinx.serialization.b) r9
            r2.g(r1, r4, r9, r0)
        L3c:
            boolean r0 = r2.q(r1)
            if (r0 == 0) goto L43
            goto L49
        L43:
            boolean r0 = kotlin.jvm.internal.n.d(r8, r5)
            if (r0 != 0) goto L55
        L49:
            r0 = 2
            r4 = r3[r0]
            java.lang.Object r4 = r4.getValue()
            kotlinx.serialization.b r4 = (kotlinx.serialization.b) r4
            r2.g(r1, r0, r4, r8)
        L55:
            boolean r0 = r2.q(r1)
            if (r0 == 0) goto L5c
            goto L62
        L5c:
            boolean r0 = kotlin.jvm.internal.n.d(r7, r5)
            if (r0 != 0) goto L6e
        L62:
            r0 = 3
            r3 = r3[r0]
            java.lang.Object r3 = r3.getValue()
            kotlinx.serialization.b r3 = (kotlinx.serialization.b) r3
            r2.g(r1, r0, r3, r7)
        L6e:
            boolean r0 = r2.q(r1)
            if (r0 == 0) goto L75
            goto L8a
        L75:
            ebk.data.entities.models.gdpr2.f r7 = new ebk.data.entities.models.gdpr2.f
            r15 = 0
            r16 = 2047(0x7ff, float:2.868E-42)
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r0 = kotlin.jvm.internal.n.d(r6, r7)
            if (r0 != 0) goto L90
        L8a:
            ebk.data.entities.models.gdpr2.d r0 = ebk.data.entities.models.gdpr2.d.a
            r3 = 4
            r2.g(r1, r3, r0, r6)
        L90:
            r2.c(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.gdpr2.t0.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
