package ebk.ui.search2.srp.custom_views.refine;

import ebk.data.entities.models.location.SelectedLocation;
import kotlin.c0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SRPRefineCustomView b;

    public /* synthetic */ r(SRPRefineCustomView sRPRefineCustomView, int i) {
        this.a = i;
        this.b = sRPRefineCustomView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c0 c0Var = c0.a;
        SRPRefineCustomView sRPRefineCustomView = this.b;
        switch (i) {
            case 0:
                SRPRefineCustomView.d(sRPRefineCustomView, (String) obj);
                break;
            default:
                SRPRefineCustomView.p(sRPRefineCustomView, (SelectedLocation) obj);
                break;
        }
        return c0Var;
    }
}
