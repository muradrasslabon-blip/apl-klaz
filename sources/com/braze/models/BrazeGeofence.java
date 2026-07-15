package com.braze.models;

import androidx.camera.camera2.pipe.g1;
import com.adjust.sdk.Constants;
import com.amazon.aps.shared.analytics.APSEvent;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.z0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class BrazeGeofence implements IPutIntoJson<JSONObject>, Comparable<BrazeGeofence> {
    public static final d Companion = new d();
    private final boolean analyticsEnabledEnter;
    private final boolean analyticsEnabledExit;
    private final int cooldownEnterSeconds;
    private final int cooldownExitSeconds;
    private double distanceFromGeofenceRefresh;
    private final boolean enterEvents;
    private final boolean exitEvents;
    private final String id;
    private final JSONObject jsonObject;
    private final double latitude;
    private final double longitude;
    private final int notificationResponsivenessMs;
    private final int radiusMeter;

    /* JADX WARN: Illegal instructions before constructor call */
    public BrazeGeofence(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        String string = jSONObject.getString("id");
        string.getClass();
        this(jSONObject, string, jSONObject.getDouble("latitude"), jSONObject.getDouble("longitude"), jSONObject.getInt("radius"), jSONObject.getInt("cooldown_enter"), jSONObject.getInt("cooldown_exit"), jSONObject.getBoolean("analytics_enabled_enter"), jSONObject.getBoolean("analytics_enabled_exit"), jSONObject.optBoolean("enter_events", true), jSONObject.optBoolean("exit_events", true), jSONObject.optInt("notification_responsiveness", Constants.CONNECTION_TIMEOUT_VERIFY));
    }

    public static final /* synthetic */ void write$Self$android_sdk_base_release(BrazeGeofence brazeGeofence, kotlinx.serialization.encoding.b bVar, kotlinx.serialization.descriptors.e eVar) {
        bVar.B(eVar, 0, brazeGeofence.id);
        bVar.D(eVar, 1, brazeGeofence.latitude);
        bVar.D(eVar, 2, brazeGeofence.longitude);
        bVar.w(3, brazeGeofence.radiusMeter, eVar);
        bVar.w(4, brazeGeofence.cooldownEnterSeconds, eVar);
        bVar.w(5, brazeGeofence.cooldownExitSeconds, eVar);
        bVar.z(eVar, 6, brazeGeofence.analyticsEnabledEnter);
        bVar.z(eVar, 7, brazeGeofence.analyticsEnabledExit);
        bVar.z(eVar, 8, brazeGeofence.enterEvents);
        bVar.z(eVar, 9, brazeGeofence.exitEvents);
        bVar.w(10, brazeGeofence.notificationResponsivenessMs, eVar);
        if (!bVar.q(eVar) && Double.compare(brazeGeofence.distanceFromGeofenceRefresh, -1.0d) == 0) {
            return;
        }
        bVar.D(eVar, 11, brazeGeofence.distanceFromGeofenceRefresh);
    }

    @Override // java.lang.Comparable
    public int compareTo(BrazeGeofence brazeGeofence) {
        brazeGeofence.getClass();
        double d = this.distanceFromGeofenceRefresh;
        return (d != -1.0d && d < brazeGeofence.distanceFromGeofenceRefresh) ? -1 : 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!BrazeGeofence.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        BrazeGeofence brazeGeofence = (BrazeGeofence) obj;
        return kotlin.jvm.internal.n.d(this.id, brazeGeofence.id) && this.latitude == brazeGeofence.latitude && this.longitude == brazeGeofence.longitude && this.radiusMeter == brazeGeofence.radiusMeter && this.cooldownEnterSeconds == brazeGeofence.cooldownEnterSeconds && this.cooldownExitSeconds == brazeGeofence.cooldownExitSeconds && this.analyticsEnabledEnter == brazeGeofence.analyticsEnabledEnter && this.analyticsEnabledExit == brazeGeofence.analyticsEnabledExit && this.enterEvents == brazeGeofence.enterEvents && this.exitEvents == brazeGeofence.exitEvents && this.notificationResponsivenessMs == brazeGeofence.notificationResponsivenessMs;
    }

    public final String getId() {
        return this.id;
    }

    public final double getRadiusMeters() {
        return this.radiusMeter;
    }

    public int hashCode() {
        return Double.hashCode(getRadiusMeters()) + ((androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e((((((androidx.compose.material.c.b(androidx.compose.material.c.b(g1.c(this.jsonObject.hashCode() * 31, 31, this.id), 31, this.latitude), 31, this.longitude) + this.radiusMeter) * 31) + this.cooldownEnterSeconds) * 31) + this.cooldownExitSeconds) * 31, 31, this.analyticsEnabledEnter), 31, this.analyticsEnabledExit), 31, this.enterEvents), 31, this.exitEvents) + this.notificationResponsivenessMs) * 31);
    }

    public String toString() {
        String str = this.id;
        double d = this.latitude;
        double d2 = this.longitude;
        int i = this.radiusMeter;
        int i2 = this.cooldownEnterSeconds;
        int i3 = this.cooldownExitSeconds;
        boolean z = this.analyticsEnabledEnter;
        boolean z2 = this.analyticsEnabledExit;
        boolean z3 = this.enterEvents;
        boolean z4 = this.exitEvents;
        int i4 = this.notificationResponsivenessMs;
        double d3 = this.distanceFromGeofenceRefresh;
        StringBuilder sb = new StringBuilder("BrazeGeofence{id=");
        sb.append(str);
        sb.append(", \n            |latitude, longitude=(");
        sb.append(d);
        sb.append(", ");
        sb.append(d2);
        sb.append("),\n            |radiusMeters=");
        androidx.compose.material.c.v(sb, i, ", \n            |cooldownEnterSeconds=", i2, ", \n            |cooldownExitSeconds=");
        com.adyen.checkout.components.core.internal.data.model.i.x(sb, i3, ", \n            |analyticsEnabledEnter=", z, ", \n            |analyticsEnabledExit=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sb, z2, ", \n            |enterEvents=", z3, ", \n            |exitEvents=");
        com.adyen.checkout.components.core.internal.data.model.i.B(sb, z4, ", \n            |notificationResponsivenessMs=", i4, ", \n            |distanceFromGeofenceRefresh=");
        sb.append(d3);
        sb.append(" }\n            |\n        ");
        return kotlin.text.p.d(sb.toString());
    }

    @Override // com.braze.models.IPutIntoJson
    public JSONObject forJsonPut() {
        return this.jsonObject;
    }

    public BrazeGeofence(JSONObject jSONObject, String str, double d, double d2, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, int i4) {
        jSONObject.getClass();
        str.getClass();
        this.jsonObject = jSONObject;
        this.id = str;
        this.latitude = d;
        this.longitude = d2;
        this.radiusMeter = i;
        this.cooldownEnterSeconds = i2;
        this.cooldownExitSeconds = i3;
        this.analyticsEnabledEnter = z;
        this.analyticsEnabledExit = z2;
        this.enterEvents = z3;
        this.exitEvents = z4;
        this.notificationResponsivenessMs = i4;
        this.distanceFromGeofenceRefresh = -1.0d;
    }

    public /* synthetic */ BrazeGeofence(int i, String str, double d, double d2, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, double d3, j1 j1Var) {
        if (2047 == (i & 2047)) {
            this.jsonObject = new JSONObject();
            this.id = str;
            this.latitude = d;
            this.longitude = d2;
            this.radiusMeter = i2;
            this.cooldownEnterSeconds = i3;
            this.cooldownExitSeconds = i4;
            this.analyticsEnabledEnter = z;
            this.analyticsEnabledExit = z2;
            this.enterEvents = z3;
            this.exitEvents = z4;
            this.notificationResponsivenessMs = i5;
            this.distanceFromGeofenceRefresh = (i & APSEvent.EXCEPTION_LOG_SIZE) == 0 ? -1.0d : d3;
            return;
        }
        z0.j(i, 2047, c.a.getDescriptor());
        throw null;
    }
}
