package org.prebid.mobile.rendering.models.openrtb.bidRequests.source;

import org.prebid.mobile.rendering.models.openrtb.bidRequests.BaseBid;
import org.prebid.mobile.rendering.models.openrtb.bidRequests.Ext;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class Source extends BaseBid {
    public String a;
    public Ext b;

    public final Ext a() {
        if (this.b == null) {
            this.b = new Ext();
        }
        return this.b;
    }
}
