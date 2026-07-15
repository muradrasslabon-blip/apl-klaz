package androidx.core.view;

import android.view.View;
import android.view.Window;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class l2 extends androidx.camera.core.impl.utils.executor.g {
    public final Window c;
    public final com.adyen.checkout.adyen3ds2.internal.data.api.b d;

    public l2(Window window, com.adyen.checkout.adyen3ds2.internal.data.api.b bVar) {
        this.c = window;
        this.d = bVar;
    }

    @Override // androidx.camera.core.impl.utils.executor.g
    public final void U(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    w0(4);
                } else if (i2 == 2) {
                    w0(2);
                } else if (i2 == 8) {
                    ((g0) this.d.b).a();
                }
            }
        }
    }

    @Override // androidx.camera.core.impl.utils.executor.g
    public final boolean W() {
        return (this.c.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    @Override // androidx.camera.core.impl.utils.executor.g
    public final void i0(boolean z) {
        if (!z) {
            x0(8192);
            return;
        }
        Window window = this.c;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        w0(8192);
    }

    @Override // androidx.camera.core.impl.utils.executor.g
    public final void k0(int i) {
        this.c.getDecorView().setTag(356039078, Integer.valueOf(i));
        if (i == 0) {
            x0(6144);
            return;
        }
        if (i == 1) {
            x0(4096);
            w0(APSEvent.EXCEPTION_LOG_SIZE);
        } else {
            if (i != 2) {
                return;
            }
            x0(APSEvent.EXCEPTION_LOG_SIZE);
            w0(4096);
        }
    }

    @Override // androidx.camera.core.impl.utils.executor.g
    public final void s0(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    x0(4);
                    this.c.clearFlags(UserVerificationMethods.USER_VERIFY_ALL);
                } else if (i2 == 2) {
                    x0(2);
                } else if (i2 == 8) {
                    ((g0) this.d.b).b();
                }
            }
        }
    }

    public final void w0(int i) {
        View decorView = this.c.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void x0(int i) {
        View decorView = this.c.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
