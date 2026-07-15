package ebk.ui.msgbox.conversations;

import androidx.lifecycle.r1;
import ebk.ui.auth.authentication.account_selection_bottom_sheet.d;
import ebk.ui.payment.accept_seller_offer.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, int i) {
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
                return (r1) ((d) obj).invoke();
            case 1:
                return (ebk.ui.msgbox.user_rating.block_user.d) obj;
            case 2:
                return (r1) ((b) obj).invoke();
            case 3:
                return (ebk.ui.msgbox.user_rating.bottom_sheet.d) obj;
            case 4:
                return (r1) ((b) obj).invoke();
            case 5:
                return (ebk.ui.my_ads.private_profile_badge_info.d) obj;
            case 6:
                return (r1) ((b) obj).invoke();
            case 7:
                return (ebk.ui.my_ads.showcase.c) obj;
            case 8:
                return (r1) ((b) obj).invoke();
            case 9:
                return (ebk.ui.my_ads.sold_celebration.d) obj;
            case 10:
                return (r1) ((b) obj).invoke();
            case 11:
                return (ebk.ui.payment.accept_buyer_offer.b) obj;
            case 12:
                return (r1) ((b) obj).invoke();
            case 13:
                return (g) obj;
            case 14:
                return (r1) ((b) obj).invoke();
            case 15:
                return (ebk.ui.payment.address_picker.address_picker.b) obj;
            case 16:
                return (r1) ((b) obj).invoke();
            case 17:
                return (ebk.ui.payment.bank_transfer_confirmation.b) obj;
            case 18:
                return (r1) ((b) obj).invoke();
            case 19:
                return (ebk.ui.payment.buy_now.reject_buy_now.g) obj;
            case 20:
                return (r1) ((b) obj).invoke();
            case 21:
                return (ebk.ui.payment.buy_now.reject_reasons_bottom_sheet.d) obj;
            case 22:
                return (r1) ((b) obj).invoke();
            case 23:
                return (ebk.ui.payment.cancel_reasons_bottom_sheet.b) obj;
            case 24:
                return (r1) ((b) obj).invoke();
            case 25:
                return (ebk.ui.payment.cancel_seller_offer.g) obj;
            case 26:
                return (r1) ((b) obj).invoke();
            case 27:
                return (ebk.ui.payment.item_received.c) obj;
            case 28:
                return (r1) ((b) obj).invoke();
            default:
                return (ebk.ui.payment.item_send.c) obj;
        }
    }
}
