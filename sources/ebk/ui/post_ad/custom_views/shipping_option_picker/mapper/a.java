package ebk.ui.post_ad.custom_views.shipping_option_picker.mapper;

import ebk.ui.post_ad.custom_views.shipping_option_picker.state.ShippingOptionsPickerState;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ShippingOptionsPickerState.a.values().length];
        try {
            iArr[ShippingOptionsPickerState.a.SizeSelectionScreen.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ShippingOptionsPickerState.a.SuggestedAndNoShippingScreen.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ShippingOptionsPickerState.a.PackageTypeSelectionScreen.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
