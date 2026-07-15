package com.braze;

import com.braze.BrazeActivityLifecycleCallbackListener;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BrazeActivityLifecycleCallbackListener b;

    public /* synthetic */ b1(BrazeActivityLifecycleCallbackListener brazeActivityLifecycleCallbackListener, int i) {
        this.a = i;
        this.b = brazeActivityLifecycleCallbackListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        BrazeActivityLifecycleCallbackListener brazeActivityLifecycleCallbackListener = this.b;
        switch (i) {
            case 0:
                return BrazeActivityLifecycleCallbackListener.AnonymousClass2.invokeSuspend$lambda$1(brazeActivityLifecycleCallbackListener);
            case 1:
                return BrazeActivityLifecycleCallbackListener.onActivityPaused$lambda$9(brazeActivityLifecycleCallbackListener);
            case 2:
                return BrazeActivityLifecycleCallbackListener._init_$lambda$0(brazeActivityLifecycleCallbackListener);
            default:
                return BrazeActivityLifecycleCallbackListener._init_$lambda$1(brazeActivityLifecycleCallbackListener);
        }
    }
}
