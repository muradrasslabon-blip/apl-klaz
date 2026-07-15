package com.adjust.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class x implements InstallReferrerReadListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.adjust.sdk.InstallReferrerReadListener
    public final void onFail(String str) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ActivityHandler) obj).logger.debug(str, new Object[0]);
                break;
            default:
                ((OnGooglePlayInstallReferrerReadListener) obj).onFail(str);
                break;
        }
    }

    @Override // com.adjust.sdk.InstallReferrerReadListener
    public final void onInstallReferrerRead(ReferrerDetails referrerDetails, String str) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ActivityHandler) obj).sendInstallReferrer(referrerDetails, str);
                break;
            default:
                ((OnGooglePlayInstallReferrerReadListener) obj).onInstallReferrerRead(new GooglePlayInstallReferrerDetails(referrerDetails));
                break;
        }
    }
}
