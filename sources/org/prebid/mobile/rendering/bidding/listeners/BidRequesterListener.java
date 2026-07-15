package org.prebid.mobile.rendering.bidding.listeners;

import org.prebid.mobile.api.exceptions.AdException;
import org.prebid.mobile.rendering.bidding.data.bid.BidResponse;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface BidRequesterListener {
    void a(AdException adException);

    void b(BidResponse bidResponse);
}
