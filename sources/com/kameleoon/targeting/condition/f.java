package com.kameleoon.targeting.condition;

import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public class f extends q {
    public final /* synthetic */ int d;
    public String e;
    public Object f;
    public Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(JSONObject jSONObject, int i) {
        super(jSONObject);
        this.d = i;
        switch (i) {
            case 1:
                super(jSONObject);
                this.e = jSONObject.isNull("version") ? null : jSONObject.optString("version");
                this.f = t.a(jSONObject.isNull("versionMatchType") ? null : jSONObject.optString("versionMatchType"));
                break;
            case 2:
                super(jSONObject);
                break;
            default:
                this.e = jSONObject.isNull("country") ? null : jSONObject.optString("country");
                this.f = jSONObject.isNull("region") ? null : jSONObject.optString("region");
                this.g = jSONObject.isNull("city") ? null : jSONObject.optString("city");
                break;
        }
    }

    @Override // com.kameleoon.targeting.condition.q
    public boolean a(Object obj) {
        String str;
        String str2;
        switch (this.d) {
            case 0:
                try {
                    com.kameleoon.data.j jVar = (com.kameleoon.data.j) ((com.kameleoon.data.visitor.e) obj).b;
                    String str3 = this.e;
                    if (str3 != null && str3.equalsIgnoreCase(jVar.c) && (((str = (String) this.f) == null || str.equalsIgnoreCase(jVar.d)) && ((str2 = (String) this.g) == null || str2.equalsIgnoreCase(jVar.e)))) {
                        return true;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
                return false;
            case 1:
                return (obj instanceof com.kameleoon.utils.f) && c((com.kameleoon.utils.f) obj);
            default:
                if (!(obj instanceof String)) {
                    return false;
                }
                String str4 = (String) obj;
                t tVar = (t) this.f;
                String str5 = this.e;
                int i = m.a[tVar.ordinal()];
                if (i == 1) {
                    return str4.equals(str5);
                }
                if (i == 2) {
                    return str4.contains(str5);
                }
                if (i != 3) {
                    com.kameleoon.logging.b.f("Unexpected comparing operation for '%s' condition: %s", this.a, tVar);
                    return false;
                }
                if (((Pattern) this.g) == null) {
                    this.g = Pattern.compile(str5);
                }
                return ((Pattern) this.g).matcher(str4).matches();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(com.kameleoon.utils.f r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f
            com.kameleoon.targeting.condition.t r0 = (com.kameleoon.targeting.condition.t) r0
            java.lang.String r1 = r5.e
            java.lang.Object r2 = r5.g
            com.kameleoon.utils.f r2 = (com.kameleoon.utils.f) r2
            if (r2 != 0) goto L12
            com.kameleoon.utils.f r2 = com.kameleoon.utils.f.b(r1)
            r5.g = r2
        L12:
            java.lang.Object r2 = r5.g
            com.kameleoon.utils.f r2 = (com.kameleoon.utils.f) r2
            r3 = 0
            if (r2 == 0) goto L5f
            if (r6 == 0) goto L5f
            com.kameleoon.utils.f r2 = com.kameleoon.utils.f.e
            if (r6 != r2) goto L20
            goto L5f
        L20:
            int[] r1 = com.kameleoon.targeting.condition.w.a
            int r2 = r0.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L53
            r4 = 2
            if (r1 == r4) goto L48
            r4 = 3
            if (r1 == r4) goto L3d
            java.lang.String r5 = r5.a
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r0}
            java.lang.String r6 = "Unexpected comparing operation for %s condition: %s"
            com.kameleoon.logging.b.f(r6, r5)
            return r3
        L3d:
            java.lang.Object r5 = r5.g
            com.kameleoon.utils.f r5 = (com.kameleoon.utils.f) r5
            int r5 = r5.compareTo(r6)
            if (r5 <= 0) goto L5e
            goto L5d
        L48:
            java.lang.Object r5 = r5.g
            com.kameleoon.utils.f r5 = (com.kameleoon.utils.f) r5
            int r5 = r5.compareTo(r6)
            if (r5 >= 0) goto L5e
            goto L5d
        L53:
            java.lang.Object r5 = r5.g
            com.kameleoon.utils.f r5 = (com.kameleoon.utils.f) r5
            int r5 = r5.compareTo(r6)
            if (r5 != 0) goto L5e
        L5d:
            return r2
        L5e:
            return r3
        L5f:
            java.lang.String r5 = "VersionCondition has unexpected values to compare, condition version: '%s', provided version: '%s'"
            java.lang.Object[] r6 = new java.lang.Object[]{r1, r6}
            com.kameleoon.logging.b.f(r5, r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kameleoon.targeting.condition.f.c(com.kameleoon.utils.f):boolean");
    }
}
