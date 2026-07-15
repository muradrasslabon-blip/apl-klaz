package org.prebid.mobile.rendering.views.webview;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import androidx.compose.material.c;
import com.amazon.device.ads.DtbConstants;
import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.interstitial.AdBaseDialog;
import org.prebid.mobile.rendering.models.CreativeVisibilityTracker;
import org.prebid.mobile.rendering.models.HTMLCreative;
import org.prebid.mobile.rendering.models.internal.MraidVariableContainer;
import org.prebid.mobile.rendering.mraid.methods.MraidScreenMetrics;
import org.prebid.mobile.rendering.sdk.JSLibraryManager;
import org.prebid.mobile.rendering.utils.broadcast.MraidOrientationBroadcastReceiver;
import org.prebid.mobile.rendering.utils.helpers.MraidUtils;
import org.prebid.mobile.rendering.views.webview.AdWebViewClient;
import org.prebid.mobile.rendering.views.webview.mraid.BaseJSInterface;
import org.prebid.mobile.rendering.views.webview.mraid.JsExecutor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class WebViewBase extends AdWebView implements AdWebViewClient.AdAssetsLoadedListener {
    public PrebidWebViewBase f;
    public String g;
    public PrebidWebViewBase h;
    public BaseJSInterface i;
    public String j;
    public AdBaseDialog k;
    public boolean l;
    public boolean m;
    public boolean n;
    public String o;

    public WebViewBase(Context context, String str, int i, int i2, PrebidWebViewBase prebidWebViewBase, PrebidWebViewBase prebidWebViewBase2) {
        super(context);
        this.m = false;
        this.c = i;
        this.d = i2;
        this.j = str;
        this.h = prebidWebViewBase;
        this.f = prebidWebViewBase2;
        setScrollBarStyle(0);
        setFocusable(true);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        c();
    }

    public final void d() {
        if (this.n) {
            BaseJSInterface mRAIDInterface = getMRAIDInterface();
            MraidScreenMetrics mraidScreenMetrics = mRAIDInterface.i;
            JsExecutor jsExecutor = mRAIDInterface.d;
            WebViewBase webViewBase = mRAIDInterface.c;
            if (webViewBase != null && mraidScreenMetrics.k == null) {
                Rect rect = new Rect();
                webViewBase.getGlobalVisibleRect(rect);
                mraidScreenMetrics.k = rect;
                if (webViewBase.n) {
                    MraidOrientationBroadcastReceiver mraidOrientationBroadcastReceiver = mRAIDInterface.m;
                    Context context = mRAIDInterface.b;
                    mraidOrientationBroadcastReceiver.getClass();
                    if (context != null) {
                        LogUtil.e(3, "OrientationBroadcastReceiver", "register");
                        Context applicationContext = context.getApplicationContext();
                        mraidOrientationBroadcastReceiver.a = applicationContext;
                        if (applicationContext != null) {
                            applicationContext.registerReceiver(mraidOrientationBroadcastReceiver, new IntentFilter("android.intent.action.CONFIGURATION_CHANGED"));
                        }
                    }
                }
                jsExecutor.c(MraidVariableContainer.f);
                jsExecutor.e("default");
                jsExecutor.d.c = "default";
                jsExecutor.c("mraid.onReady();");
            }
        }
        PrebidWebViewBase prebidWebViewBase = this.h;
        if (prebidWebViewBase != null) {
            prebidWebViewBase.b(this);
        }
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        super.destroy();
        this.i.a();
    }

    public final void e() {
        setVisibility(4);
        if (MraidVariableContainer.f == null) {
            String[] strArr = {"sms", "tel", "calendar", "storePicture", "inlineVideo", "location", "vpaid"};
            int[] iArr = {1, 2, 4, 8, 16, 32, 64};
            StringBuilder sb = new StringBuilder("mraid.allSupports = {");
            for (int i = 0; i < 7; i++) {
                sb.append(strArr[i]);
                sb.append(":");
                sb.append(iArr[i] == 0 ? "false" : Boolean.valueOf(MraidUtils.a(strArr[i])));
                if (i < 6) {
                    sb.append(",");
                }
            }
            sb.append("};");
            LogUtil.e(3, "MraidVariableContainer", "Supported features: ".concat(sb.toString()));
            MraidVariableContainer.f = sb.toString();
        }
        setMraidAdAssetsLoadListener(this, JSLibraryManager.b(getContext()).a);
        String str = this.j;
        String initialScaleValue = getInitialScaleValue();
        this.j = c.i("<html><head>", (initialScaleValue == null || initialScaleValue.isEmpty()) ? "<meta name='viewport' content='width=device-width' />" : s.s("<meta name='viewport' content='width=device-width, initial-scale=", initialScaleValue, ", minimum-scale=0.01' />"), "<body><style type='text/css'>html,body {margin: 0;padding: 0;width: 100%;height: 100%;}html {display: table;}body {display: table-cell;vertical-align: middle;text-align: center;}</style>", str, "</body></html>");
        setOnTouchListener(new View.OnTouchListener() { // from class: org.prebid.mobile.rendering.views.webview.WebViewBase.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                WebViewBase.this.setIsClicked(true);
                return motionEvent.getAction() == 2;
            }
        });
        loadDataWithBaseURL(b0.d(this.e, "/", new StringBuilder(DtbConstants.HTTPS)), this.j, "text/html", "utf-8", null);
    }

    public int getAdHeight() {
        return this.d;
    }

    public int getAdWidth() {
        return this.c;
    }

    public AdBaseDialog getDialog() {
        return this.k;
    }

    public String getJSName() {
        return this.g;
    }

    public BaseJSInterface getMRAIDInterface() {
        return this.i;
    }

    public MraidEventsManager$MraidListener getMraidListener() {
        return this.f;
    }

    public ViewGroup getParentContainer() {
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    public PreloadManager$PreloadedListener getPreloadedListener() {
        return this.h;
    }

    public String getTargetUrl() {
        return this.o;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.n) {
            getMRAIDInterface().g(null);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        HTMLCreative hTMLCreative = this.f.f;
        if (hTMLCreative != null) {
            CreativeVisibilityTracker creativeVisibilityTracker = hTMLCreative.h;
            if (creativeVisibilityTracker == null) {
                LogUtil.e(3, "AbstractCreative", "handleAdWebViewWindowFocusChange(): Failed. CreativeVisibilityTracker is null.");
            } else if (!z) {
                creativeVisibilityTracker.c();
            } else {
                creativeVisibilityTracker.i = false;
                creativeVisibilityTracker.a();
            }
        }
    }

    public void setAdHeight(int i) {
        this.d = i;
    }

    public void setAdWidth(int i) {
        this.c = i;
    }

    public void setBaseJSInterface(BaseJSInterface baseJSInterface) {
        this.i = baseJSInterface;
    }

    public void setDialog(AdBaseDialog adBaseDialog) {
        this.k = adBaseDialog;
    }

    public void setIsClicked(boolean z) {
        this.m = z;
    }

    public void setJSName(String str) {
        this.g = str;
    }

    public void setTargetUrl(String str) {
        this.o = str;
    }
}
