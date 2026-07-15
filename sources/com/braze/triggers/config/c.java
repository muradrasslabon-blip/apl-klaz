package com.braze.triggers.config;

import com.braze.models.IPutIntoJson;
import com.braze.support.BrazeLogger;
import com.braze.support.w;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements IPutIntoJson {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final b f;
    public final int g;

    public c(JSONObject jSONObject) {
        jSONObject.getClass();
        this.a = jSONObject.optLong("start_time", -1L);
        this.b = jSONObject.optLong("end_time", -1L);
        this.c = jSONObject.optInt("priority", 0);
        this.g = jSONObject.optInt("min_seconds_since_last_trigger", -1);
        this.d = jSONObject.optInt("delay", 0);
        this.e = jSONObject.optInt("timeout", -1);
        this.f = new b(jSONObject);
    }

    public static final String c() {
        return "Could not convert ScheduleConfig to JSON";
    }

    public final int d() {
        return this.d;
    }

    public final b e() {
        return this.f;
    }

    @Override // com.braze.models.IPutIntoJson
    public final JSONObject forJsonPut() {
        try {
            JSONObject jSONObjectForJsonPut = this.f.forJsonPut();
            if (jSONObjectForJsonPut == null) {
                return null;
            }
            jSONObjectForJsonPut.put("start_time", this.a);
            jSONObjectForJsonPut.put("end_time", this.b);
            jSONObjectForJsonPut.put("priority", this.c);
            jSONObjectForJsonPut.put("min_seconds_since_last_trigger", this.g);
            jSONObjectForJsonPut.put("timeout", this.e);
            jSONObjectForJsonPut.put("delay", this.d);
            return jSONObjectForJsonPut;
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) new w(12), 4, (Object) null);
            return null;
        }
    }
}
