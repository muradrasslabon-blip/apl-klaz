package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements l {
    @Override // okhttp3.internal.platform.android.l
    public final boolean a(SSLSocket sSLSocket) {
        boolean z = h.b;
        return false;
    }

    @Override // okhttp3.internal.platform.android.l
    public final n c(SSLSocket sSLSocket) {
        return new h();
    }
}
