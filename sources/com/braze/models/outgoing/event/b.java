package com.braze.models.outgoing.event;

import com.braze.enums.d;
import com.braze.models.inappmessage.l;
import com.braze.models.k;
import com.braze.models.q;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.t;
import kotlin.reflect.i;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements k {
    public static final a g;
    public static final /* synthetic */ i[] h;
    public final d a;
    public final JSONObject b;
    public final double c;
    public final String d;
    public final com.braze.support.delegates.a e;
    public final com.braze.support.delegates.a f;

    static {
        t tVar = new t(b.class, "userId", "getUserId()Ljava/lang/String;", 0);
        k0.a.getClass();
        h = new i[]{tVar, new t(b.class, "sessionId", "getSessionId()Lcom/braze/models/SessionId;", 0)};
        g = new a();
    }

    public b(d dVar, JSONObject jSONObject, double d, String str) {
        dVar.getClass();
        jSONObject.getClass();
        str.getClass();
        this.a = dVar;
        this.b = jSONObject;
        this.c = d;
        this.d = str;
        this.e = new com.braze.support.delegates.a();
        this.f = new com.braze.support.delegates.a();
        if (dVar != d.I) {
            return;
        }
        com.google.gson.internal.b.n("Event type cannot be unknown.");
        throw null;
    }

    public static final String c() {
        return "Caught exception creating Braze event json";
    }

    public final void a(q qVar) {
        this.f.setValue(this, h[1], qVar);
    }

    public final d d() {
        return this.a;
    }

    public final String e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        return n.d(this.d, ((b) obj).d);
    }

    @Override // com.braze.models.IPutIntoJson
    public final JSONObject forJsonPut() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, this.a.a);
            jSONObject.put("data", this.b);
            jSONObject.put("time", this.c);
            com.braze.support.delegates.a aVar = this.e;
            i[] iVarArr = h;
            i iVar = iVarArr[0];
            aVar.getClass();
            iVar.getClass();
            String str = (String) aVar.a;
            if (str != null && str.length() != 0) {
                com.braze.support.delegates.a aVar2 = this.e;
                i iVar2 = iVarArr[0];
                aVar2.getClass();
                iVar2.getClass();
                jSONObject.put("user_id", (String) aVar2.a);
            }
            com.braze.support.delegates.a aVar3 = this.f;
            i iVar3 = iVarArr[1];
            aVar3.getClass();
            iVar3.getClass();
            q qVar = (q) aVar3.a;
            if (qVar != null) {
                jSONObject.put("session_id", qVar.b);
            }
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) new l(16), 4, (Object) null);
            return jSONObject;
        }
    }

    public final int hashCode() {
        return this.d.hashCode();
    }

    public final String toString() {
        return a();
    }

    public /* synthetic */ b(d dVar, JSONObject jSONObject, double d, int i) {
        this(dVar, (i & 2) != 0 ? new JSONObject() : jSONObject, (i & 4) != 0 ? DateTimeUtils.nowInSecondsPrecise() : d, UUID.randomUUID().toString());
    }
}
