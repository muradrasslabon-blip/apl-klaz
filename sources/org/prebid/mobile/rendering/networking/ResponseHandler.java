package org.prebid.mobile.rendering.networking;

import org.prebid.mobile.rendering.networking.BaseNetworkTask;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface ResponseHandler extends BaseResponseHandler {
    void b(Exception exc);

    void c(BaseNetworkTask.GetUrlResult getUrlResult);

    void e(String str);
}
