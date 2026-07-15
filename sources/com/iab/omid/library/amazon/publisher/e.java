package com.iab.omid.library.amazon.publisher;

import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.compose.runtime.internal.k;
import androidx.transition.l0;
import com.google.androidbrowserhelper.trusted.g;
import com.iab.omid.library.amazon.adsession.m;
import com.iab.omid.library.amazon.internal.h;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends b {
    public WebView g;
    public Long h;
    public final Map i;

    public e(String str, Map map) {
        super(str);
        this.h = null;
        this.i = map;
    }

    @Override // com.iab.omid.library.amazon.publisher.b
    public final void a(m mVar, com.iab.omid.library.amazon.adsession.d dVar) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap(dVar.d);
        Iterator it = mapUnmodifiableMap.keySet().iterator();
        if (!it.hasNext()) {
            b(mVar, dVar, jSONObject);
        } else {
            mapUnmodifiableMap.get((String) it.next()).getClass();
            l0.o();
        }
    }

    @Override // com.iab.omid.library.amazon.publisher.b
    public final void i() {
        super.i();
        new Handler().postDelayed(new d(this), Math.max(4000 - (this.h == null ? 4000L : (System.nanoTime() - this.h.longValue()) / 1000000), 2000L));
        this.g = null;
    }

    @Override // com.iab.omid.library.amazon.publisher.b
    public final void k() {
        WebView webView = new WebView(h.b.a);
        this.g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.g.getSettings().setAllowContentAccess(false);
        this.g.getSettings().setAllowFileAccess(false);
        this.g.setWebViewClient(new g(this, 1));
        this.d = new k(this.g);
        WebView webView2 = this.g;
        if (webView2 != null && !TextUtils.isEmpty(null)) {
            try {
                webView2.evaluateJavascript(null, null);
            } catch (IllegalStateException unused) {
                webView2.loadUrl("javascript: null");
            }
        }
        Map map = this.i;
        Iterator it = map.keySet().iterator();
        if (!it.hasNext()) {
            this.h = Long.valueOf(System.nanoTime());
        } else {
            map.get((String) it.next()).getClass();
            l0.o();
        }
    }
}
