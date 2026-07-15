package ebk.ui.payment.item_send;

import androidx.lifecycle.r1;
import ebk.ui.payment.kyc.bottom_sheet.f;
import ebk.ui.payment.offer.make_offer_success.d;
import ebk.ui.payment.offer.shipping_provider_selection.e;
import ebk.ui.payment.offer_flow_info.fragment.i;
import ebk.ui.payment.shipping_label.seller_address.j;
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
                return (r1) ((ebk.ui.msgbox.conversations.b) obj).invoke();
            case 1:
                return (f) obj;
            case 2:
                return (r1) ((b) obj).invoke();
            case 3:
                return (d) obj;
            case 4:
                return (r1) ((b) obj).invoke();
            case 5:
                return (e) obj;
            case 6:
                return (r1) ((b) obj).invoke();
            case 7:
                return (i) obj;
            case 8:
                return (r1) ((b) obj).invoke();
            case 9:
                return (ebk.ui.payment.payment_overview.payment_checkout.payment_method_selector.d) obj;
            case 10:
                return (r1) ((b) obj).invoke();
            case 11:
                return (ebk.ui.payment.payment_overview.payment_checkout.shipping_provider.d) obj;
            case 12:
                return (r1) ((b) obj).invoke();
            case 13:
                return (ebk.ui.payment.promotion.payment_promotion_info.b) obj;
            case 14:
                return (r1) ((b) obj).invoke();
            case 15:
                return (ebk.ui.payment.promotion.voucher_info.b) obj;
            case 16:
                return (r1) ((b) obj).invoke();
            case 17:
                return (ebk.ui.payment.refund_transaction.c) obj;
            case 18:
                return (r1) ((b) obj).invoke();
            case 19:
                return (ebk.ui.payment.seller_offer.i) obj;
            case 20:
                return (r1) ((b) obj).invoke();
            case 21:
                return (ebk.ui.payment.shipping_label.qr_code.b) obj;
            case 22:
                return (r1) ((b) obj).invoke();
            case 23:
                return (j) obj;
            case 24:
                return (r1) ((b) obj).invoke();
            case 25:
                return (ebk.ui.payment.status2.track_and_trace.a) obj;
            case 26:
                return (r1) ((b) obj).invoke();
            case 27:
                return (r1) ((ebk.ui.plp.c) obj).invoke();
            case 28:
                return (ebk.ui.post_ad.ad_capping_dialog.d) obj;
            default:
                return (r1) ((b) obj).invoke();
        }
    }
}
