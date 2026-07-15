package ebk.ui.shopping_cart.state;

import androidx.appcompat.app.s;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof a);
    }

    public final int hashCode() {
        return Integer.hashCode(R.string.ka_shopping_cart_dialog_negative_button) + s.c(R.string.ka_shopping_cart_dialog_positive_button, s.c(R.string.ka_shopping_cart_dialog_body, Integer.hashCode(R.string.ka_shopping_cart_dialog_header) * 31, 31), 31);
    }

    public final String toString() {
        return "ShoppingCartDialogViewState(header=2132021535, body=2132021534, positiveButton=2132021537, negativeButton=2132021536)";
    }
}
