package com.google.android.exoplayer2;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class z {
    public static final HashSet a;
    public static String b;

    static {
        new StringBuilder(com.adyen.checkout.components.core.internal.data.model.i.a(57, Build.VERSION.RELEASE));
        a = new HashSet();
        b = "goog.exo.core";
    }

    public static synchronized void a() {
        if (a.add("goog.exo.ui")) {
            String str = b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2 + "goog.exo.ui".length());
            sb.append(str);
            sb.append(", goog.exo.ui");
            b = sb.toString();
        }
    }
}
