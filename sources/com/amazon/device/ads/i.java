package com.amazon.device.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ DTBAdMRAIDInterstitialController b;

    public /* synthetic */ i(DTBAdMRAIDInterstitialController dTBAdMRAIDInterstitialController, int i) {
        this.a = i;
        this.b = dTBAdMRAIDInterstitialController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        DTBAdMRAIDInterstitialController dTBAdMRAIDInterstitialController = this.b;
        switch (i) {
            case 0:
                dTBAdMRAIDInterstitialController.lambda$onAdFailedToLoad$3();
                break;
            case 1:
                dTBAdMRAIDInterstitialController.lambda$onAdClicked$1();
                break;
            case 2:
                dTBAdMRAIDInterstitialController.lambda$onAdError$4();
                break;
            case 3:
                dTBAdMRAIDInterstitialController.lambda$onAdLoaded$2();
                break;
            case 4:
                dTBAdMRAIDInterstitialController.lambda$impressionFired$6();
                break;
            case 5:
                dTBAdMRAIDInterstitialController.lambda$onAdLeftApplication$5();
                break;
            case 6:
                dTBAdMRAIDInterstitialController.lambda$onVideoCompleted$7();
                break;
            default:
                dTBAdMRAIDInterstitialController.lambda$executeClose$0();
                break;
        }
    }
}
