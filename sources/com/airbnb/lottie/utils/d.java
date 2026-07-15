package com.airbnb.lottie.utils;

import android.util.Log;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final c a = new c();

    public static void a() {
        a.getClass();
        com.airbnb.lottie.a aVar = com.airbnb.lottie.d.a;
    }

    public static void b(String str) {
        a.getClass();
        HashSet hashSet = c.a;
        if (hashSet.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, null);
        hashSet.add(str);
    }

    public static void c(String str, Throwable th) {
        a.getClass();
        HashSet hashSet = c.a;
        if (hashSet.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        hashSet.add(str);
    }
}
