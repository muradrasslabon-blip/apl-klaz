package tnFwLsIKi;

import android.content.Context;
import android.net.ConnectivityManager;
import com.lexisnexisrisk.threatmetrix.YBvUkc;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LwvVLq implements LvLqWi {
    public static int FMP = 5718;
    public static int hIN = 3285;
    static String nEGGuJ;
    protected boolean JNplrA = false;

    static {
        QfI(false);
    }

    public static void QfI(boolean z) {
        nEGGuJ = YBvUkc.xXYjpf("\u0018µ0\u001bö©»Óuk²$", 263);
    }

    public ConnectivityManager JYdpAe(Context context) {
        int i;
        int i2;
        String str = nEGGuJ;
        if ((FMP ^ 5718) != 0) {
            do {
                i = FMP;
                i2 = i + 39;
                if (i2 != 87) {
                    if (i2 == 156) {
                        FMP = (i >> 99) * 70;
                    }
                }
                while (true) {
                    FMP = (FMP ^ 3033) * 16;
                }
            } while (i2 != 243);
            FMP = i + i + i;
        }
        Object systemService = context.getSystemService(str.intern());
        if (FMP > 5717) {
            if (systemService instanceof ConnectivityManager) {
                return (ConnectivityManager) systemService;
            }
            return null;
        }
        while (FMP + 13 != 41) {
        }
        while (true) {
            FMP = (FMP ^ 3230) * 496;
        }
    }
}
