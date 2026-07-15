package com.kameleoon.targeting.condition;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends q {
    public final /* synthetic */ int d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(JSONObject jSONObject, int i) {
        super(jSONObject);
        this.d = i;
        switch (i) {
            case 1:
                super(jSONObject);
                this.e = jSONObject.isNull(ApsMetricsDataMap.APSMETRICS_FIELD_OS) ? null : jSONObject.optString(ApsMetricsDataMap.APSMETRICS_FIELD_OS);
                break;
            case 2:
                super(jSONObject);
                this.e = jSONObject.isNull("visitorType") ? "" : jSONObject.optString("visitorType");
                break;
            case 3:
                super(jSONObject);
                try {
                    this.e = com.kameleoon.data.h.valueOf(jSONObject.optString("device").toUpperCase());
                } catch (IllegalArgumentException | NullPointerException unused) {
                    com.kameleoon.logging.b.e("Unexpected Device.Type: " + jSONObject.optString("device"));
                    this.e = com.kameleoon.data.h.DESKTOP;
                    return;
                }
                break;
            default:
                this.e = jSONObject.isNull("campaignType") ? null : jSONObject.optString("campaignType");
                break;
        }
    }

    public static boolean c(d dVar) {
        Map map = dVar.b;
        Map map2 = dVar.b;
        return map.isEmpty() || (map2.size() == 1 && map2.containsKey(Integer.valueOf(dVar.a)));
    }

    @Override // com.kameleoon.targeting.condition.q
    public final boolean a(Object obj) {
        d dVar;
        Map map;
        int i = this.d;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                String str = (String) obj2;
                if (obj instanceof d) {
                    dVar = (d) obj;
                    map = dVar.c;
                    str.getClass();
                    switch (str) {
                        case "ANY":
                            if (map.isEmpty() && c(dVar)) {
                                return true;
                            }
                            break;
                        case "EXPERIMENT":
                            return c(dVar);
                        case "PERSONALIZATION":
                            return map.isEmpty();
                        default:
                            com.kameleoon.logging.b.f("Unexpected campaign type for %s condition: %s", this.a, str);
                            break;
                    }
                }
                return false;
            case 1:
                if (obj instanceof com.kameleoon.data.l) {
                    return "ANDROID".equals((String) obj2);
                }
                return false;
            case 2:
                if (obj != null && !(obj instanceof com.kameleoon.data.p)) {
                    return false;
                }
                boolean z = ((com.kameleoon.data.p) obj).a.size() <= 1;
                String str2 = (String) obj2;
                str2.getClass();
                if (str2.equals("NEW")) {
                    return z;
                }
                if (str2.equals("RETURNING")) {
                    return !z;
                }
                return false;
            default:
                if (obj instanceof com.kameleoon.data.i) {
                    com.kameleoon.data.i iVar = (com.kameleoon.data.i) obj;
                    com.kameleoon.data.h hVar = (com.kameleoon.data.h) obj2;
                    if (hVar != null && hVar == iVar.a) {
                        return true;
                    }
                }
                return false;
        }
    }
}
