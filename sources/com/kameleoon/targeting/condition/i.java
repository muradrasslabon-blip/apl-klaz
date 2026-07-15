package com.kameleoon.targeting.condition;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i extends q {
    public final Comparable d;
    public final t e;

    public i(JSONObject jSONObject, Comparable comparable) {
        super(jSONObject);
        this.d = comparable;
        t tVarA = t.a(jSONObject.isNull("matchType") ? null : jSONObject.optString("matchType"));
        this.e = tVarA;
        if (tVarA == t.UNKNOWN) {
            com.kameleoon.logging.b.e("Condition type with unknown operator: " + this.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(java.lang.Comparable r7) {
        /*
            r6 = this;
            int[] r0 = com.kameleoon.targeting.condition.h.a
            com.kameleoon.targeting.condition.t r1 = r6.e
            int r2 = r1.ordinal()
            r0 = r0[r2]
            java.lang.Comparable r2 = r6.d
            r3 = 1
            r4 = 0
            if (r0 == r3) goto L30
            r5 = 2
            if (r0 == r5) goto L29
            r5 = 3
            if (r0 == r5) goto L22
            java.lang.String r6 = r6.a
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r1}
            java.lang.String r7 = "Unexpected comparing operation for '%s' condition: %s"
            com.kameleoon.logging.b.f(r7, r6)
            return r4
        L22:
            int r6 = r7.compareTo(r2)
            if (r6 >= 0) goto L37
            goto L36
        L29:
            int r6 = r7.compareTo(r2)
            if (r6 <= 0) goto L37
            goto L36
        L30:
            int r6 = r7.compareTo(r2)
            if (r6 != 0) goto L37
        L36:
            return r3
        L37:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kameleoon.targeting.condition.i.c(java.lang.Comparable):boolean");
    }
}
