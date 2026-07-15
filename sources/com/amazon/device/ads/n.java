package com.amazon.device.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ DtbOmSdkSessionManager b;

    public /* synthetic */ n(DtbOmSdkSessionManager dtbOmSdkSessionManager, int i) {
        this.a = i;
        this.b = dtbOmSdkSessionManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        DtbOmSdkSessionManager dtbOmSdkSessionManager = this.b;
        switch (i) {
            case 0:
                dtbOmSdkSessionManager.lambda$displayAdEventLoaded$5();
                break;
            case 1:
                dtbOmSdkSessionManager.lambda$new$0();
                break;
            case 2:
                dtbOmSdkSessionManager.lambda$startAdSession$4();
                break;
            case 3:
                dtbOmSdkSessionManager.lambda$stopOmAdSession$7();
                break;
            default:
                dtbOmSdkSessionManager.lambda$impressionOccured$6();
                break;
        }
    }
}
