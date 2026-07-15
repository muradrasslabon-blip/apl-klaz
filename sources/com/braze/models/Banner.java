package com.braze.models;

import androidx.camera.camera2.pipe.g1;
import com.braze.managers.f2;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.surveymonkey.surveymonkeyandroidsdk.utils.SMConstants;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class Banner implements IPutIntoJson<JSONObject> {
    public static final a Companion = new a();
    private final long expirationTimestampSeconds;
    private final String html;
    private final boolean isControl;
    private final boolean isTestSend;
    private final String placementId;
    private final JSONObject properties;
    private final String trackingId;
    private String userId;

    public Banner(String str, String str2, String str3, boolean z, long j, boolean z2, JSONObject jSONObject) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        jSONObject.getClass();
        this.trackingId = str;
        this.placementId = str2;
        this.html = str3;
        this.isControl = z;
        this.expirationTimestampSeconds = j;
        this.isTestSend = z2;
        this.properties = jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forJsonPut$lambda$0() {
        return "Caught exception creating Banner Json.";
    }

    public final Banner deepcopy$android_sdk_base_release() {
        return new Banner(this.trackingId, this.placementId, this.html, this.isControl, this.expirationTimestampSeconds, this.isTestSend, getProperties());
    }

    @Override // com.braze.models.IPutIntoJson
    public JSONObject forJsonPut() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("id", this.trackingId);
            jSONObject2.put(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER, this.placementId);
            jSONObject2.put(SMConstants.HTML, this.html);
            jSONObject2.put("is_control", this.isControl);
            jSONObject2.put("expires_at", this.expirationTimestampSeconds);
            jSONObject2.put("is_test_send", this.isTestSend);
            jSONObject2.put("properties", getProperties());
            jSONObject.put("banner", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, (Function0) new f2(8), 4, (Object) null);
            return jSONObject;
        }
    }

    public final String getHtml() {
        return this.html;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public JSONObject getProperties() {
        return this.properties;
    }

    public final String getTrackingId() {
        return this.trackingId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final boolean isControl() {
        return this.isControl;
    }

    public final boolean isExpired() {
        long j = this.expirationTimestampSeconds;
        return j != -1 && j < DateTimeUtils.nowInSeconds();
    }

    public final boolean isTestSend() {
        return this.isTestSend;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public String toString() {
        String str = this.trackingId;
        String str2 = this.placementId;
        String str3 = this.html;
        boolean z = this.isControl;
        long j = this.expirationTimestampSeconds;
        boolean z2 = this.isTestSend;
        JSONObject properties = getProperties();
        StringBuilder sbW = g1.w("\n            Banner{\n            trackingId='", str, "'\n            placementId='", str2, "'\n            html='");
        androidx.room.coroutines.f.z(str3, "'\n            isControl=", "\n            expirationTimestampSeconds=", sbW, z);
        sbW.append(j);
        sbW.append("\n            isTestSend=");
        sbW.append(z2);
        sbW.append("\n            properties=");
        sbW.append(properties);
        sbW.append("\n            }\n        ");
        return kotlin.text.p.c(sbW.toString());
    }
}
