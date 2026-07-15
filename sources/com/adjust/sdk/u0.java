package com.adjust.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class u0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ActivityPackage b;
    public final /* synthetic */ SdkClickHandler c;

    public /* synthetic */ u0(SdkClickHandler sdkClickHandler, ActivityPackage activityPackage, int i) {
        this.a = i;
        this.c = sdkClickHandler;
        this.b = activityPackage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ActivityPackage activityPackage = this.b;
        SdkClickHandler sdkClickHandler = this.c;
        switch (i) {
            case 0:
                sdkClickHandler.packageQueue.add(activityPackage);
                sdkClickHandler.logger.debug("Added sdk_click %d", Integer.valueOf(sdkClickHandler.packageQueue.size()));
                sdkClickHandler.logger.verbose("%s", activityPackage.getExtendedString());
                sdkClickHandler.sendNextSdkClick();
                break;
            default:
                sdkClickHandler.sendSdkClickI(activityPackage);
                sdkClickHandler.sendNextSdkClick();
                break;
        }
    }
}
