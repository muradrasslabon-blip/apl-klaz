package org.prebid.mobile.rendering.mraid.methods;

import android.view.View;
import org.prebid.mobile.rendering.models.internal.MraidEvent;
import org.prebid.mobile.rendering.views.webview.WebViewBase;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterstitialManagerMraidDelegate {
    void a(View view);

    void b(WebViewBase webViewBase, MraidEvent mraidEvent);

    void c(WebViewBase webViewBase);

    boolean d();

    void e();
}
