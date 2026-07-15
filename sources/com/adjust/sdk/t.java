package com.adjust.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ OnAttributionReadListener b;
    public final /* synthetic */ ActivityHandler c;

    public /* synthetic */ t(ActivityHandler activityHandler, OnAttributionReadListener onAttributionReadListener, int i) {
        this.a = i;
        this.c = activityHandler;
        this.b = onAttributionReadListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ActivityHandler activityHandler = this.c;
        OnAttributionReadListener onAttributionReadListener = this.b;
        switch (i) {
            case 0:
                onAttributionReadListener.onAttributionRead(activityHandler.attribution);
                break;
            default:
                onAttributionReadListener.onAttributionRead(activityHandler.attribution);
                break;
        }
    }
}
