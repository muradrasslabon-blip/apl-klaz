package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements l {
    @Override // okhttp3.internal.platform.android.l
    public final boolean a(SSLSocket sSLSocket) {
        return k.b && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // okhttp3.internal.platform.android.l
    public final n c(SSLSocket sSLSocket) {
        return new k();
    }
}
