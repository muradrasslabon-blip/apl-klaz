package com.adjust.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PackageHandler b;

    public /* synthetic */ r0(PackageHandler packageHandler, int i) {
        this.a = i;
        this.b = packageHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        PackageHandler packageHandler = this.b;
        switch (i) {
            case 0:
                packageHandler.initI();
                break;
            case 1:
                packageHandler.sendFirstI();
                break;
            case 2:
                packageHandler.logger.verbose("Package handler can send", new Object[0]);
                packageHandler.isSending.set(false);
                packageHandler.sendFirstPackage();
                break;
            case 3:
                packageHandler.flushI();
                break;
            default:
                packageHandler.logger.verbose("Package handler finished waiting to continue", new Object[0]);
                packageHandler.isSending.set(false);
                packageHandler.sendFirstPackage();
                break;
        }
    }
}
