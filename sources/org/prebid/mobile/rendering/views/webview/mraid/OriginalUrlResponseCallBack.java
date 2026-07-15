package org.prebid.mobile.rendering.views.webview.mraid;

import org.prebid.mobile.LogUtil;
import org.prebid.mobile.rendering.mraid.methods.network.RedirectUrlListener;
import org.prebid.mobile.rendering.networking.BaseNetworkTask;
import org.prebid.mobile.rendering.networking.ResponseHandler;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
class OriginalUrlResponseCallBack implements ResponseHandler {
    public RedirectUrlListener a;

    @Override // org.prebid.mobile.rendering.networking.ResponseHandler
    public final void b(Exception exc) {
        LogUtil.c("OriginalUrlResponseCallBack", "Failed with " + exc.getMessage());
        RedirectUrlListener redirectUrlListener = this.a;
        if (redirectUrlListener != null) {
            redirectUrlListener.b();
        }
    }

    @Override // org.prebid.mobile.rendering.networking.ResponseHandler
    public final void c(BaseNetworkTask.GetUrlResult getUrlResult) {
        RedirectUrlListener redirectUrlListener = this.a;
        if (getUrlResult != null) {
            if (redirectUrlListener != null) {
                redirectUrlListener.a(getUrlResult.e, getUrlResult.f);
            }
        } else {
            LogUtil.c("OriginalUrlResponseCallBack", "getOriginalURLCallback onResponse failed. Result is null");
            if (redirectUrlListener != null) {
                redirectUrlListener.b();
            }
        }
    }

    @Override // org.prebid.mobile.rendering.networking.ResponseHandler
    public final void e(String str) {
        LogUtil.c("OriginalUrlResponseCallBack", "Failed with ".concat(str));
        RedirectUrlListener redirectUrlListener = this.a;
        if (redirectUrlListener != null) {
            redirectUrlListener.b();
        }
    }
}
