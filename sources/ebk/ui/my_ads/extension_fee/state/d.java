package ebk.ui.my_ads.extension_fee.state;

import androidx.appcompat.app.s;
import com.ebay.kleinanzeigen.R;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public final Integer a;

    public d(Integer num, int i) {
        this.a = (i & 32) != 0 ? null : num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && n.d(this.a, ((d) obj).a);
    }

    public final int hashCode() {
        int iC = s.c(R.string.ka_extension_fee_pro_entry_body_2, s.c(R.string.ka_extension_fee_pro_entry_body_1, s.c(R.string.ka_extension_fee_pro_entry_badge, s.c(R.string.ka_extension_fee_pro_entry_title, Integer.hashCode(R.string.ka_extension_fee_pro_entry_header) * 31, 31), 31), 31), 31);
        Integer num = this.a;
        return iC + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ExtensionFeeProEntryViewState(header=2132018677, proTitle=2132018678, badge=2132018674, proBody1=2132018675, proBody2=2132018676, proActiveSubscriptionBody=" + this.a + ")";
    }
}
