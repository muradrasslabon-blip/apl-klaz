package com.google.androidbrowserhelper.trusted;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.compose.runtime.internal.k;
import ebk.ui.payment.kyc.KYCWebPhoneVerificationActivity;
import ebk.ui.payment.payment_features.web_paypal.WebPayPalActivity;
import kotlin.reflect.i;
import kotlin.text.w;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends WebViewClient {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public void a(Uri uri) {
        Uri uri2 = ((WebViewFallbackActivity) this.b).a;
        if ("data".equals(uri.getScheme())) {
            return;
        }
        if (uri.getScheme().equalsIgnoreCase(uri2.getScheme()) && uri.getHost().equalsIgnoreCase(uri2.getHost()) && uri.getPort() == uri2.getPort()) {
            return;
        }
        int i = WebViewFallbackActivity.d;
        throw null;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 2:
                super.onPageFinished(webView, str);
                ebk.ui.payment.kyc.e eVar = KYCWebPhoneVerificationActivity.q;
                RelativeLayout relativeLayout = (RelativeLayout) ((KYCWebPhoneVerificationActivity) obj).B().c.b;
                relativeLayout.getClass();
                relativeLayout.setVisibility(8);
                break;
            case 3:
                super.onPageFinished(webView, str);
                ebk.ui.payment.payment_features.web_paypal.a aVar = WebPayPalActivity.q;
                RelativeLayout relativeLayout2 = (RelativeLayout) ((WebPayPalActivity) obj).B().b.b;
                relativeLayout2.getClass();
                relativeLayout2.setVisibility(8);
                break;
            default:
                super.onPageFinished(webView, str);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                viewGroup.removeView(webView);
                webView.destroy();
                WebViewFallbackActivity webViewFallbackActivity = (WebViewFallbackActivity) obj;
                WebView webView2 = new WebView(webView.getContext());
                webViewFallbackActivity.c = webView2;
                webView2.setWebViewClient(this);
                WebSettings settings = webViewFallbackActivity.c.getSettings();
                settings.setJavaScriptEnabled(true);
                settings.setDomStorageEnabled(true);
                settings.setDatabaseEnabled(true);
                viewGroup.addView(webViewFallbackActivity.c);
                Toast.makeText(webView.getContext(), "Recovering from crash", 1).show();
                webViewFallbackActivity.c.loadUrl(webViewFallbackActivity.a.toString());
                return true;
            case 1:
                Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
                com.iab.omid.library.amazon.publisher.e eVar = (com.iab.omid.library.amazon.publisher.e) obj;
                if (eVar.j() == webView) {
                    Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                    eVar.d = new k(null);
                }
                webView.destroy();
                return true;
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        String string;
        Uri url2;
        String string2;
        int i = this.a;
        String str = "";
        Object obj = this.b;
        switch (i) {
            case 0:
                a(webResourceRequest.getUrl());
                break;
            case 2:
                KYCWebPhoneVerificationActivity kYCWebPhoneVerificationActivity = (KYCWebPhoneVerificationActivity) obj;
                if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null && (string = url.toString()) != null) {
                    str = string;
                }
                if (w.x(str, "https://onlinebetaalplatform.nl/", true) && x.y(str, "kleinanzeigen", true) && w.r(str, "/erledigt", true)) {
                    ebk.ui.payment.kyc.e eVar = KYCWebPhoneVerificationActivity.q;
                    kYCWebPhoneVerificationActivity.setResult(-1);
                    kYCWebPhoneVerificationActivity.finish();
                } else if (!w.x(str, "https://onlinebetaalplatform.nl/", true) || !x.y(str, "kleinanzeigen", true)) {
                    if (w.x(str, "https://onlinepaymentplatform.com/", true) && x.y(str, "kleinanzeigen", true)) {
                        ebk.ui.payment.kyc.e eVar2 = KYCWebPhoneVerificationActivity.q;
                        kYCWebPhoneVerificationActivity.setResult(0);
                        kYCWebPhoneVerificationActivity.finish();
                    } else {
                        ebk.ui.payment.kyc.e eVar3 = KYCWebPhoneVerificationActivity.q;
                        kYCWebPhoneVerificationActivity.setResult(-1);
                        kYCWebPhoneVerificationActivity.finish();
                    }
                }
                break;
            case 3:
                WebPayPalActivity webPayPalActivity = (WebPayPalActivity) obj;
                if (webResourceRequest != null && (url2 = webResourceRequest.getUrl()) != null && (string2 = url2.toString()) != null) {
                    str = string2;
                }
                ebk.ui.payment.payment_features.web_paypal.a aVar = WebPayPalActivity.q;
                Intent intent = webPayPalActivity.getIntent();
                intent.getClass();
                aVar.getClass();
                io.ktor.client.plugins.api.c cVar = WebPayPalActivity.s;
                i[] iVarArr = ebk.ui.payment.payment_features.web_paypal.a.a;
                if (((String) cVar.v(intent, iVarArr[1])).length() > 0) {
                    Intent intent2 = webPayPalActivity.getIntent();
                    intent2.getClass();
                    if (x.y(str, (String) cVar.v(intent2, iVarArr[1]), true)) {
                        webPayPalActivity.setResult(-1);
                        webPayPalActivity.finish();
                    }
                }
                Intent intent3 = webPayPalActivity.getIntent();
                intent3.getClass();
                io.ktor.client.plugins.api.c cVar2 = WebPayPalActivity.t;
                if (((String) cVar2.v(intent3, iVarArr[2])).length() > 0) {
                    Intent intent4 = webPayPalActivity.getIntent();
                    intent4.getClass();
                    if (x.y(str, (String) cVar2.v(intent4, iVarArr[2]), true)) {
                        webPayPalActivity.setResult(0);
                        webPayPalActivity.finish();
                    }
                }
                break;
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        switch (this.a) {
            case 0:
                a(Uri.parse(str));
                return false;
            default:
                return super.shouldOverrideUrlLoading(webView, str);
        }
    }
}
