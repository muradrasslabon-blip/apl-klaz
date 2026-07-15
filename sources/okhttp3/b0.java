package okhttp3;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 {
    public static c0 a(String str) throws IOException {
        c0 c0Var = c0.HTTP_1_0;
        if (str.equals(c0Var.protocol)) {
            return c0Var;
        }
        c0 c0Var2 = c0.HTTP_1_1;
        if (str.equals(c0Var2.protocol)) {
            return c0Var2;
        }
        c0 c0Var3 = c0.H2_PRIOR_KNOWLEDGE;
        if (str.equals(c0Var3.protocol)) {
            return c0Var3;
        }
        c0 c0Var4 = c0.HTTP_2;
        if (str.equals(c0Var4.protocol)) {
            return c0Var4;
        }
        c0 c0Var5 = c0.SPDY_3;
        if (str.equals(c0Var5.protocol)) {
            return c0Var5;
        }
        c0 c0Var6 = c0.QUIC;
        if (str.equals(c0Var6.protocol)) {
            return c0Var6;
        }
        c0 c0Var7 = c0.HTTP_3;
        if (kotlin.text.w.x(str, c0Var7.protocol, false)) {
            return c0Var7;
        }
        okhttp3.internal.f.i("Unexpected protocol: ".concat(str));
        return null;
    }
}
