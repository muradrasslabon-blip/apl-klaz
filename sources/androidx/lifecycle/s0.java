package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 extends i {
    final /* synthetic */ t0 this$0;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class a extends i {
        final /* synthetic */ t0 this$0;

        public a(t0 t0Var) {
            this.this$0 = t0Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            t0 t0Var = this.this$0;
            int i = t0Var.a + 1;
            t0Var.a = i;
            if (i == 1 && t0Var.d) {
                t0Var.f.f(t.ON_START);
                t0Var.d = false;
            }
        }
    }

    public s0(t0 t0Var) {
        this.this$0 = t0Var;
    }

    @Override // androidx.lifecycle.i, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = a1.b;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            fragmentFindFragmentByTag.getClass();
            ((a1) fragmentFindFragmentByTag).a = this.this$0.h;
        }
    }

    @Override // androidx.lifecycle.i, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        t0 t0Var = this.this$0;
        int i = t0Var.b - 1;
        t0Var.b = i;
        if (i == 0) {
            Handler handler = t0Var.e;
            handler.getClass();
            handler.postDelayed(t0Var.g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        r0.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.i, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        t0 t0Var = this.this$0;
        int i = t0Var.a - 1;
        t0Var.a = i;
        if (i == 0 && t0Var.c) {
            t0Var.f.f(t.ON_STOP);
            t0Var.d = true;
        }
    }
}
