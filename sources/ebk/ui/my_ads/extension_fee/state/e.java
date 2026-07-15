package ebk.ui.my_ads.extension_fee.state;

import androidx.appcompat.app.s;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof e);
    }

    public final int hashCode() {
        return Integer.hashCode(R.string.ka_extension_fee_success_button) + s.c(R.string.ka_extension_fee_success_body, s.c(R.string.ka_extension_fee_success_header, Integer.hashCode(R.drawable.ka_ic_extension_fee_success) * 31, 31), 31);
    }

    public final String toString() {
        return "ExtensionFeeSuccessViewState(icon=2131231434, header=2132018688, body=2132018686, button=2132018687)";
    }
}
