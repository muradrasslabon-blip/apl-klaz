package com.braze;

import android.app.Activity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ z0(Activity activity, int i) {
        this.a = i;
        this.b = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Activity activity = this.b;
        switch (i) {
            case 0:
                return BrazeActivityLifecycleCallbackListener.onActivityStopped$lambda$5(activity);
            case 1:
                return BrazeActivityLifecycleCallbackListener.onActivityPaused$lambda$8(activity);
            case 2:
                return BrazeActivityLifecycleCallbackListener.onActivityStarted$lambda$4(activity);
            case 3:
                return BrazeActivityLifecycleCallbackListener.onActivityCreated$lambda$10(activity);
            default:
                return BrazeActivityLifecycleCallbackListener.onActivityResumed$lambda$7(activity);
        }
    }
}
