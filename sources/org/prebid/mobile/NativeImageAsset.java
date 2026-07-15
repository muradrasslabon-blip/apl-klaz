package org.prebid.mobile;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class NativeImageAsset extends NativeAsset {
    public IMAGE_TYPE a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f = new ArrayList();
    public boolean g = false;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public enum IMAGE_TYPE {
        ICON(1),
        MAIN(3),
        CUSTOM(500);

        private int id;

        IMAGE_TYPE(int i) {
            this.id = i;
        }

        public final int a() {
            return this.id;
        }
    }

    public NativeImageAsset(int i, int i2, int i3, int i4) {
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.e = -1;
        this.d = i;
        this.e = i2;
        this.b = i3;
        this.c = i4;
    }

    @Override // org.prebid.mobile.NativeAsset
    public final JSONObject a(int i) {
        ArrayList arrayList = this.f;
        JSONObject jSONObject = new JSONObject();
        try {
            if (PrebidMobile.c) {
                jSONObject.putOpt("id", Integer.valueOf(i));
            }
            jSONObject.putOpt("required", Integer.valueOf(this.g ? 1 : 0));
            jSONObject.putOpt(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, null);
            JSONObject jSONObject2 = new JSONObject();
            IMAGE_TYPE image_type = this.a;
            jSONObject2.putOpt("type", image_type != null ? Integer.valueOf(image_type.a()) : null);
            int i2 = this.d;
            if (i2 > 0) {
                jSONObject2.put("w", i2);
            }
            jSONObject2.put("wmin", this.b);
            int i3 = this.e;
            if (i3 > 0) {
                jSONObject2.put(ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, i3);
            }
            jSONObject2.put("hmin", this.c);
            jSONObject2.putOpt(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS, null);
            if (!arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject2.putOpt("mimes", jSONArray);
            }
            jSONObject.put("img", jSONObject2);
            return jSONObject;
        } catch (Exception e) {
            LogUtil.c("NativeImageAsset", "Can't create json object: " + e.getMessage());
            return jSONObject;
        }
    }
}
