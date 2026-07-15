package com.microsoft.clarity.utils;

import android.util.Log;
import androidx.camera.camera2.adapter.b0;
import kotlin.text.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g {
    public static com.microsoft.clarity.models.j a = com.microsoft.clarity.models.j.None;

    public static String a(String str) {
        String string = "";
        StringBuilder sb = new StringBuilder();
        try {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[5];
            StringBuilder sb2 = new StringBuilder("[");
            String fileName = stackTraceElement.getFileName();
            fileName.getClass();
            sb2.append(w.v(w.v(fileName, ".kt", "", false), ".java", "", false));
            sb2.append("::");
            sb2.append(stackTraceElement.getMethodName());
            sb2.append("] ");
            string = sb2.toString();
        } catch (Exception unused) {
        }
        return b0.d(string, str, sb);
    }

    public static void b(String str) {
        if (f(com.microsoft.clarity.models.j.Debug)) {
            a(str);
        }
    }

    public static final void c(String str) {
        if (f(com.microsoft.clarity.models.j.Error)) {
            Log.e("Clarity", a(str));
        }
    }

    public static void d(String str) {
        if (f(com.microsoft.clarity.models.j.Info)) {
            a(str);
        }
    }

    public static final void e(Exception exc) {
        exc.getClass();
        if (f(com.microsoft.clarity.models.j.Error)) {
            c(exc.getMessage());
            c(kotlin.d.e(exc));
        }
    }

    public static boolean f(com.microsoft.clarity.models.j jVar) {
        return jVar.ordinal() >= a.ordinal();
    }

    public static final void g(String str) {
        if (f(com.microsoft.clarity.models.j.Warning)) {
            Log.w("Clarity", a(str));
        }
    }
}
