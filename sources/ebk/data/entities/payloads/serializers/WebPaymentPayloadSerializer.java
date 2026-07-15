package ebk.data.entities.payloads.serializers;

import ebk.ui.payment.payment_features.PaymentItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class WebPaymentPayloadSerializer implements ebk.data.remote.converter.a {
    @Override // ebk.data.remote.converter.a
    public final String a() {
        return "application/json";
    }

    @Override // ebk.data.remote.converter.a
    public final String b(Object obj) throws JSONException {
        List<PaymentItem> list = (List) obj;
        list.getClass();
        ArrayList arrayList = new ArrayList(x.o(list, 10));
        for (PaymentItem paymentItem : list) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adId", paymentItem.a);
            jSONObject.put("articleId", paymentItem.b);
            Map map = paymentItem.c;
            if (map != null) {
                jSONObject.put("attributes", new JSONObject(map));
            }
            arrayList.add(jSONObject);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.put((JSONObject) it.next());
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("items", jSONArray);
        String string = jSONObject2.toString();
        string.getClass();
        return string;
    }
}
