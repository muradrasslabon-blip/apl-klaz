package ebk.ui.my_ads.extension_fee.state;

import androidx.appcompat.app.s;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof a);
    }

    public final int hashCode() {
        return Integer.hashCode(R.string.ka_extension_fee_dialog_negative_button) + s.c(R.string.ka_extension_fee_dialog_positive_button, s.c(R.string.ka_extension_fee_dialog_body, Integer.hashCode(R.string.ka_extension_fee_dialog_header) * 31, 31), 31);
    }

    public final String toString() {
        return "ExtensionFeeDialogViewState(header=2132018666, body=2132018665, positiveButton=2132018668, negativeButton=2132018667)";
    }
}
