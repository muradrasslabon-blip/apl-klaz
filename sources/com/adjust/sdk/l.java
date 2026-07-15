package com.adjust.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements IRunActivityHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ AdjustThirdPartySharing b;

    public /* synthetic */ l(AdjustThirdPartySharing adjustThirdPartySharing, int i) {
        this.a = i;
        this.b = adjustThirdPartySharing;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        int i = this.a;
        AdjustThirdPartySharing adjustThirdPartySharing = this.b;
        switch (i) {
            case 0:
                activityHandler.tryTrackThirdPartySharingI(adjustThirdPartySharing);
                break;
            default:
                activityHandler.tryTrackThirdPartySharingI(adjustThirdPartySharing);
                break;
        }
    }
}
