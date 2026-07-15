package org.prebid.mobile.rendering.views.browser;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.utils.url.UrlHandler;
import org.prebid.mobile.rendering.utils.url.action.DeepLinkAction;
import org.prebid.mobile.rendering.utils.url.action.DeepLinkPlusAction;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
class AdBrowserActivityWebViewClient extends WebViewClient {
    public static final /* synthetic */ int c = 0;
    public AdBrowserActivity a;
    public boolean b;

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        final BrowserControls browserControls;
        AdBrowserActivity adBrowserActivity = this.a;
        if (adBrowserActivity != null && (browserControls = adBrowserActivity.c) != null) {
            browserControls.h.post(new Runnable() { // from class: org.prebid.mobile.rendering.views.browser.a
                @Override // java.lang.Runnable
                public final void run() {
                    BrowserControls browserControls2 = browserControls;
                    BrowserControlsEventsListener browserControlsEventsListener = browserControls2.i;
                    if (browserControlsEventsListener == null) {
                        LogUtil.c("BrowserControls", "updateNavigationButtonsState: Unable to update state. browserControlsEventsListener is null");
                        return;
                    }
                    WebView webView2 = AdBrowserActivity.this.a;
                    boolean zCanGoBack = webView2 != null ? webView2.canGoBack() : false;
                    Button button = browserControls2.b;
                    if (zCanGoBack) {
                        button.setBackgroundResource(2131232533);
                    } else {
                        button.setBackgroundResource(2131232534);
                    }
                    WebView webView3 = AdBrowserActivity.this.a;
                    boolean zCanGoForward = webView3 != null ? webView3.canGoForward() : false;
                    Button button2 = browserControls2.c;
                    if (zCanGoForward) {
                        button2.setBackgroundResource(2131232537);
                    } else {
                        button2.setBackgroundResource(2131232538);
                    }
                }
            });
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        UrlHandler.Builder builder = new UrlHandler.Builder();
        builder.a.add(new DeepLinkPlusAction());
        builder.a.add(new DeepLinkAction());
        UrlHandler urlHandler = new UrlHandler(builder.a, new UrlHandler.UrlHandlerResultListener() { // from class: org.prebid.mobile.rendering.views.browser.AdBrowserActivityWebViewClient.1
            @Override // org.prebid.mobile.rendering.utils.url.UrlHandler.UrlHandlerResultListener
            public final void a() {
                AdBrowserActivityWebViewClient adBrowserActivityWebViewClient = AdBrowserActivityWebViewClient.this;
                adBrowserActivityWebViewClient.b = false;
                AdBrowserActivity adBrowserActivity = adBrowserActivityWebViewClient.a;
                if (adBrowserActivity != null) {
                    adBrowserActivity.finish();
                }
            }

            @Override // org.prebid.mobile.rendering.utils.url.UrlHandler.UrlHandlerResultListener
            public final void b(String str2) {
                int i = AdBrowserActivityWebViewClient.c;
                LogUtil.e(3, "AdBrowserActivityWebViewClient", "Failed to handleUrl: " + str2);
                AdBrowserActivityWebViewClient.this.b = false;
            }
        });
        if (this.b) {
            return false;
        }
        this.b = true;
        return urlHandler.a(webView.getContext(), str, null);
    }
}
