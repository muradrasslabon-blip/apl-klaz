package org.prebid.mobile.rendering.models.openrtb.bidRequests;

import java.io.Serializable;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class Ext implements Serializable {
    public final HashMap a = new HashMap();

    public final JSONObject a() {
        return new JSONObject(this.a);
    }

    public final void b(String str, String str2) {
        this.a.put(str, str2);
    }

    public final void c(String str, JSONObject jSONObject) {
        this.a.put(str, jSONObject);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HashMap map = ((Ext) obj).a;
        HashMap map2 = this.a;
        return map2 != null ? map2.equals(map) : map == null;
    }

    public final int hashCode() {
        HashMap map = this.a;
        if (map != null) {
            return map.hashCode();
        }
        return 0;
    }
}
