package com.amazon.aps.ads.listeners;

import com.amazon.aps.ads.ApsAd;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface ApsAdListener {
    void onAdClicked(ApsAd apsAd);

    void onAdFailedToLoad(ApsAd apsAd);

    void onAdLoaded(ApsAd apsAd);

    void onImpressionFired(ApsAd apsAd);

    default void onAdClosed(ApsAd apsAd) {
    }

    default void onAdError(ApsAd apsAd) {
    }

    default void onAdOpen(ApsAd apsAd) {
    }

    default void onVideoCompleted(ApsAd apsAd) {
    }
}
