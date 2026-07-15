package ebk.util.payment.adyen;

import androidx.transition.l0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static d a(e eVar) {
        eVar.getClass();
        int i = b.a[eVar.ordinal()];
        if (i == 1) {
            return d.Production;
        }
        if (i == 2) {
            return d.Test;
        }
        l0.r();
        return null;
    }
}
