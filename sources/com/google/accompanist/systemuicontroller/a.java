package com.google.accompanist.systemuicontroller;

import android.view.View;
import android.view.Window;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.w;
import androidx.core.view.WindowInsetsControllerCompat;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final View a;
    public final Window b;
    public final WindowInsetsControllerCompat c;

    public a(Window window, View view) {
        view.getClass();
        this.a = view;
        this.b = window;
        this.c = window != null ? new WindowInsetsControllerCompat(window, view) : null;
    }

    public static void a(a aVar, long j, boolean z) {
        b bVar = c.b;
        aVar.getClass();
        bVar.getClass();
        WindowInsetsControllerCompat windowInsetsControllerCompat = aVar.c;
        if (windowInsetsControllerCompat != null) {
            windowInsetsControllerCompat.d(z);
        }
        Window window = aVar.b;
        if (window == null) {
            return;
        }
        if (z && (windowInsetsControllerCompat == null || !windowInsetsControllerCompat.b())) {
            j = ((w) bVar.invoke(new w(j))).a;
        }
        window.setStatusBarColor(d0.A(j));
    }
}
