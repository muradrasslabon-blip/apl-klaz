package ebk.data.entities.models.search;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import ebk.data.entities.models.Category;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.p0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements b0 {
    public static final p a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        p pVar = new p();
        a = pVar;
        b1 b1Var = new b1("ebk.data.entities.models.search.SearchSuggestion", pVar, 4);
        b1Var.k("searchTerm", false);
        b1Var.k(AdjustSociomantic.SCMCategory, true);
        b1Var.k("termSearchTimestamp", true);
        b1Var.k("isManual", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{o1.a, ebk.data.entities.serializers.c.a, p0.a, kotlinx.serialization.internal.g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        boolean zX = false;
        String strM = null;
        Category category = null;
        long jG = 0;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                category = (Category) aVarB.D(eVar, 1, ebk.data.entities.serializers.c.a, category);
                i |= 2;
            } else if (iN == 2) {
                jG = aVarB.g(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                zX = aVarB.x(eVar, 3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new r(i, strM, category, jG, zX);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r5, java.lang.Object r6) {
        /*
            r4 = this;
            ebk.data.entities.models.search.r r6 = (ebk.data.entities.models.search.r) r6
            r6.getClass()
            kotlinx.serialization.descriptors.e r4 = ebk.data.entities.models.search.p.descriptor
            kotlinx.serialization.encoding.b r5 = r5.b(r4)
            r0 = 0
            java.lang.String r1 = r6.a
            r5.B(r4, r0, r1)
            boolean r0 = r5.q(r4)
            if (r0 == 0) goto L18
            goto L2e
        L18:
            ebk.data.entities.models.Category r0 = r6.b
            ebk.util.a r1 = ebk.util.a.c
            if (r1 == 0) goto L23
            ebk.data.entities.models.Category r1 = r1.a()
            goto L24
        L23:
            r1 = 0
        L24:
            ebk.data.entities.models.Category r1 = com.google.android.exoplayer2.drm.j.L(r1)
            boolean r0 = kotlin.jvm.internal.n.d(r0, r1)
            if (r0 != 0) goto L36
        L2e:
            ebk.data.entities.serializers.c r0 = ebk.data.entities.serializers.c.a
            ebk.data.entities.models.Category r1 = r6.b
            r2 = 1
            r5.g(r4, r2, r0, r1)
        L36:
            boolean r0 = r5.q(r4)
            if (r0 == 0) goto L3d
            goto L47
        L3d:
            long r0 = r6.c
            long r2 = java.lang.System.currentTimeMillis()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4d
        L47:
            long r0 = r6.c
            r2 = 2
            r5.E(r4, r2, r0)
        L4d:
            r0 = 3
            boolean r6 = r6.d
            r5.z(r4, r0, r6)
            r5.c(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.search.p.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
