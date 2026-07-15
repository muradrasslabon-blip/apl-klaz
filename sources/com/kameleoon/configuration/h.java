package com.kameleoon.configuration;

import androidx.appcompat.app.s;
import com.adjust.sdk.plugin.AdjustSociomantic;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public final int a;
    public final int b;
    public final g c;
    public final double d;
    public final d e;
    public final Integer f;
    public final int g;
    public final com.kameleoon.targeting.c h;

    public h(JSONObject jSONObject, Map map) {
        g gVarValueOf;
        this.a = jSONObject.optInt("id", 0);
        this.b = jSONObject.optInt("order", 0);
        String strOptString = jSONObject.isNull("type") ? null : jSONObject.optString("type");
        try {
            gVarValueOf = g.valueOf(strOptString.toUpperCase());
        } catch (IllegalArgumentException | NullPointerException unused) {
            com.kameleoon.logging.b.i("Unexpected rule type: '%s'", strOptString);
            gVarValueOf = g.UNKNOWN;
        }
        this.c = gVarValueOf;
        this.d = jSONObject.getDouble("exposition");
        this.e = new d(jSONObject);
        this.f = !jSONObject.isNull("respoolTime") ? Integer.valueOf(jSONObject.getInt("respoolTime")) : null;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AdjustSociomantic.SCMCustomerSegment);
        if (jSONObjectOptJSONObject != null) {
            this.h = com.kameleoon.targeting.c.a(jSONObjectOptJSONObject);
            this.g = jSONObjectOptJSONObject.optInt("id", -1);
        } else {
            int iOptInt = jSONObject.optInt("segmentId", -1);
            this.g = iOptInt;
            this.h = iOptInt != -1 ? (com.kameleoon.targeting.c) map.get(Integer.valueOf(iOptInt)) : null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.a != hVar.a || this.b != hVar.b || Double.compare(this.d, hVar.d) != 0 || this.g != hVar.g) {
            return false;
        }
        Integer num = hVar.f;
        Integer num2 = this.f;
        if (num2 != null ? !num2.equals(num) : num != null) {
            return false;
        }
        g gVar = hVar.c;
        g gVar2 = this.c;
        if (gVar2 != null ? !gVar2.equals(gVar) : gVar != null) {
            return false;
        }
        d dVar = hVar.e;
        d dVar2 = this.e;
        if (dVar2 != null ? !dVar2.equals(dVar) : dVar != null) {
            return false;
        }
        com.kameleoon.targeting.c cVar = hVar.h;
        com.kameleoon.targeting.c cVar2 = this.h;
        return cVar2 != null ? cVar2 == cVar : cVar == null;
    }

    public final int hashCode() {
        int i = ((this.a + 59) * 59) + this.b;
        long jDoubleToLongBits = Double.doubleToLongBits(this.d);
        int i2 = ((((i * 59) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 59) + this.g) * 59;
        Integer num = this.f;
        int iHashCode = (i2 + (num == null ? 43 : num.hashCode())) * 59;
        g gVar = this.c;
        int iHashCode2 = (iHashCode + (gVar == null ? 43 : gVar.hashCode())) * 59;
        d dVar = this.e;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 43 : dVar.hashCode())) * 59;
        com.kameleoon.targeting.c cVar = this.h;
        return iHashCode3 + (cVar != null ? cVar.hashCode() : 43);
    }

    public final String toString() {
        return s.n(this.a, "}", new StringBuilder("Rule{id:"));
    }
}
