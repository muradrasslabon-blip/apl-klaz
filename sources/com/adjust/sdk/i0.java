package com.adjust.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements IRunActivityHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.adjust.sdk.IRunActivityHandler
    public final void run(ActivityHandler activityHandler) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                activityHandler.removeGlobalCallbackParameterI((String) obj);
                break;
            case 1:
                activityHandler.removeGlobalPartnerParameterI((String) obj);
                break;
            default:
                activityHandler.lambda$setEnabled$5(((ActivityHandler) obj).adjustConfig.startEnabled.booleanValue());
                break;
        }
    }
}
