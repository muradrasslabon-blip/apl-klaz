package ebk.ui.payment.dispute.common.models;

import com.ebay.kleinanzeigen.R;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.messagebox.g0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements c {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b CANCEL_LABEL;
    public static final b CANCEL_TRX;
    public static final a Companion;
    public static final b GHOSTING;
    public static final b INR;
    public static final b ITEM_SOLD;
    public static final b MONEY_PLACEMENT;
    public static final b MORE_INFO;
    public static final b NO_VERIFICATION;
    public static final b ORDER_CANCEL;
    public static final b RETURN_PAYMENT;
    public static final b SHIPPING_PROMO;
    public static final b SNAD;
    public static final b UNINSURED_SHIPPING;
    public static final b WRONG_LABEL;
    private final boolean contactSellerEnabled;
    private final boolean contactToBuyerEnabled;
    private final boolean contactToCustomerServiceEnabled;
    private final int descriptionResId;
    private final String externalLinkDestination;
    private final Integer externalLinkTextResId;
    private final Integer inlineActionTextResId;
    private final String redirectionUrl;
    private final boolean refundTransactionEnabled;
    private final g0 role;
    private final int titleResId;

    private static final /* synthetic */ b[] $values() {
        return new b[]{MORE_INFO, CANCEL_TRX, ITEM_SOLD, NO_VERIFICATION, MONEY_PLACEMENT, CANCEL_LABEL, WRONG_LABEL, UNINSURED_SHIPPING, ORDER_CANCEL, INR, SNAD, RETURN_PAYMENT, SHIPPING_PROMO, GHOSTING};
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Integer numValueOf = Integer.valueOf(R.string.ka_payment_dispute_cancel_reason_seller_description_more_info_link);
        String url = ebk.i.PAYMENT_DISPUTE_FAQ_SELLER.getUrl();
        String url2 = ebk.i.URL_SECURE_PAYMENT.getUrl();
        g0 g0Var = g0.Seller;
        MORE_INFO = new b("MORE_INFO", 0, R.string.ka_payment_dispute_cancel_reason_seller_title_more_info, R.string.ka_payment_dispute_cancel_reason_seller_description_more_info, null, numValueOf, url, url2, g0Var, true, false, false, true, 772, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        Integer num = null;
        String str = null;
        String str2 = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        Object[] objArr = 0 == true ? 1 : 0;
        CANCEL_TRX = new b("CANCEL_TRX", 1, R.string.ka_payment_dispute_cancel_reason_seller_title_cancel_trx, R.string.ka_payment_dispute_cancel_reason_seller_description_cancel_trx, num, objArr, str, str2, g0Var, false, z, z2, z3, 956, defaultConstructorMarker);
        Object[] objArr2 = 0 == true ? 1 : 0;
        ITEM_SOLD = new b("ITEM_SOLD", 2, R.string.ka_payment_dispute_cancel_reason_seller_title_item_sold, R.string.ka_payment_dispute_cancel_reason_seller_description_item_sold, num, objArr2, str, str2, g0Var, true, z, z2, z3, 828, defaultConstructorMarker);
        int i = 956;
        boolean z4 = false;
        NO_VERIFICATION = new b("NO_VERIFICATION", 3, R.string.ka_payment_dispute_cancel_reason_seller_title_no_verification, R.string.ka_payment_dispute_cancel_reason_seller_description_no_verification, num, 0 == true ? 1 : 0, str, str2, g0Var, z4, z, z2, z3, i, defaultConstructorMarker);
        MONEY_PLACEMENT = new b("MONEY_PLACEMENT", 4, R.string.ka_payment_dispute_cancel_reason_seller_title_money_placement, R.string.ka_payment_dispute_cancel_reason_seller_description_money_placement, num, 0 == true ? 1 : 0, str, str2, g0Var, z4, z, z2, z3, i, defaultConstructorMarker);
        boolean z5 = false;
        Object[] objArr3 = 0 == true ? 1 : 0;
        CANCEL_LABEL = new b("CANCEL_LABEL", 5, R.string.ka_payment_dispute_cancel_reason_seller_title_cancel_label, R.string.ka_payment_dispute_cancel_reason_seller_description_cancel_label, num, objArr3, str, str2, g0Var, true, z, z2, z5, 1852, defaultConstructorMarker);
        boolean z6 = false;
        WRONG_LABEL = new b("WRONG_LABEL", 6, R.string.ka_payment_dispute_cancel_reason_seller_title_wrong_label, R.string.ka_payment_dispute_cancel_reason_seller_description_wrong_label, num, 0 == true ? 1 : 0, str, str2, g0Var, z6, z, z2, z5, 1980, defaultConstructorMarker);
        Object[] objArr4 = 0 == true ? 1 : 0;
        UNINSURED_SHIPPING = new b("UNINSURED_SHIPPING", 7, R.string.ka_payment_dispute_cancel_reason_seller_title_uninsured_shipping, R.string.ka_payment_dispute_cancel_reason_seller_description_uninsured_shipping, num, objArr4, str, str2, g0Var, z6, z, z2, true, 956, defaultConstructorMarker);
        g0 g0Var2 = g0.Buyer;
        String url3 = ebk.i.PAYMENT_HELP_CENTER_CANCEL_TRANSACTION.getUrl();
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        String str3 = null;
        boolean z7 = true;
        boolean z8 = false;
        Object[] objArr5 = 0 == true ? 1 : 0;
        ORDER_CANCEL = new b("ORDER_CANCEL", 8, R.string.ka_payment_dispute_cancel_reason_buyer_title_order_cancel, R.string.ka_payment_dispute_cancel_reason_buyer_description_order_cancel_text, objArr5, Integer.valueOf(R.string.ka_payment_dispute_cancel_reason_buyer_description_order_cancel_link), url3, str3, g0Var2, z, z7, false, z8, 1188, defaultConstructorMarker2);
        Integer num2 = null;
        String str4 = null;
        boolean z9 = true;
        INR = new b("INR", 9, R.string.ka_payment_dispute_cancel_reason_buyer_title_inr, R.string.ka_payment_dispute_cancel_reason_buyer_description_inr, Integer.valueOf(R.string.ka_payment_dispute_cancel_reason_buyer_description_inr_clickable_part), num2, str4, str3, g0Var2, z, z7, z9, z8, 1208, defaultConstructorMarker2);
        int i2 = 1212;
        Integer num3 = null;
        boolean z10 = false;
        SNAD = new b("SNAD", 10, R.string.ka_payment_dispute_cancel_reason_buyer_title_snad, R.string.ka_payment_dispute_cancel_reason_buyer_description_snad, num3, num2, str4, str3, g0Var2, z, z10, z9, z8, i2, defaultConstructorMarker2);
        boolean z11 = false;
        RETURN_PAYMENT = new b("RETURN_PAYMENT", 11, R.string.ka_payment_dispute_cancel_reason_buyer_title_return_payment, R.string.ka_payment_dispute_cancel_reason_buyer_description_return_payment, num3, num2, str4, str3, g0Var2, z, z10, z11, z8, i2, defaultConstructorMarker2);
        String url4 = ebk.i.PAYMENT_HELP_CENTER_FREE_SHIPPING.getUrl();
        boolean z12 = true;
        SHIPPING_PROMO = new b("SHIPPING_PROMO", 12, R.string.ka_payment_dispute_cancel_reason_buyer_title_shipping_promo, R.string.ka_payment_dispute_cancel_reason_buyer_description_shipping_promo, num3, Integer.valueOf(R.string.ka_payment_dispute_cancel_reason_buyer_description_shipping_promo_link), url4, str3, g0Var2, z, z12, z11, z8, 1188, defaultConstructorMarker2);
        GHOSTING = new b("GHOSTING", 13, R.string.ka_payment_dispute_cancel_reason_buyer_title_ghosting, R.string.ka_payment_dispute_cancel_reason_buyer_description_ghosting, Integer.valueOf(R.string.ka_payment_dispute_cancel_reason_buyer_description_ghosting_clickable_part), null, null, str3, g0Var2, z, z12, true, z8, 1208, defaultConstructorMarker2);
        b[] bVarArr$values = $values();
        $VALUES = bVarArr$values;
        $ENTRIES = io.ktor.http.g0.d(bVarArr$values);
        Companion = new a();
    }

    public /* synthetic */ b(String str, int i, int i2, int i3, Integer num, Integer num2, String str2, String str3, g0 g0Var, boolean z, boolean z2, boolean z3, boolean z4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, i3, (i4 & 4) != 0 ? null : num, (i4 & 8) != 0 ? null : num2, (i4 & 16) != 0 ? null : str2, (i4 & 32) != 0 ? null : str3, g0Var, (i4 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? false : z, (i4 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? false : z2, (i4 & 512) != 0 ? false : z3, (i4 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? false : z4);
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public boolean getContactSellerEnabled() {
        return this.contactSellerEnabled;
    }

    public boolean getContactToBuyerEnabled() {
        return this.contactToBuyerEnabled;
    }

    public boolean getContactToCustomerServiceEnabled() {
        return this.contactToCustomerServiceEnabled;
    }

    public int getDescriptionResId() {
        return this.descriptionResId;
    }

    public final String getExternalLinkDestination() {
        return this.externalLinkDestination;
    }

    public final Integer getExternalLinkTextResId() {
        return this.externalLinkTextResId;
    }

    public Integer getInlineActionTextResId() {
        return this.inlineActionTextResId;
    }

    public String getRedirectionUrl() {
        return this.redirectionUrl;
    }

    public boolean getRefundTransactionEnabled() {
        return this.refundTransactionEnabled;
    }

    public g0 getRole() {
        return this.role;
    }

    @Override // ebk.ui.payment.dispute.common.models.c
    public int getTitleResId() {
        return this.titleResId;
    }

    private b(String str, int i, int i2, int i3, Integer num, Integer num2, String str2, String str3, g0 g0Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.titleResId = i2;
        this.descriptionResId = i3;
        this.inlineActionTextResId = num;
        this.externalLinkTextResId = num2;
        this.externalLinkDestination = str2;
        this.redirectionUrl = str3;
        this.role = g0Var;
        this.contactToBuyerEnabled = z;
        this.contactSellerEnabled = z2;
        this.contactToCustomerServiceEnabled = z3;
        this.refundTransactionEnabled = z4;
    }
}
