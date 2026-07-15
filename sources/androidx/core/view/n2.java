package androidx.core.view;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.amazon.aps.shared.analytics.APSEvent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class n2 extends androidx.camera.core.impl.utils.executor.g {
    public final WindowInsetsController c;
    public final com.adyen.checkout.adyen3ds2.internal.data.api.b d;
    public final Window e;

    public n2(Window window, com.adyen.checkout.adyen3ds2.internal.data.api.b bVar) {
        this(window.getInsetsController(), bVar);
        this.e = window;
    }

    @Override // androidx.camera.core.impl.utils.executor.g
    public final void U(int i) {
        if ((i & 8) != 0) {
            ((g0) this.d.b).a();
        }
        this.c.hide(i & (-9));
    }

    @Override // androidx.camera.core.impl.utils.executor.g
    public boolean W() {
        Window window = this.e;
        if (window == null) {
            this.c.setSystemBarsAppearance(0, 0);
            if ((this.c.getSystemBarsAppearance() & 8) != 0) {
                return true;
            }
        } else if ((window.getDecorView().getSystemUiVisibility() & 8192) != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.camera.core.impl.utils.executor.g
    public void h0(boolean z) {
        Window window = this.e;
        if (window != null) {
            if (!z) {
                w0(16);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.c;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // androidx.camera.core.impl.utils.executor.g
    public void i0(boolean z) {
        Window window = this.e;
        if (window != null) {
            if (!z) {
                w0(8192);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.c;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // androidx.camera.core.impl.utils.executor.g
    public void k0(int i) {
        Window window = this.e;
        if (window == null) {
            this.c.setSystemBarsBehavior(i);
            return;
        }
        window.getDecorView().setTag(356039078, Integer.valueOf(i));
        if (i == 0) {
            w0(6144);
            return;
        }
        if (i == 1) {
            w0(4096);
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | APSEvent.EXCEPTION_LOG_SIZE);
        } else {
            if (i != 2) {
                return;
            }
            w0(APSEvent.EXCEPTION_LOG_SIZE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 4096);
        }
    }

    @Override // androidx.camera.core.impl.utils.executor.g
    public final void s0(int i) {
        if ((i & 8) != 0) {
            ((g0) this.d.b).b();
        }
        this.c.show(i & (-9));
    }

    public final void w0(int i) {
        View decorView = this.e.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    public n2(WindowInsetsController windowInsetsController, com.adyen.checkout.adyen3ds2.internal.data.api.b bVar) {
        this.c = windowInsetsController;
        this.d = bVar;
    }
}
