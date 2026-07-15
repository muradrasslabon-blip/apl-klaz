package ebk.ui.custom_views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.ebay.kleinanzeigen.R;
import io.ktor.http.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class EBKEmptyView extends LinearLayout {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a EMPTY_STATE_MY_ADS = new a("EMPTY_STATE_MY_ADS", 0);
        public static final a EMPTY_STATE_MY_ADS_NO_SEARCH_RESULT = new a("EMPTY_STATE_MY_ADS_NO_SEARCH_RESULT", 1);
        public static final a EMPTY_STATE_MY_ADS_SEARCH_HINT = new a("EMPTY_STATE_MY_ADS_SEARCH_HINT", 2);
        public static final a EMPTY_STATE_OTHER_USER_ADS = new a("EMPTY_STATE_OTHER_USER_ADS", 3);
        public static final a EMPTY_STATE_FAVORITES = new a("EMPTY_STATE_FAVORITES", 4);
        public static final a EMPTY_STATE_FOLLOWED_USERS = new a("EMPTY_STATE_FOLLOWED_USERS", 5);
        public static final a EMPTY_STATE_SAVED_SEARCHES = new a("EMPTY_STATE_SAVED_SEARCHES", 6);
        public static final a EMPTY_STATE_CONVERSATIONS = new a("EMPTY_STATE_CONVERSATIONS", 7);
        public static final a EMPTY_STATE_NOTIFICATIONS = new a("EMPTY_STATE_NOTIFICATIONS", 8);
        public static final a EMPTY_STATE_EASY_ANALYTICS = new a("EMPTY_STATE_EASY_ANALYTICS", 9);
        public static final a ERROR_STATE_NO_NETWORK = new a("ERROR_STATE_NO_NETWORK", 10);
        public static final a ERROR_STATE_GDPR = new a("ERROR_STATE_GDPR", 11);
        public static final a ERROR_STATE_GLOBAL = new a("ERROR_STATE_GLOBAL", 12);
        public static final a ERROR_STATE_USER_ADS_SEARCH_FILTER = new a("ERROR_STATE_USER_ADS_SEARCH_FILTER", 13);

        private static final /* synthetic */ a[] $values() {
            return new a[]{EMPTY_STATE_MY_ADS, EMPTY_STATE_MY_ADS_NO_SEARCH_RESULT, EMPTY_STATE_MY_ADS_SEARCH_HINT, EMPTY_STATE_OTHER_USER_ADS, EMPTY_STATE_FAVORITES, EMPTY_STATE_FOLLOWED_USERS, EMPTY_STATE_SAVED_SEARCHES, EMPTY_STATE_CONVERSATIONS, EMPTY_STATE_NOTIFICATIONS, EMPTY_STATE_EASY_ANALYTICS, ERROR_STATE_NO_NETWORK, ERROR_STATE_GDPR, ERROR_STATE_GLOBAL, ERROR_STATE_USER_ADS_SEARCH_FILTER};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = g0.d(aVarArr$values);
        }

        private a(String str, int i) {
        }

        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EBKEmptyView(Context context) {
        this(context, null, 6, 0);
        context.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0238  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(ebk.ui.custom_views.EBKEmptyView r8, ebk.ui.custom_views.EBKEmptyView.a r9, android.view.View.OnClickListener r10, android.view.View.OnClickListener r11, int r12) {
        /*
            Method dump skipped, instruction units count: 694
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.ui.custom_views.EBKEmptyView.a(ebk.ui.custom_views.EBKEmptyView, ebk.ui.custom_views.EBKEmptyView$a, android.view.View$OnClickListener, android.view.View$OnClickListener, int):void");
    }

    public static int b(a aVar) {
        switch (ebk.ui.custom_views.a.a[aVar.ordinal()]) {
            case 3:
                return R.raw.ka_anim_no_ads;
            case 4:
            case 11:
                return R.raw.ka_anim_followed_no_ads;
            case 5:
                return R.raw.ka_anim_saved_items;
            case 6:
            case 7:
                return R.raw.ka_anim_follow_user;
            case 8:
                return R.raw.ka_anim_saved_searches;
            case 9:
                return R.raw.ka_anim_messages;
            case 10:
                return R.raw.ka_anim_notification;
            default:
                return R.raw.ka_anim_no_internet;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EBKEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EBKEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }

    public /* synthetic */ EBKEmptyView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
