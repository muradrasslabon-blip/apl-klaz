package org.prebid.mobile;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class NativeDataAsset extends NativeAsset {
    public DATA_TYPE a = null;
    public Integer b = null;
    public boolean c = false;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public enum DATA_TYPE {
        SPONSORED(1),
        DESC(2),
        RATING(3),
        LIKES(4),
        DOWNLOADS(5),
        PRICE(6),
        SALEPRICE(7),
        PHONE(8),
        ADDRESS(9),
        DESC2(10),
        DESPLAYURL(11),
        CTATEXT(12),
        CUSTOM(500);

        private int id;

        DATA_TYPE(int i) {
            this.id = i;
        }

        public final int a() {
            return this.id;
        }
    }

    @Override // org.prebid.mobile.NativeAsset
    public final JSONObject a(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (PrebidMobile.c) {
                jSONObject.putOpt("id", Integer.valueOf(i));
            }
            jSONObject.putOpt("required", Integer.valueOf(this.c ? 1 : 0));
            jSONObject.putOpt(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, null);
            JSONObject jSONObject2 = new JSONObject();
            DATA_TYPE data_type = this.a;
            jSONObject2.putOpt("type", data_type != null ? Integer.valueOf(data_type.a()) : null);
            jSONObject2.putOpt("len", this.b);
            jSONObject2.putOpt(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, null);
            jSONObject.put("data", jSONObject2);
            return jSONObject;
        } catch (Exception e) {
            LogUtil.c("NativeTitleAsset", "Can't create json object: " + e.getMessage());
            return jSONObject;
        }
    }
}
