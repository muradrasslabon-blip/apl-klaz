package com.google.android.ads.mediationtestsuite.utils;

import android.content.Context;
import com.google.android.ads.mediationtestsuite.dataobjects.AdManagerProductTheme;
import com.google.android.ads.mediationtestsuite.dataobjects.AdMobProductTheme;
import com.google.android.ads.mediationtestsuite.dataobjects.ProductTheme;
import com.google.android.gms.ads.AdRequest;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static final String f = UUID.randomUUID().toString();
    public static q g;
    public String a;
    public boolean b;
    public String c;
    public ProductTheme d;
    public boolean e;

    public static ProductTheme a() {
        q qVarD = d();
        if (qVarD.d == null) {
            if (qVarD.b) {
                qVarD.d = new AdManagerProductTheme();
            } else {
                qVarD.d = new AdMobProductTheme();
            }
        }
        return qVarD.d;
    }

    public static boolean b(Context context) {
        if (context.getSharedPreferences("com.google.android.gms.ads.SHARED_PREFS", 0).getBoolean("com.google.android.gms.ads.TEST_DEVICE", false)) {
            return true;
        }
        d().getClass();
        return new AdRequest.Builder().build().isTestDevice(context);
    }

    public static q d() {
        if (g == null) {
            g = new q();
        }
        return g;
    }

    public final boolean c() {
        String str = this.c;
        return str != null && str.contains("unity");
    }
}
