package com.amazon.device.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ DTBAdMRAIDBannerController b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ e(DTBAdMRAIDBannerController dTBAdMRAIDBannerController, int i, boolean z, int i2) {
        this.a = i2;
        this.b = dTBAdMRAIDBannerController;
        this.c = i;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        boolean z = this.d;
        int i2 = this.c;
        DTBAdMRAIDBannerController dTBAdMRAIDBannerController = this.b;
        switch (i) {
            case 0:
                dTBAdMRAIDBannerController.lambda$moveResizedToDefault$0(i2, z);
                break;
            default:
                dTBAdMRAIDBannerController.lambda$moveExpandedToDefault$2(i2, z);
                break;
        }
    }
}
