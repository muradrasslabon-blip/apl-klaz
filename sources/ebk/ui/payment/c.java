package ebk.ui.payment;

import androidx.transition.l0;
import ebk.data.entities.models.payment.i6;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static d a(i6 i6Var) {
        i6Var.getClass();
        int i = b.a[i6Var.ordinal()];
        if (i == 1) {
            return d.SEND_MESSAGE;
        }
        if (i == 2 || i == 3 || i == 4 || i == 5) {
            return d.MAKE_OFFER;
        }
        l0.r();
        return null;
    }
}
