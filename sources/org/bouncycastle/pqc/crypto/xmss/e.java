package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static final Map c;
    public final int a;
    public final String b;

    static {
        HashMap map = new HashMap();
        map.put(a("SHA-256", 32, 16, 67, 10), new e(1, "XMSS_SHA2_10_256"));
        map.put(a("SHA-256", 32, 16, 67, 16), new e(2, "XMSS_SHA2_16_256"));
        map.put(a("SHA-256", 32, 16, 67, 20), new e(3, "XMSS_SHA2_20_256"));
        map.put(a("SHA-512", 64, 16, 131, 10), new e(4, "XMSS_SHA2_10_512"));
        map.put(a("SHA-512", 64, 16, 131, 16), new e(5, "XMSS_SHA2_16_512"));
        map.put(a("SHA-512", 64, 16, 131, 20), new e(6, "XMSS_SHA2_20_512"));
        map.put(a("SHAKE128", 32, 16, 67, 10), new e(7, "XMSS_SHAKE_10_256"));
        map.put(a("SHAKE128", 32, 16, 67, 16), new e(8, "XMSS_SHAKE_16_256"));
        map.put(a("SHAKE128", 32, 16, 67, 20), new e(9, "XMSS_SHAKE_20_256"));
        map.put(a("SHAKE256", 64, 16, 131, 10), new e(10, "XMSS_SHAKE_10_512"));
        map.put(a("SHAKE256", 64, 16, 131, 16), new e(11, "XMSS_SHAKE_16_512"));
        map.put(a("SHAKE256", 64, 16, 131, 20), new e(12, "XMSS_SHAKE_20_512"));
        c = Collections.unmodifiableMap(map);
    }

    public e(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public static String a(String str, int i, int i2, int i3, int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(i);
        sb.append("-");
        sb.append(i2);
        return com.google.android.exoplayer2.metadata.icy.b.n(sb, i3, "-", i4, "-");
    }

    public final String toString() {
        return this.b;
    }
}
