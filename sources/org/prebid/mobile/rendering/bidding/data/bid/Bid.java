package org.prebid.mobile.rendering.bidding.data.bid;

import org.json.JSONArray;
import org.json.JSONObject;
import org.prebid.mobile.rendering.models.openrtb.bidRequests.MobileSdkPassThrough;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class Bid {
    public double a;
    public String b;
    public int c;
    public int d;
    public Prebid e;
    public String f;
    public String g;
    public String h;
    public String i;
    public MobileSdkPassThrough j;

    public static void b(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (!jSONObject.has(str) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = jSONArrayOptJSONArray.optString(i);
        }
    }

    public final Prebid a() {
        if (this.e == null) {
            this.e = new Prebid();
        }
        return this.e;
    }
}
