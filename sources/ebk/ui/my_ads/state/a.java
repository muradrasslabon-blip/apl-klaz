package ebk.ui.my_ads.state;

import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final Integer a;

    public a(Integer num) {
        this.a = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.a.equals(((a) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + androidx.appcompat.app.s.c(R.string.ka_manage_ads_sell_to_dealer_action, Integer.hashCode(R.color.kds_sema_color_surface) * 31, 31);
    }

    public final String toString() {
        return "CarC2BView(backgroundColor=2131099927, buttonText=2132019192, paddingTop=" + this.a + ")";
    }
}
