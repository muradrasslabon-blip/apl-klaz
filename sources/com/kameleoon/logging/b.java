package com.kameleoon.logging;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static d a = d.WARNING;

    public static boolean a(d dVar) {
        return dVar.a() <= a.a() && dVar != d.NONE;
    }

    public static void b(c cVar) {
        d dVar = d.DEBUG;
        if (a(dVar)) {
            j(dVar, cVar.getMessage());
        }
    }

    public static void c(String str) {
        d dVar = d.DEBUG;
        if (a(dVar)) {
            j(dVar, str);
        }
    }

    public static void d(String str, Object... objArr) {
        h(d.DEBUG, str, objArr);
    }

    public static void e(String str) {
        d dVar = d.ERROR;
        if (a(dVar)) {
            j(dVar, str);
        }
    }

    public static void f(String str, Object... objArr) {
        h(d.ERROR, str, objArr);
    }

    public static void g(String str, Object... objArr) {
        h(d.INFO, str, objArr);
    }

    public static void h(d dVar, String str, Object... objArr) {
        if (a(dVar)) {
            j(dVar, String.format(str, objArr));
        }
    }

    public static void i(String str, Object... objArr) {
        h(d.WARNING, str, objArr);
    }

    public static void j(d dVar, String str) {
        String str2 = "Kameleoon [" + dVar + "]: " + str;
        int i = a.a[dVar.ordinal()];
        if (i == 1) {
            Log.e("Kameleoon SDK", str2);
        } else {
            if (i != 2) {
                return;
            }
            Log.w("Kameleoon SDK", str2);
        }
    }
}
