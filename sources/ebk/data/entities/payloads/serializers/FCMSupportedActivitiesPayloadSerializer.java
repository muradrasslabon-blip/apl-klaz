package ebk.data.entities.payloads.serializers;

import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class FCMSupportedActivitiesPayloadSerializer implements ebk.data.remote.converter.a {
    @Override // ebk.data.remote.converter.a
    public final String a() {
        return "application/json";
    }

    @Override // ebk.data.remote.converter.a
    public final String b(Object obj) throws JSONException {
        List list = (List) obj;
        list.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tags", new JSONArray((Collection) list));
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }
}
