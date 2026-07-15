package org.prebid.mobile.rendering.views.webview.mraid;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.camera.camera2.pipe.g1;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.ref.WeakReference;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.models.internal.MraidVariableContainer;
import org.prebid.mobile.rendering.mraid.handler.FetchPropertiesHandler;
import org.prebid.mobile.rendering.utils.helpers.HandlerQueueManager;
import org.prebid.mobile.rendering.views.webview.WebViewBase;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class JsExecutor {
    public final HandlerQueueManager a;
    public final WebViewBase b;
    public final Handler c;
    public MraidVariableContainer d;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static class EvaluateScriptRunnable implements Runnable {
        public final WeakReference a;
        public final String b;

        public EvaluateScriptRunnable(String str, WebViewBase webViewBase) {
            this.a = new WeakReference(webViewBase);
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WebView webView = (WebView) this.a.get();
            if (webView == null) {
                LogUtil.c("EvaluateScriptRunnable", "Failed to evaluate script. WebView is null");
            } else {
                webView.loadUrl(this.b);
            }
        }
    }

    public JsExecutor(WebViewBase webViewBase, Handler handler, HandlerQueueManager handlerQueueManager) {
        this.b = webViewBase;
        this.a = handlerQueueManager;
        this.c = handler;
    }

    public final void a(String str) {
        WebViewBase webViewBase = this.b;
        LogUtil.e(3, "JsExecutor", "evaluateJavaScript: ".concat(str));
        try {
            this.c.post(new EvaluateScriptRunnable("javascript: if (window.mraid && (window.mraid.getState() != 'loading' ) && ( window.mraid.getState() != 'hidden') ) { " + str + " }", webViewBase));
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("evaluateJavaScript failed for script ");
            sb.append(str);
            org.bouncycastle.pqc.crypto.util.a.g("JsExecutor", sb, e);
        }
    }

    public final void b(String str, FetchPropertiesHandler fetchPropertiesHandler) {
        if (!this.b.n) {
            Message message = new Message();
            Bundle bundle = new Bundle();
            bundle.putString("method", str);
            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.VALUE, "");
            message.setData(bundle);
            fetchPropertiesHandler.dispatchMessage(message);
            return;
        }
        String strValueOf = String.valueOf(System.identityHashCode(fetchPropertiesHandler));
        this.a.a.put(strValueOf, fetchPropertiesHandler);
        if (strValueOf != null) {
            StringBuilder sbW = g1.w("jsBridge.javaScriptCallback('", strValueOf, "', '", str, "', (function() { var retVal = mraid.");
            sbW.append(str);
            sbW.append("(); if (typeof retVal === 'object') { retVal = JSON.stringify(retVal); } return retVal; })())");
            a(sbW.toString());
        }
    }

    public final void c(String str) {
        try {
            this.c.post(new EvaluateScriptRunnable("javascript: if (window.mraid  ) { " + str + " }", this.b));
        } catch (Exception e) {
            org.bouncycastle.pqc.crypto.util.a.g("JsExecutor", new StringBuilder("evaluateMraidScript failed: "), e);
        }
    }

    public final void d(boolean z) {
        Boolean bool = this.d.e;
        if (bool == null || bool.booleanValue() != z) {
            this.d.e = Boolean.valueOf(z);
            a(String.format("mraid.onViewableChange(%1$b);", Boolean.valueOf(z)));
        }
    }

    public final void e(String str) {
        if (TextUtils.equals(str, this.d.c)) {
            return;
        }
        this.d.c = str;
        c(String.format("mraid.onStateChange('%1$s');", str));
    }
}
