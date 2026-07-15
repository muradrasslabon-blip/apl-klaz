package ebk.ui.search2.srp.entities.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ w0[] $VALUES;
    public static final w0 Location = new w0("Location", 0);
    public static final w0 Price = new w0("Price", 1);
    public static final w0 Category = new w0("Category", 2);
    public static final w0 OnlyBuyNow = new w0("OnlyBuyNow", 3);
    public static final w0 AttributeEnum = new w0("AttributeEnum", 4);
    public static final w0 AttributeRange = new w0("AttributeRange", 5);
    public static final w0 AttributeDate = new w0("AttributeDate", 6);
    public static final w0 OfferType = new w0("OfferType", 7);
    public static final w0 PosterType = new w0("PosterType", 8);
    public static final w0 ShippingCarrierType = new w0("ShippingCarrierType", 9);
    public static final w0 GlobalShippingType = new w0("GlobalShippingType", 10);
    public static final w0 ClickableOptions = new w0("ClickableOptions", 11);

    private static final /* synthetic */ w0[] $values() {
        return new w0[]{Location, Price, Category, OnlyBuyNow, AttributeEnum, AttributeRange, AttributeDate, OfferType, PosterType, ShippingCarrierType, GlobalShippingType, ClickableOptions};
    }

    static {
        w0[] w0VarArr$values = $values();
        $VALUES = w0VarArr$values;
        $ENTRIES = io.ktor.http.g0.d(w0VarArr$values);
    }

    private w0(String str, int i) {
    }

    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static w0 valueOf(String str) {
        return (w0) Enum.valueOf(w0.class, str);
    }

    public static w0[] values() {
        return (w0[]) $VALUES.clone();
    }
}
