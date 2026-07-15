package com.braze.models.outgoing;

import com.amazon.device.ads.DTBMetricsConfiguration;
import com.braze.models.IPutIntoJson;
import com.braze.models.m;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements IPutIntoJson, m {
    public final String a;
    public final Boolean b;
    public final i c;

    public k(String str, Boolean bool, i iVar) {
        this.a = str;
        this.b = bool;
        this.c = iVar;
    }

    public final boolean c() {
        return this.b != null;
    }

    @Override // com.braze.models.IPutIntoJson
    public final JSONObject forJsonPut() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.a;
        if (str != null && str.length() != 0) {
            jSONObject.put("user_id", this.a);
        }
        Boolean bool = this.b;
        if (bool != null) {
            jSONObject.put("triggers", bool.booleanValue());
        }
        i iVar = this.c;
        if (iVar != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("config_time", iVar.a);
            jSONObject.put(DTBMetricsConfiguration.CONFIG_DIR, jSONObject2);
        }
        return jSONObject;
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() throws JSONException {
        i iVar;
        JSONObject jSONObjectForJsonPut = forJsonPut();
        if (jSONObjectForJsonPut.length() == 0) {
            return true;
        }
        if (this.b == null && (iVar = this.c) != null) {
            return !iVar.b;
        }
        if (jSONObjectForJsonPut.length() == 1) {
            return jSONObjectForJsonPut.has("user_id");
        }
        return false;
    }
}
