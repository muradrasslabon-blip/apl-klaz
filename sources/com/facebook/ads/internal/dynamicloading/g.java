package com.facebook.ads.internal.dynamicloading;

import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements Runnable {
    public final /* synthetic */ AdListener a;
    public final /* synthetic */ Ad b;

    public g(AdListener adListener, Ad ad) {
        this.a = adListener;
        this.b = ad;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onError(this.b, new AdError(-1, "Can't load Audience Network Dex. Please, check that audience_network folder is inside of assets folder."));
    }
}
