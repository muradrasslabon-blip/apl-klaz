package com.kameleoon.targeting.condition;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends q {
    public final int d;
    public final int e;
    public final double f;
    public final double g;

    public g(JSONObject jSONObject) {
        super(jSONObject);
        this.d = jSONObject.optInt("goalId", -1);
        this.e = jSONObject.optInt("keyMomentId", -1);
        this.f = jSONObject.optDouble("lowerBound", Double.MAX_VALUE);
        this.g = jSONObject.optDouble("upperBound", Double.MIN_VALUE);
    }

    @Override // com.kameleoon.targeting.condition.q
    public final boolean a(Object obj) {
        Map map;
        Map map2;
        Double d;
        return (obj instanceof com.kameleoon.data.k) && (map = ((com.kameleoon.data.k) obj).a) != null && (map2 = (Map) map.get(Integer.valueOf(this.e))) != null && (d = (Double) map2.get(Integer.valueOf(this.d))) != null && d.doubleValue() >= this.f && d.doubleValue() <= this.g;
    }
}
