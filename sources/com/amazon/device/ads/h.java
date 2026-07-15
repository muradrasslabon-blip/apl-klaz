package com.amazon.device.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ DTBAdMRAIDController b;

    public /* synthetic */ h(DTBAdMRAIDController dTBAdMRAIDController, int i) {
        this.a = i;
        this.b = dTBAdMRAIDController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        DTBAdMRAIDController dTBAdMRAIDController = this.b;
        switch (i) {
            case 0:
                dTBAdMRAIDController.lambda$onMRAIDUnload$2();
                break;
            default:
                dTBAdMRAIDController.lambda$setState$1();
                break;
        }
    }
}
