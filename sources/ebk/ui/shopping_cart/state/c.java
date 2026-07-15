package ebk.ui.shopping_cart.state;

import androidx.appcompat.app.s;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public final Integer a;

    public c(Integer num) {
        this.a = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && kotlin.jvm.internal.n.d(this.a, ((c) obj).a);
    }

    public final int hashCode() {
        int iC = s.c(R.string.ka_shopping_cart_pro_entry_body_2, s.c(R.string.ka_shopping_cart_pro_entry_body_1, s.c(R.string.ka_shopping_cart_pro_entry_badge, s.c(R.string.ka_shopping_cart_pro_entry_title, Integer.hashCode(R.string.ka_shopping_cart_pro_entry_header) * 31, 31), 31), 31), 31);
        Integer num = this.a;
        return iC + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ShoppingCartProEntryViewState(header=2132021559, proTitle=2132021560, badge=2132021556, proBody1=2132021557, proBody2=2132021558, proActiveSubscriptionBody=" + this.a + ")";
    }
}
