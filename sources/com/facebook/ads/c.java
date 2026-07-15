package com.facebook.ads;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements OnBackInvokedCallback {
    public final /* synthetic */ AudienceNetworkActivity a;

    public c(AudienceNetworkActivity audienceNetworkActivity) {
        this.a = audienceNetworkActivity;
    }

    public final void onBackInvoked() {
        this.a.onBackPressed();
    }
}
