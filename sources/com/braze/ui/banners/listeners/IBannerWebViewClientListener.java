package com.braze.ui.banners.listeners;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IBannerWebViewClientListener {
    void onCloseAction(Context context, String str, Bundle bundle);

    void onCustomEventAction(Context context, String str, Bundle bundle);

    void onOtherUrlAction(Context context, String str, Bundle bundle);
}
