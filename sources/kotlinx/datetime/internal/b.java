package kotlinx.datetime.internal;

import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static final int[] a = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    public static final boolean a(char c) {
        return '0' <= c && c < ':';
    }

    public static final String b(int i, String str) {
        int iG;
        if (str.length() >= i + 12) {
            int i2 = 0;
            if (x.z("+-", str.charAt(0)) && (iG = x.G(str, '-', 1, 4)) >= 12) {
                while (true) {
                    int i3 = i2 + 1;
                    if (str.charAt(i3) != '0') {
                        break;
                    }
                    i2 = i3;
                }
                if (iG - i2 < 12) {
                    return x.T(1, iG - 10, str).toString();
                }
            }
        }
        return str;
    }
}
