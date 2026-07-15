package com.amazon.aps.bidder.adapter;

import android.content.Context;
import com.amazon.aps.ads.ApsAd;
import com.amazon.aps.ads.listeners.ApsAdListener;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface ApsBidderInterstitialAdAdapter {
    void fetchInterstitialAd(Context context, ApsAd apsAd, ApsAdListener apsAdListener);

    void showInterstitialAd(Context context, ApsAd apsAd, ApsAdListener apsAdListener);
}
