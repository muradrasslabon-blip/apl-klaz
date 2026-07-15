package ebk.ui.post_ad.mapper;

import androidx.transition.l0;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final ebk.util.resource.a a;

    public b(ebk.util.resource.a aVar) {
        aVar.getClass();
        this.a = aVar;
    }

    public final String a(ebk.ui.post_ad.entities.m mVar) {
        int i = mVar == null ? -1 : a.a[mVar.ordinal()];
        if (i == -1) {
            return "";
        }
        ebk.util.resource.a aVar = this.a;
        if (i == 1) {
            return aVar.f(R.string.ka_post_ad_pro_quota_details_banner_update_package);
        }
        if (i == 2) {
            return aVar.f(R.string.ka_post_ad_pro_quota_details_banner_manage_ads);
        }
        if (i == 3) {
            return aVar.f(R.string.ka_post_ad_pro_quota_details_banner_re_partnership);
        }
        l0.r();
        return null;
    }
}
