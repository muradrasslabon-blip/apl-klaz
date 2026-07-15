package com.adjust.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ActivityHandler b;
    public final /* synthetic */ AdjustAdRevenue c;

    public /* synthetic */ d(ActivityHandler activityHandler, AdjustAdRevenue adjustAdRevenue, int i) {
        this.a = i;
        this.b = activityHandler;
        this.c = adjustAdRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        AdjustAdRevenue adjustAdRevenue = this.c;
        ActivityHandler activityHandler = this.b;
        switch (i) {
            case 0:
                activityHandler.lambda$trackAdRevenue$41(adjustAdRevenue);
                break;
            default:
                activityHandler.lambda$trackAdRevenue$40(adjustAdRevenue);
                break;
        }
    }
}
