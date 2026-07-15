package com.adjust.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ OnAdidReadListener b;
    public final /* synthetic */ ActivityHandler c;

    public /* synthetic */ s(ActivityHandler activityHandler, OnAdidReadListener onAdidReadListener, int i) {
        this.a = i;
        this.c = activityHandler;
        this.b = onAdidReadListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ActivityHandler activityHandler = this.c;
        OnAdidReadListener onAdidReadListener = this.b;
        switch (i) {
            case 0:
                onAdidReadListener.onAdidRead(activityHandler.activityState.adid);
                break;
            default:
                onAdidReadListener.onAdidRead(activityHandler.activityState.adid);
                break;
        }
    }
}
