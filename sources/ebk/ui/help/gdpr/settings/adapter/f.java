package ebk.ui.help.gdpr.settings.adapter;

import ebk.ui.ad_free_subscription.landing.AdFreeSubscriptionLandingActivity;
import ebk.ui.ad_free_subscription.landing.AdFreeSubscriptionLandingInitData;
import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ebk.ui.developer_options.gdpr.adapter.a b;

    public /* synthetic */ f(ebk.ui.developer_options.gdpr.adapter.a aVar, int i) {
        this.a = i;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        ebk.ui.developer_options.gdpr.adapter.a aVar = this.b;
        switch (i) {
            case 0:
                ((ebk.ui.help.gdpr.settings.e) aVar.b).a();
                break;
            case 1:
                ((ebk.ui.help.gdpr.settings.e) aVar.b).k();
                break;
            case 2:
                ((ebk.ui.help.gdpr.settings.e) aVar.b).n();
                break;
            case 3:
                ((ebk.ui.help.gdpr.settings.e) aVar.b).c.j(AdFreeSubscriptionLandingActivity.class, AdFreeSubscriptionLandingInitData.a, false);
                break;
            case 4:
                ((ebk.ui.help.gdpr.settings.e) aVar.b).a();
                break;
            case 5:
                ((ebk.ui.help.gdpr.settings.e) aVar.b).k();
                break;
            default:
                ((ebk.ui.help.gdpr.settings.e) aVar.b).n();
                break;
        }
        return c0Var;
    }
}
