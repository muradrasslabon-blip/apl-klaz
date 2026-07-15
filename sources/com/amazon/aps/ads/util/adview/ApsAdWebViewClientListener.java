package com.amazon.aps.ads.util.adview;

import android.content.Context;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface ApsAdWebViewClientListener {
    Context getAdViewContext();

    boolean isTwoPartExpand();

    void onAdLeftApplication();

    void onCrash(WebView webView, StringBuilder sb, String str);

    void onLoadError();

    void onPageFinished(String str, WebView webView);

    void onPageLoaded();
}
