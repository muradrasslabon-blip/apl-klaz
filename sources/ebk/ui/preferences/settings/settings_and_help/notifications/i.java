package ebk.ui.preferences.settings.settings_and_help.notifications;

import androidx.lifecycle.r1;
import ebk.ui.user_profile.ads.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends p implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(Object obj, int i) {
        super(0);
        this.b = i;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                return (NotificationsFragment) obj;
            case 1:
                return (r1) ((i) obj).invoke();
            case 2:
                return (ebk.ui.preferences.settings.settings_and_help.payment_settings.f) obj;
            case 3:
                return (r1) ((i) obj).invoke();
            case 4:
                return (ebk.ui.preferences.settings.settings_and_help.payment_settings.change_iban.a) obj;
            case 5:
                return (r1) ((i) obj).invoke();
            case 6:
                return (ebk.ui.preferences.settings.settings_and_help.profile_information.g) obj;
            case 7:
                return (r1) ((i) obj).invoke();
            case 8:
                return (ebk.ui.preferences.settings.settings_and_help.profile_information.change_username_bottom_sheet.f) obj;
            case 9:
                return (r1) ((i) obj).invoke();
            case 10:
                return (ebk.ui.preferences.settings.settings_and_help.returns_warranty.returns.return_condition.c) obj;
            case 11:
                return (r1) ((i) obj).invoke();
            case 12:
                return (ebk.ui.pro_features.b) obj;
            case 13:
                return (r1) ((i) obj).invoke();
            case 14:
                return (ebk.ui.push_opt_in.bottom_sheet.d) obj;
            case 15:
                return (r1) ((i) obj).invoke();
            case 16:
                return (ebk.ui.rate_app.c) obj;
            case 17:
                return (r1) ((i) obj).invoke();
            case 18:
                return (ebk.ui.saved_searches.h) obj;
            case 19:
                return (r1) ((i) obj).invoke();
            case 20:
                return (ebk.ui.search2.re_search_entry.b) obj;
            case 21:
                return (r1) ((i) obj).invoke();
            case 22:
                return (ebk.ui.search2.srp.custom_views.sort_hint.b) obj;
            case 23:
                return (r1) ((i) obj).invoke();
            case 24:
                return (ebk.ui.similar_ads.e) obj;
            case 25:
                return (r1) ((i) obj).invoke();
            case 26:
                return (r1) ((ebk.ui.user_profile.about.e) obj).invoke();
            case 27:
                return (ebk.ui.user_profile.ads.h) obj;
            case 28:
                return (r1) ((i) obj).invoke();
            default:
                return (m) obj;
        }
    }
}
