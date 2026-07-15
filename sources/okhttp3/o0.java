package okhttp3;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o0 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static p0 a(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return p0.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return p0.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return p0.TLS_1_3;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return p0.TLS_1_0;
            }
        } else if (str.equals("SSLv3")) {
            return p0.SSL_3_0;
        }
        com.google.gson.internal.b.n("Unexpected TLS version: ".concat(str));
        return null;
    }
}
