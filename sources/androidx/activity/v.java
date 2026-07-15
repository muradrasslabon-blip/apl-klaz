package androidx.activity;

import android.view.View;
import android.view.Window;
import androidx.core.view.WindowInsetsControllerCompat;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class v extends a0 {
    @Override // androidx.activity.a0
    public void b(l0 l0Var, l0 l0Var2, Window window, View view, boolean z, boolean z2) {
        l0Var.getClass();
        l0Var2.getClass();
        window.getClass();
        view.getClass();
        androidx.camera.core.impl.utils.r.g0(window, false);
        window.setStatusBarColor(z ? l0Var.b : l0Var.a);
        window.setNavigationBarColor(z2 ? l0Var2.b : l0Var2.a);
        WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(window, view);
        windowInsetsControllerCompat.d(!z);
        windowInsetsControllerCompat.c(!z2);
    }
}
