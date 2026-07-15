package org.prebid.mobile;

import java.util.EnumSet;
import org.prebid.mobile.api.data.AdFormat;
import org.prebid.mobile.api.exceptions.AdException;
import org.prebid.mobile.configuration.NativeAdUnitConfiguration;
import org.prebid.mobile.rendering.bidding.data.bid.Bid;
import org.prebid.mobile.rendering.bidding.data.bid.BidResponse;
import org.prebid.mobile.rendering.bidding.listeners.BidRequesterListener;
import org.prebid.mobile.rendering.networking.tracking.ServerConnection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class NativeAdUnit extends AdUnit {
    public final NativeAdUnitConfiguration g;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public enum CONTEXTSUBTYPE {
        GENERAL(10),
        ARTICAL(11),
        VIDEO(12),
        AUDIO(13),
        IMAGE(14),
        USER_GENERATED(15),
        GENERAL_SOCIAL(20),
        EMAIL(21),
        CHAT_IM(22),
        SELLING(30),
        APPLICATION_STORE(31),
        PRODUCT_REVIEW_SITES(32),
        CUSTOM(500);

        private int id;

        CONTEXTSUBTYPE(int i) {
            this.id = i;
        }

        public final int a() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public enum CONTEXT_TYPE {
        CONTENT_CENTRIC(1),
        SOCIAL_CENTRIC(2),
        PRODUCT(3),
        CUSTOM(500);

        private int id;

        CONTEXT_TYPE(int i) {
            this.id = i;
        }

        public final int a() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public enum PLACEMENTTYPE {
        CONTENT_FEED(1),
        CONTENT_ATOMIC_UNIT(2),
        OUTSIDE_CORE_CONTENT(3),
        RECOMMENDATION_WIDGET(4),
        CUSTOM(500);

        private int id;

        PLACEMENTTYPE(int i) {
            this.id = i;
        }

        public final int a() {
            return this.id;
        }
    }

    public NativeAdUnit(String str) {
        super(str, EnumSet.of(AdFormat.NATIVE));
        this.g = this.a.y;
    }

    @Override // org.prebid.mobile.AdUnit
    public final BidRequesterListener b(final a aVar) {
        return new BidRequesterListener() { // from class: org.prebid.mobile.NativeAdUnit.1
            @Override // org.prebid.mobile.rendering.bidding.listeners.BidRequesterListener
            public final void a(AdException adException) {
                NativeAdUnit.this.c = null;
                int i = Util.a;
                aVar.c(AdUnit.a(adException));
            }

            @Override // org.prebid.mobile.rendering.bidding.listeners.BidRequesterListener
            public final void b(BidResponse bidResponse) {
                NativeAdUnit.this.c = bidResponse;
                bidResponse.a();
                int i = Util.a;
                CacheManager.a(bidResponse.f);
                Bid bidB = bidResponse.b();
                if (bidB != null) {
                    ServerConnection.a(bidB.f, null);
                }
                aVar.c(ResultCode.SUCCESS);
            }
        };
    }

    public final void c(NativeAsset nativeAsset) {
        this.g.a.add(nativeAsset);
    }
}
