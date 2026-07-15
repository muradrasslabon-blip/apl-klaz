package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class WindowInsetsControllerCompat {
    public final androidx.camera.core.impl.utils.executor.g a;

    public WindowInsetsControllerCompat(Window window, View view) {
        com.adyen.checkout.adyen3ds2.internal.data.api.b bVar = new com.adyen.checkout.adyen3ds2.internal.data.api.b(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new o2(window, bVar);
            return;
        }
        if (i >= 30) {
            this.a = new n2(window, bVar);
        } else if (i >= 26) {
            this.a = new m2(window, bVar);
        } else {
            this.a = new l2(window, bVar);
        }
    }

    @Deprecated
    public static WindowInsetsControllerCompat g(WindowInsetsController windowInsetsController) {
        return new WindowInsetsControllerCompat(windowInsetsController);
    }

    public void a(int i) {
        this.a.U(i);
    }

    public boolean b() {
        return this.a.W();
    }

    public void c(boolean z) {
        this.a.h0(z);
    }

    public void d(boolean z) {
        this.a.i0(z);
    }

    public void e(int i) {
        this.a.k0(i);
    }

    public void f(int i) {
        this.a.s0(i);
    }

    public WindowInsetsControllerCompat(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new o2(windowInsetsController, new com.adyen.checkout.adyen3ds2.internal.data.api.b(windowInsetsController));
        } else {
            this.a = new n2(windowInsetsController, new com.adyen.checkout.adyen3ds2.internal.data.api.b(windowInsetsController));
        }
    }
}
