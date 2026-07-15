package ebk.ui.payment.intro;

import com.ebay.kleinanzeigen.R;
import ebk.i;
import java.util.List;
import kotlin.collections.v;
import kotlin.collections.w;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static final List a;
    public static final List b;
    public static final List c;
    public static final List d;
    public static final List e;
    public static final List f;
    public static final List g;

    static {
        i iVar = i.PAYMENT_BUYER_INFO;
        a = w.h(new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_safe, R.string.ka_payment_intro_buyer_slide1_headline, R.string.ka_payment_intro_button_continue, R.string.ka_payment_intro_buyer_slide1_text, iVar.getUrl(), R.string.ka_payment_intro_buyer_slide1_link_text, 192), new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_chat, R.string.ka_payment_intro_buyer_slide2_headline, R.string.ka_payment_intro_button_continue, R.string.ka_payment_intro_buyer_slide2_text, null, 0, 112), new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_buyer_intro_slide3, R.string.ka_payment_intro_buyer_slide3_headline, R.string.ka_payment_intro_buyer_button_done, R.string.ka_payment_intro_buyer_slide3_text, null, R.string.ka_payment_intro_buyer_slide3_link_text, 160));
        b = w.h(new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_safe, R.string.ka_payment_intro_buyer_slide1_headline, R.string.ka_payment_intro_button_continue, R.string.ka_payment_intro_buyer_slide1_text, iVar.getUrl(), R.string.ka_payment_intro_buyer_slide1_link_text, 192), new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_chat, R.string.ka_payment_intro_buyer_slide2_headline, R.string.ka_payment_intro_button_continue, R.string.ka_payment_intro_buyer_slide2_text, null, 0, 112), new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_buyer_intro_slide3, R.string.ka_payment_intro_buyer_slide3_headline, R.string.ka_payment_intro_buyer_button_done, R.string.ka_payment_intro_buyer_slide3_text_no_link, null, 0, 240));
        c = w.h(new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_seller_intro_slide4, R.string.ka_payment_intro_buyer_from_payment_badge_slide1_headline, R.string.ka_payment_intro_button_continue, R.string.ka_payment_intro_buyer_from_payment_badge_slide1_text, null, 0, 240), new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_credit_card, R.string.ka_payment_intro_seller_slide2_headline, R.string.ka_payment_intro_seller_from_nudging_button_done, R.string.ka_payment_intro_seller_from_nudging_slide2_text, null, 0, 240));
        ebk.ui.payment.intro.entities.a aVar = new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_chat, R.string.ka_payment_intro_seller_slide1_headline, R.string.ka_payment_intro_button_continue, R.string.ka_payment_intro_seller_slide1_text, null, 0, 240);
        i iVar2 = i.PAYMENT_SELLER_INFO;
        d = w.h(aVar, new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_seller_intro_slide2, R.string.ka_payment_intro_seller_slide2_headline, R.string.ka_payment_intro_button_continue, R.string.ka_payment_intro_seller_slide2_text, iVar2.getUrl(), R.string.ka_payment_intro_seller_slide2_link_text, 192), new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_seller_intro_slide3, R.string.ka_payment_intro_seller_slide3_headline, R.string.ka_payment_intro_seller_button_done, R.string.ka_payment_intro_seller_slide3_text, null, 0, 240));
        e = v.c(new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_seller_intro_slide3, R.string.ka_payment_intro_seller_from_settings_slide1_headline, R.string.ka_payment_intro_seller_from_settings_button_done, R.string.ka_payment_intro_seller_from_settings_slide1_text, iVar2.getUrl(), R.string.ka_payment_intro_seller_from_settings_slide1_link_text, 192));
        f = w.h(new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_seller_intro_slide4, R.string.ka_payment_intro_seller_from_my_ads_slide1_headline, R.string.ka_payment_intro_button_continue, R.string.ka_payment_intro_seller_from_my_ads_slide1_text, iVar2.getUrl(), R.string.ka_payment_intro_seller_from_my_ads_slide1_link_text, 192), new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_credit_card, R.string.ka_payment_intro_seller_from_nudging_slide2_headline, R.string.ka_payment_intro_seller_from_nudging_button_done, R.string.ka_payment_intro_seller_from_nudging_slide2_text, null, 0, 240));
        g = w.h(new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_seller_intro_slide4, R.string.ka_payment_intro_seller_from_post_ad_success_slide1_headline, R.string.ka_payment_intro_button_continue, R.string.ka_payment_intro_seller_from_post_ad_success_slide1_text, iVar2.getUrl(), R.string.ka_payment_intro_seller_from_post_ad_success_slide1_link_text, 192), new ebk.ui.payment.intro.entities.a(R.drawable.ka_payment_credit_card, R.string.ka_payment_intro_seller_from_nudging_slide2_headline, R.string.ka_payment_intro_seller_from_nudging_button_done, R.string.ka_payment_intro_seller_from_nudging_slide2_text, null, 0, 240));
    }
}
