package com.braze.triggers.actions;

import com.braze.storage.i4;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g implements a {
    public final String a;
    public final com.braze.triggers.config.c b;
    public final boolean c;
    public com.braze.triggers.utils.b d;
    public final ArrayList e;

    public g(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.a = jSONObject.getString("id");
        this.b = new com.braze.triggers.config.c(jSONObject);
        JSONArray jSONArray = jSONObject.getJSONArray("trigger_condition");
        if (jSONArray.length() > 0) {
            arrayList.addAll(com.braze.triggers.utils.c.a(jSONArray));
        }
        this.c = jSONObject.optBoolean("prefetch", true);
    }

    public static final String a(g gVar, com.braze.triggers.events.b bVar) {
        return androidx.compose.material.c.i("Triggered action ", gVar.a, " not eligible to be triggered by ", bVar.a(), " event. Current device time outside triggered action time window.");
    }

    public final boolean b(com.braze.triggers.events.b bVar) {
        bVar.getClass();
        if ((this.b.a != -1 && DateTimeUtils.nowInSeconds() <= this.b.a) || (this.b.b != -1 && DateTimeUtils.nowInSeconds() >= this.b.b)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new i4(8, this, bVar), 7, (Object) null);
            return false;
        }
        Iterator it = this.e.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((com.braze.triggers.conditions.d) it.next()).a(bVar)) {
                break;
            }
            i++;
        }
        return i != -1;
    }

    public final String c() {
        return this.a;
    }

    public final com.braze.triggers.config.c d() {
        return this.b;
    }

    @Override // com.braze.models.IPutIntoJson
    public JSONObject forJsonPut() {
        try {
            JSONObject jSONObjectForJsonPut = this.b.forJsonPut();
            if (jSONObjectForJsonPut == null) {
                return null;
            }
            jSONObjectForJsonPut.put("id", this.a);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                jSONArray.put(((com.braze.triggers.conditions.d) it.next()).forJsonPut());
            }
            jSONObjectForJsonPut.put("trigger_condition", jSONArray);
            jSONObjectForJsonPut.put("prefetch", this.c);
            return jSONObjectForJsonPut;
        } catch (JSONException unused) {
            return null;
        }
    }
}
