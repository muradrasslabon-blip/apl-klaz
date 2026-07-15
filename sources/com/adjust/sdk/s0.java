package com.adjust.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PurchaseVerificationHandler b;

    public /* synthetic */ s0(PurchaseVerificationHandler purchaseVerificationHandler, int i) {
        this.a = i;
        this.b = purchaseVerificationHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        PurchaseVerificationHandler purchaseVerificationHandler = this.b;
        switch (i) {
            case 0:
                purchaseVerificationHandler.sendNextPurchaseVerificationPackageI();
                break;
            default:
                purchaseVerificationHandler.lastPackageRetryInMilli = 0L;
                purchaseVerificationHandler.sendNextPurchaseVerificationPackage();
                break;
        }
    }
}
