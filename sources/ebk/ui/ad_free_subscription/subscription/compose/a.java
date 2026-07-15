package ebk.ui.ad_free_subscription.subscription.compose;

import android.webkit.ValueCallback;
import ebk.ui.ad_free_subscription.subscription.state.AdFreeSubscriptionViewModelState;
import ebk.ui.ad_free_subscription.subscription.vm.e;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.coroutines.flow.u1;
import org.prebid.mobile.d;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements ValueCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Object value;
        int i = this.a;
        String strGroup = null;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                u1 u1Var = ((e) obj2).h;
                do {
                    value = u1Var.getValue();
                } while (!u1Var.h(value, AdFreeSubscriptionViewModelState.a((AdFreeSubscriptionViewModelState) value, null, false, 59)));
                break;
            default:
                d dVar = (d) obj2;
                String str = (String) obj;
                if (str != null) {
                    Matcher matcher = Pattern.compile("\\\\\"hb_cache_id\\\\\":\\[\\\\\"(.*?)\\\\\"\\]").matcher(str);
                    if (matcher.find() && matcher.groupCount() != 0) {
                        strGroup = matcher.group(1);
                    }
                }
                dVar.a(strGroup);
                break;
        }
    }
}
