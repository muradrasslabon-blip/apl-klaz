package ebk.ui.auth.authentication.account_selection_bottom_sheet;

import androidx.compose.animation.b0;
import androidx.lifecycle.r1;
import ebk.ui.bottom_nav.favorites.BottomNavFavoritesFragment;
import ebk.ui.bottom_nav.home.HomeFragment;
import ebk.ui.bottom_nav.srp.BottomNavSrpFragment;
import ebk.ui.c2b_realestate.sell.RealestateC2bFragment;
import ebk.ui.msgbox.conversations.ConversationsFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends p implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, int i) {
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
                return (r1) ((b0) obj).invoke();
            case 1:
                return (ebk.ui.book_features.article_info.b) obj;
            case 2:
                return (r1) ((d) obj).invoke();
            case 3:
                return (BottomNavFavoritesFragment) obj;
            case 4:
                return (r1) ((d) obj).invoke();
            case 5:
                return (HomeFragment) obj;
            case 6:
                return (r1) ((d) obj).invoke();
            case 7:
                return (BottomNavSrpFragment) obj;
            case 8:
                return (r1) ((d) obj).invoke();
            case 9:
                return (ebk.ui.bottom_sheets.b) obj;
            case 10:
                return (r1) ((d) obj).invoke();
            case 11:
                return (RealestateC2bFragment) obj;
            case 12:
                return (r1) ((d) obj).invoke();
            case 13:
                return (ebk.ui.category.category_bottom_sheet.d) obj;
            case 14:
                return (r1) ((d) obj).invoke();
            case 15:
                return (ebk.ui.ces.b) obj;
            case 16:
                return (r1) ((d) obj).invoke();
            case 17:
                return (ebk.ui.custom_views.datepicker2.f) obj;
            case 18:
                return (r1) ((d) obj).invoke();
            case 19:
                return (ebk.ui.dialogs.b) obj;
            case 20:
                return (r1) ((d) obj).invoke();
            case 21:
                return (ebk.ui.dialogs.fraud_protection.f) obj;
            case 22:
                return (r1) ((d) obj).invoke();
            case 23:
                return (ebk.ui.followed_users.f) obj;
            case 24:
                return (r1) ((d) obj).invoke();
            case 25:
                return (ebk.ui.help.customer_support.category_bottom_sheet.d) obj;
            case 26:
                return (r1) ((d) obj).invoke();
            case 27:
                return (ebk.ui.image_gallery.b) obj;
            case 28:
                return (r1) ((d) obj).invoke();
            default:
                return (ConversationsFragment) obj;
        }
    }
}
