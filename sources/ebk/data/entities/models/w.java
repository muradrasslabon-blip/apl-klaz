package ebk.data.entities.models;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w {
    public final String a;
    public final Map b;

    public w(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.a.equals(wVar.a) && this.b.equals(wVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + androidx.camera.camera2.pipe.g1.c(-369639358, 31, this.a);
    }

    public final String toString() {
        return "BroadcastActionData(action=com.ebay.kleinanzeigen.action.NEW_MESSAGE_RECEIVED, data=" + this.a + ", extras=" + this.b + ")";
    }
}
