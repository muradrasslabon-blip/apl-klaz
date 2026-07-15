package org.prebid.mobile.rendering.networking.parameters;

import java.util.ArrayList;
import org.prebid.mobile.rendering.models.openrtb.BidRequest;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class AdRequestInput {
    public BidRequest a;

    public AdRequestInput() {
        BidRequest bidRequest = new BidRequest();
        bidRequest.b = null;
        bidRequest.c = null;
        bidRequest.d = new ArrayList();
        bidRequest.e = null;
        bidRequest.f = null;
        bidRequest.g = null;
        bidRequest.j = null;
        this.a = bidRequest;
    }
}
