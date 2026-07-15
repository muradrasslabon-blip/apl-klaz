package ebk.ui.bundle_stripe_payment.compose;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.jvm.functions.Function0;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends WebViewClient {
    public final /* synthetic */ String a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;

    public b(String str, Function0 function0, String str2, Function0 function02, Function0 function03) {
        this.a = str;
        this.b = function0;
        this.c = str2;
        this.d = function02;
        this.e = function03;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.e.invoke();
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string;
        Uri url;
        if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (string = url.toString()) == null) {
            string = "";
        }
        String str = this.a;
        if (str.length() > 0 && x.y(string, str, true)) {
            this.b.invoke();
            return true;
        }
        String str2 = this.c;
        if (str2.length() <= 0 || !x.y(string, str2, true)) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        this.d.invoke();
        return true;
    }
}
