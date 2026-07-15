package ebk.ui.flag.done.vm;

import androidx.transition.l0;
import com.ebay.kleinanzeigen.R;
import ebk.ui.flag.k;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static ebk.ui.flag.done.state.a a(k kVar, boolean z) {
        kVar.getClass();
        int i = e.a[kVar.ordinal()];
        int i2 = R.string.ka_flag_ad_toolbar_title;
        if (i == 1) {
            if (!z) {
                i2 = R.string.ka_flag_ad_done_toolbar_title;
            }
            return new ebk.ui.flag.done.state.a(i2, z ? R.string.ka_flag_ad_done_section1_title_multistep : R.string.ka_flag_ad_done_section1_title, z ? R.string.ka_flag_ad_done_section1_body_multistep : R.string.ka_flag_ad_done_section1_body, R.string.ka_flag_ad_done_section2_header, z ? R.string.ka_flag_ad_done_section2_title_multistep : R.string.ka_flag_ad_done_section2_title, R.string.ka_flag_ad_done_section2_title_link, z ? R.string.ka_flag_ad_done_section2_body_multistep : R.string.ka_flag_ad_done_section2_body, z, R.string.ka_flag_step_progress_ad);
        }
        if (i != 2) {
            l0.r();
            return null;
        }
        if (!z) {
            i2 = R.string.ka_flag_conversation_done_toolbar_title;
        }
        return new ebk.ui.flag.done.state.a(i2, z ? R.string.ka_flag_conversation_done_section1_title_multistep : R.string.ka_flag_conversation_done_section1_title, z ? R.string.ka_flag_conversation_done_section1_body_multistep : R.string.ka_flag_conversation_done_section1_body, R.string.ka_flag_conversation_done_section2_header, z ? R.string.ka_flag_conversation_done_section2_title_multistep : R.string.ka_flag_conversation_done_section2_title, R.string.ka_flag_conversation_done_section2_title_link, z ? R.string.ka_flag_conversation_done_section2_body_multistep : R.string.ka_flag_conversation_done_section2_body, z, R.string.ka_flag_step_progress_conversation);
    }
}
