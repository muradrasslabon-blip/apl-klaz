package com.braze.models;

import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class p implements IPutIntoJson {
    public final q a;
    public final double b;
    public Double c;
    public boolean d;

    public p(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        String string = jSONObject.getString("session_id");
        string.getClass();
        UUID uuidFromString = UUID.fromString(string);
        uuidFromString.getClass();
        this.a = new q(uuidFromString);
        this.b = jSONObject.getDouble("start_time");
        this.d = jSONObject.getBoolean("is_sealed");
        this.c = JsonUtils.getDoubleOrNull(jSONObject, "end_time");
    }

    public static final String a(double d, p pVar) {
        return "End time '" + d + "' for session is less than the start time '" + pVar.b + "' for this session.";
    }

    public static final String c() {
        return "Caught exception creating Session Json.";
    }

    public final long d() {
        Double dE = e();
        if (dE == null) {
            return -1L;
        }
        final double dDoubleValue = dE.doubleValue();
        long j = (long) (dDoubleValue - this.b);
        if (j < 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: com.braze.models.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return p.a(dDoubleValue, this);
                }
            }, 6, (Object) null);
        }
        return j;
    }

    public Double e() {
        return this.c;
    }

    public final q f() {
        return this.a;
    }

    @Override // com.braze.models.IPutIntoJson
    public final JSONObject forJsonPut() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("session_id", this.a);
            jSONObject.put("start_time", this.b);
            jSONObject.put("is_sealed", this.d);
            if (e() == null) {
                return jSONObject;
            }
            jSONObject.put("end_time", e());
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) new com.braze.models.inappmessage.l(18), 4, (Object) null);
            return jSONObject;
        }
    }

    public final double g() {
        return this.b;
    }

    public final boolean h() {
        return this.d;
    }

    public String toString() {
        return "\nSession(sessionId=" + this.a + ", startTime=" + this.b + ", endTime=" + e() + ", isSealed=" + this.d + ", duration=" + d() + ")";
    }

    public p(q qVar, double d, Double d2, boolean z) {
        qVar.getClass();
        this.a = qVar;
        this.b = d;
        ((n) this).c = d2;
        this.d = z;
    }
}
