package ebk.ui.payment;

import ebk.data.entities.models.payment.n2;
import java.util.List;
import kotlin.collections.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j {
    public static final List a;
    public static final List b;
    public static final List c;

    static {
        n2 n2Var = n2.SEPA;
        n2 n2Var2 = n2.CREDITCARD;
        n2 n2Var3 = n2.GOOGLE_PAY;
        n2 n2Var4 = n2.KLARNA_PAY_NOW;
        a = w.h(n2Var, n2Var2, n2Var3, n2Var4);
        b = w.h(n2Var3, n2Var2, n2Var);
        c = w.h(n2Var3, n2Var2, n2Var4);
    }
}
