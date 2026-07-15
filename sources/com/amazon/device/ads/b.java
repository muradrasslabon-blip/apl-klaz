package com.amazon.device.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ DTBAdMRAIDBannerController b;

    public /* synthetic */ b(DTBAdMRAIDBannerController dTBAdMRAIDBannerController, int i) {
        this.a = i;
        this.b = dTBAdMRAIDBannerController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        DTBAdMRAIDBannerController dTBAdMRAIDBannerController = this.b;
        switch (i) {
            case 0:
                dTBAdMRAIDBannerController.lambda$passLoadError$18();
                break;
            case 1:
                dTBAdMRAIDBannerController.lambda$onAdLoaded$16();
                break;
            case 2:
                dTBAdMRAIDBannerController.lambda$onMRAIDUnload$4();
                break;
            case 3:
                dTBAdMRAIDBannerController.lambda$onAdLeftApplication$15();
                break;
            case 4:
                dTBAdMRAIDBannerController.lambda$onAdFailedToLoad$17();
                break;
            case 5:
                dTBAdMRAIDBannerController.lambda$updateExpandedToDefaultListener$11();
                break;
            case 6:
                dTBAdMRAIDBannerController.lambda$updateExpandedToDefaultListener$12();
                break;
            case 7:
                dTBAdMRAIDBannerController.lambda$updateResizedToDefaultListener$9();
                break;
            case 8:
                dTBAdMRAIDBannerController.lambda$updateResizedToDefaultListener$10();
                break;
            case 9:
                dTBAdMRAIDBannerController.lambda$useCustomButtonUpdated$13();
                break;
            default:
                dTBAdMRAIDBannerController.lambda$impressionFired$19();
                break;
        }
    }
}
