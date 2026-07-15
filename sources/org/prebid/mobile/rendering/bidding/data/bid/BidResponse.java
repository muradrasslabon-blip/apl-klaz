package org.prebid.mobile.rendering.bidding.data.bid;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.prebid.mobile.configuration.AdUnitConfiguration;
import org.prebid.mobile.rendering.models.openrtb.bidRequests.Ext;
import org.prebid.mobile.rendering.models.openrtb.bidRequests.MobileSdkPassThrough;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class BidResponse {
    public ArrayList a;
    public Ext b;
    public boolean c;
    public boolean d;
    public String e;
    public String f;
    public AdUnitConfiguration g;
    public JSONObject h;
    public MobileSdkPassThrough i;

    public final HashMap a() {
        HashMap map = new HashMap();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            for (Bid bid : ((Seatbid) it.next()).a) {
                if (bid.a() != null) {
                    map.putAll(bid.a().a);
                }
            }
        }
        return map;
    }

    public final Bid b() {
        ArrayList arrayList = this.a;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            for (Bid bid : ((Seatbid) it.next()).a) {
                Prebid prebidA = bid.a();
                boolean z = false;
                if (prebidA != null) {
                    HashMap map = prebidA.a;
                    if (!map.isEmpty()) {
                        boolean z2 = map.containsKey("hb_pb") && map.containsKey("hb_bidder");
                        if (!this.d) {
                            z = z2;
                        } else if (z2 && map.containsKey("hb_cache_id")) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    this.f = bid.h;
                    return bid;
                }
            }
        }
        return null;
    }

    public final boolean c() {
        Bid bidB = b();
        if (bidB == null) {
            return false;
        }
        String str = bidB.i;
        if (str != null && !str.isEmpty()) {
            return str.equals("video");
        }
        String str2 = bidB.b;
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return Pattern.compile("<VAST\\s.*version\\s*=\\s*[\"'].*[\"'](\\s.*|)?>").matcher(str2).find();
    }
}
