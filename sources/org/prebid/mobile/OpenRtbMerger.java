package org.prebid.mobile;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.device.ads.DtbConstants;
import com.amazon.device.ads.DtbDeviceData;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class OpenRtbMerger {
    public static final String[] a = {"consent"};
    public static final String[] b = {"gdpr", DtbConstants.APS_ADMOB_CONST_CCPA_US_PRIVACY, "coppa"};
    public static final String[] c = {"lat", "lon", "type", "accuracy", "lastfix", "country", "region", "regionfips104", "metro", "city", "zip", "utcoffset"};
    public static final String[] d = {"ua", "dnt", "lmt", "ip", "ipv6", "devicetype", "make", DtbDeviceData.DEVICE_DATA_MODEL_KEY, ApsMetricsDataMap.APSMETRICS_FIELD_OS, "osv", "hwv", "flashver", "language", "carrier", "mccmnc", "ifa", "didsha1", "didmd5", "dpidsha1", "dpidmd5", ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, "w", "ppi", "js", "connectiontype", "pxratio", "geo", ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS};

    public static void a(String str, JSONObject jSONObject) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            d(jSONObject2);
            b(jSONObject, jSONObject2);
        } catch (Exception e) {
            LogUtil.c("OpenRtbMerger", "Can't merge OpenRTB config: " + e.getMessage());
        }
    }

    public static void b(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject2.opt(next);
            if (jSONObject.has(next)) {
                Object objOpt2 = jSONObject.opt(next);
                if (objOpt instanceof JSONObject) {
                    JSONObject jSONObject3 = (JSONObject) objOpt;
                    if (objOpt2 instanceof JSONObject) {
                        b((JSONObject) objOpt2, jSONObject3);
                    }
                }
                if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    if (objOpt2 instanceof JSONArray) {
                        JSONArray jSONArray2 = (JSONArray) objOpt2;
                        if (jSONArray.length() != 0) {
                            int i = 0;
                            if (jSONArray2.length() == 0) {
                                while (i < jSONArray.length()) {
                                    jSONArray2.put(i, jSONArray.get(i));
                                    i++;
                                }
                            } else if (jSONArray2.opt(0).getClass() != jSONArray.opt(0).getClass()) {
                                LogUtil.e(2, "OpenRtbMerger", "JSON arrays of different types. Rewriting with OpenRTB values...");
                                jSONObject.put(next, jSONArray);
                            } else {
                                while (i < jSONArray.length()) {
                                    jSONArray2.put(jSONArray.get(i));
                                    i++;
                                }
                            }
                        }
                    }
                }
                jSONObject.put(next, objOpt);
            } else {
                jSONObject.put(next, objOpt);
            }
        }
    }

    public static void c(JSONObject jSONObject, String... strArr) {
        if (jSONObject == null) {
            return;
        }
        for (String str : strArr) {
            jSONObject.remove(str);
        }
    }

    public static void d(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("user");
        c(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS) : null, a);
        c(jSONObject.optJSONObject("regs"), b);
        c(jSONObject.optJSONObject("geo"), c);
        c(jSONObject.optJSONObject("device"), d);
    }
}
