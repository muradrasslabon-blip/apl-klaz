package ebk.ui.bundle_stripe_payment.compose;

import android.webkit.WebView;
import androidx.compose.runtime.b1;
import androidx.compose.runtime.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements j0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b1 b;

    public /* synthetic */ c(b1 b1Var, int i) {
        this.a = i;
        this.b = b1Var;
    }

    @Override // androidx.compose.runtime.j0
    public final void b() {
        int i = this.a;
        b1 b1Var = this.b;
        switch (i) {
            case 0:
                WebView webView = (WebView) b1Var.getValue();
                if (webView != null) {
                    webView.destroy();
                }
                break;
            default:
                b1Var.setValue(null);
                break;
        }
    }
}
