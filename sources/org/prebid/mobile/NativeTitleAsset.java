package org.prebid.mobile;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class NativeTitleAsset extends NativeAsset {
    public int a;
    public boolean b;

    @Override // org.prebid.mobile.NativeAsset
    public final JSONObject a(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (PrebidMobile.c) {
                jSONObject.putOpt("id", Integer.valueOf(i));
            }
            jSONObject.putOpt("required", Integer.valueOf(this.b ? 1 : 0));
            jSONObject.putOpt(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, null);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("len", Integer.valueOf(this.a));
            jSONObject2.putOpt(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, null);
            jSONObject.put("title", jSONObject2);
            return jSONObject;
        } catch (Exception e) {
            LogUtil.c("NativeTitleAsset", "Can't create json object: " + e.getMessage());
            return jSONObject;
        }
    }
}
