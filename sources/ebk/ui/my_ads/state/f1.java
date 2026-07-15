package ebk.ui.my_ads.state;

import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f1 {
    public final boolean a;

    public f1(boolean z, int i) {
        this.a = (i & 1) != 0 ? false : z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f1) && this.a == ((f1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(R.string.ka_my_ads_legal_docs_tooltip_description) + androidx.appcompat.app.s.c(R.string.ka_my_ads_legal_docs_tooltip_title, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return com.adyen.checkout.components.core.internal.data.model.i.g("SettingsMenuTooltipViewState(isVisible=", ", title=2132019251, description=2132019250)", this.a);
    }
}
