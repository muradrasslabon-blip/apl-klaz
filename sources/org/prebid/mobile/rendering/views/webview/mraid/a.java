package org.prebid.mobile.rendering.views.webview.mraid;

import org.prebid.mobile.LogUtil;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseJSInterface b;

    public /* synthetic */ a(BaseJSInterface baseJSInterface, int i) {
        this.a = i;
        this.b = baseJSInterface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        BaseJSInterface baseJSInterface = this.b;
        switch (i) {
            case 0:
                LogUtil.e(3, "BaseJSInterface", "MRAID OnReadyExpanded Fired");
                JsExecutor jsExecutor = baseJSInterface.d;
                jsExecutor.e("expanded");
                jsExecutor.d.c = "expanded";
                jsExecutor.c("mraid.onReadyExpanded();");
                break;
            default:
                baseJSInterface.d();
                break;
        }
    }
}
