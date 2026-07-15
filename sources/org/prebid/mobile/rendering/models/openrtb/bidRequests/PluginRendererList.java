package org.prebid.mobile.rendering.models.openrtb.bidRequests;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class PluginRendererList extends BaseBid {
    public ArrayList a;

    public final void a(JSONObject jSONObject, ArrayList arrayList) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            PluginRenderer pluginRenderer = (PluginRenderer) it.next();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, pluginRenderer.a);
            jSONObject2.put("version", pluginRenderer.b);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("renderers", jSONArray);
    }
}
