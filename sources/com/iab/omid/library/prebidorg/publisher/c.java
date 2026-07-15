package com.iab.omid.library.prebidorg.publisher;

import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.compose.runtime.internal.k;
import com.iab.omid.library.amazon.publisher.d;
import com.iab.omid.library.prebidorg.adsession.h;
import com.iab.omid.library.prebidorg.adsession.i;
import com.iab.omid.library.prebidorg.internal.f;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends com.iab.omid.library.amazon.publisher.b {
    public WebView g;
    public Long h = null;
    public final Map i;
    public final String j;

    public c(String str, Map map) {
        this.i = map;
        this.j = str;
    }

    @Override // com.iab.omid.library.amazon.publisher.b
    public final void c(i iVar, com.google.firebase.crashlytics.internal.persistence.c cVar) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap((HashMap) cVar.f);
        for (String str : mapUnmodifiableMap.keySet()) {
            h hVar = (h) mapUnmodifiableMap.get(str);
            hVar.getClass();
            JSONObject jSONObject2 = new JSONObject();
            com.iab.omid.library.prebidorg.utils.b.b(jSONObject2, "vendorKey", hVar.a);
            com.iab.omid.library.prebidorg.utils.b.b(jSONObject2, "resourceUrl", hVar.b.toString());
            com.iab.omid.library.prebidorg.utils.b.b(jSONObject2, "verificationParameters", hVar.c);
            com.iab.omid.library.prebidorg.utils.b.b(jSONObject, str, jSONObject2);
        }
        d(iVar, cVar, jSONObject);
    }

    @Override // com.iab.omid.library.amazon.publisher.b
    public final void i() {
        super.i();
        new Handler().postDelayed(new d(this), Math.max(4000 - (this.h == null ? 4000L : (System.nanoTime() - this.h.longValue()) / 1000000), 2000L));
        this.g = null;
    }

    @Override // com.iab.omid.library.amazon.publisher.b
    public final void k() {
        WebView webView = new WebView(f.b.a);
        this.g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.g.getSettings().setAllowContentAccess(false);
        this.c = new k(this.g);
        WebView webView2 = this.g;
        if (webView2 != null) {
            String str = this.j;
            if (!TextUtils.isEmpty(str)) {
                webView2.loadUrl("javascript: " + str);
            }
        }
        Map map = this.i;
        for (String str2 : map.keySet()) {
            String externalForm = ((h) map.get(str2)).b.toExternalForm();
            WebView webView3 = this.g;
            if (externalForm != null && !TextUtils.isEmpty(str2)) {
                String strReplace = "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", externalForm).replace("%INJECTION_ID%", str2);
                if (webView3 != null && !TextUtils.isEmpty(strReplace)) {
                    webView3.loadUrl("javascript: " + strReplace);
                }
            }
        }
        this.h = Long.valueOf(System.nanoTime());
    }
}
