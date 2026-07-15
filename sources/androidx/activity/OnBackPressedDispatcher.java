package androidx.activity;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    public final Runnable a;
    public final kotlin.r b;

    public OnBackPressedDispatcher(Runnable runnable) {
        this.a = runnable;
        this.b = new kotlin.r(new e0(this, 0));
    }

    public final void a(c0 c0Var) {
        c0Var.getClass();
        androidx.navigationevent.c.a(c().c, c0Var.createNavigationEventHandler$activity(new d0(c0Var, null)));
    }

    public final void b(c0 c0Var, LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        c0Var.getClass();
        final Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            return;
        }
        b0 b0VarCreateNavigationEventHandler$activity = c0Var.createNavigationEventHandler$activity(new d0(c0Var, lifecycleOwner));
        b0VarCreateNavigationEventHandler$activity.g(false);
        androidx.navigationevent.c.a(c().c, b0VarCreateNavigationEventHandler$activity);
        final i0 i0Var = new i0(b0VarCreateNavigationEventHandler$activity, this, lifecycle);
        lifecycle.a(i0Var);
        c0Var.addCloseable$activity(new AutoCloseable() { // from class: androidx.activity.f0
            @Override // java.lang.AutoCloseable
            public final void close() {
                lifecycle.c(i0Var);
            }
        });
    }

    public final g0 c() {
        return (g0) this.b.getValue();
    }

    public final void d() {
        c().a();
    }

    public final void e(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        c().c.c(new androidx.navigationevent.l(onBackInvokedDispatcher, 0), 1);
        c().c.c(new androidx.navigationevent.l(onBackInvokedDispatcher, 1000000), 0);
    }

    public OnBackPressedDispatcher() {
        this(null);
    }
}
