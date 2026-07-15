package io.ktor.client.plugins;

import androidx.camera.camera2.pipe.g1;
import com.amazon.device.ads.DtbDeviceDataRetriever;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpRequestTimeoutException extends IOException implements kotlinx.coroutines.t {
    public final String a;
    public final Long b;

    public HttpRequestTimeoutException(String str, Long l, Throwable th) {
        str.getClass();
        StringBuilder sb = new StringBuilder("Request timeout has expired [url=");
        sb.append(str);
        sb.append(", request_timeout=");
        super(g1.t(sb, l == null ? DtbDeviceDataRetriever.ORIENTATION_UNKNOWN : l, " ms]"), th);
        this.a = str;
        this.b = l;
    }

    @Override // kotlinx.coroutines.t
    public final Throwable a() {
        return new HttpRequestTimeoutException(this.a, this.b, getCause());
    }
}
