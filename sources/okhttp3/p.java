package okhttp3;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements b, q0 {
    public static final p a = new p();
    public static final p b = new p();

    public static final l a(p pVar, String str) {
        l lVar = new l(str);
        l.d.put(str, lVar);
        return lVar;
    }

    public static final void b(List list, StringBuilder sb) {
        kotlin.ranges.d dVarQ = io.ktor.util.r.q(2, io.ktor.util.r.r(0, list.size()));
        int i = dVarQ.a;
        int i2 = dVarQ.b;
        int i3 = dVarQ.c;
        if ((i3 <= 0 || i > i2) && (i3 >= 0 || i2 > i)) {
            return;
        }
        while (true) {
            String str = (String) list.get(i);
            String str2 = (String) list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (i == i2) {
                return;
            } else {
                i += i3;
            }
        }
    }

    public synchronized l c(String str) {
        l lVar;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = l.d;
            lVar = (l) linkedHashMap.get(str);
            if (lVar == null) {
                lVar = (l) linkedHashMap.get(kotlin.text.w.x(str, "TLS_", false) ? "SSL_".concat(str.substring(4)) : kotlin.text.w.x(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str);
                if (lVar == null) {
                    lVar = new l(str);
                }
                linkedHashMap.put(str, lVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return lVar;
    }

    @Override // okhttp3.b
    public d0 e(n0 n0Var, j0 j0Var) {
        return null;
    }
}
