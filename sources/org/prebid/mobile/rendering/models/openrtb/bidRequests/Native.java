package org.prebid.mobile.rendering.models.openrtb.bidRequests;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.prebid.mobile.NativeEventTracker;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class Native extends BaseBid {
    public JSONObject a;

    public static JSONArray a(ArrayList arrayList) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NativeEventTracker nativeEventTracker = (NativeEventTracker) it.next();
            JSONObject jSONObject = new JSONObject();
            NativeEventTracker.EVENT_TYPE event_type = nativeEventTracker.a;
            if (event_type != null) {
                jSONObject.put("event", event_type.a());
            }
            ArrayList arrayList2 = nativeEventTracker.b;
            if (arrayList2 != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(((NativeEventTracker.EVENT_TRACKING_METHOD) it2.next()).a());
                }
                jSONObject.put("methods", jSONArray2);
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }
}
