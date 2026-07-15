package ebk.ui.user_profile.ads.composables;

import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j {
    public final boolean equals(Object obj) {
        Object objValueOf = Integer.valueOf(R.string.ka_company_page_teaser_banner_button_plp);
        Object objValueOf2 = Integer.valueOf(R.drawable.ka_ic_pro_info);
        Object objValueOf3 = Integer.valueOf(R.string.ka_company_page_teaser_banner_description);
        Object objValueOf4 = Integer.valueOf(R.string.ka_company_page_teaser_banner_title);
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && objValueOf4.equals(objValueOf4) && objValueOf3.equals(objValueOf3) && objValueOf2.equals(objValueOf2) && objValueOf.equals(objValueOf);
    }

    public final int hashCode() {
        return Integer.valueOf(R.string.ka_company_page_teaser_banner_button_plp).hashCode() + ((Integer.valueOf(R.drawable.ka_ic_pro_info).hashCode() + ((Integer.valueOf(R.string.ka_company_page_teaser_banner_description).hashCode() + (Integer.valueOf(R.string.ka_company_page_teaser_banner_title).hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CompanyPageTeaserBannerData(titleResId=" + Integer.valueOf(R.string.ka_company_page_teaser_banner_title) + ", descriptionResId=" + Integer.valueOf(R.string.ka_company_page_teaser_banner_description) + ", iconResId=" + Integer.valueOf(R.drawable.ka_ic_pro_info) + ", actionButtonTextResId=" + Integer.valueOf(R.string.ka_company_page_teaser_banner_button_plp) + ")";
    }
}
