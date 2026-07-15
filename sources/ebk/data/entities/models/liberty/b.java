package ebk.data.entities.models.liberty;

import de.kleinanzeigen.liberty.f;
import ebk.ui.search2.srp.usecases.m;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final m a;
    public final boolean b;
    public f c;
    public int d = Integer.MIN_VALUE;
    public Boolean e;

    public b(m mVar, boolean z) {
        this.a = mVar;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(int r5, kotlin.coroutines.jvm.internal.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ebk.data.entities.models.liberty.a
            if (r0 == 0) goto L13
            r0 = r6
            ebk.data.entities.models.liberty.a r0 = (ebk.data.entities.models.liberty.a) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            ebk.data.entities.models.liberty.a r0 = new ebk.data.entities.models.liberty.a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.k
            kotlin.coroutines.intrinsics.a r1 = kotlin.coroutines.intrinsics.a.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            int r5 = r0.j
            kotlin.p.n(r6)
            goto L4e
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            com.braze.l1.a(r4)
            r4 = 0
            return r4
        L30:
            kotlin.p.n(r6)
            int r6 = r4.d
            if (r6 != r5) goto L3c
            de.kleinanzeigen.liberty.f r6 = r4.c
            if (r6 == 0) goto L3c
            return r6
        L3c:
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            r0.j = r5
            r0.m = r3
            ebk.ui.search2.srp.usecases.m r2 = r4.a
            java.lang.Object r6 = r2.invoke(r6, r0)
            if (r6 != r1) goto L4e
            return r1
        L4e:
            de.kleinanzeigen.liberty.f r6 = (de.kleinanzeigen.liberty.f) r6
            if (r6 == 0) goto L5e
            r4.d = r5
            r4.c = r6
            boolean r5 = r4.b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r4.e = r5
        L5e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.liberty.b.a(int, kotlin.coroutines.jvm.internal.c):java.lang.Object");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.a == bVar.a && this.b == bVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LazySponsoredAdCreateConfig(adSlotCreator=" + this.a + ", isFullWidth=" + this.b + ")";
    }
}
