package androidx.compose.ui.platform;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 implements z2 {
    public final ViewConfiguration a;

    public t0(ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    @Override // androidx.compose.ui.platform.z2
    public final long a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // androidx.compose.ui.platform.z2
    public final long b() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // androidx.compose.ui.platform.z2
    public final float c() {
        return this.a.getScaledMinimumFlingVelocity();
    }

    @Override // androidx.compose.ui.platform.z2
    public final float d() {
        if (Build.VERSION.SDK_INT >= 34) {
            return u0.b(this.a);
        }
        return 2.0f;
    }

    @Override // androidx.compose.ui.platform.z2
    public final float f() {
        return this.a.getScaledMaximumFlingVelocity();
    }

    @Override // androidx.compose.ui.platform.z2
    public final float g() {
        return this.a.getScaledTouchSlop();
    }

    @Override // androidx.compose.ui.platform.z2
    public final float h() {
        if (Build.VERSION.SDK_INT >= 34) {
            return u0.a(this.a);
        }
        return 16.0f;
    }
}
