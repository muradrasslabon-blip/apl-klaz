package com.amazon.device.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ DTBAdRequest b;

    public /* synthetic */ j(DTBAdRequest dTBAdRequest, int i) {
        this.a = i;
        this.b = dTBAdRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        DTBAdRequest dTBAdRequest = this.b;
        switch (i) {
            case 0:
                dTBAdRequest.lambda$new$0();
                break;
            default:
                dTBAdRequest.lambda$internalLoadAd$1();
                break;
        }
    }
}
