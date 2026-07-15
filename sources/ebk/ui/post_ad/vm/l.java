package ebk.ui.post_ad.vm;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class l {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ebk.ui.post_ad.custom_views.hint_bottom_sheet.c.values().length];
        try {
            iArr[ebk.ui.post_ad.custom_views.hint_bottom_sheet.c.POSITIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.ui.post_ad.custom_views.hint_bottom_sheet.c.NEGATIVE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ebk.ui.post_ad.custom_views.hint_bottom_sheet.c.CLOSE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[ebk.ui.post_ad.entities.h.values().length];
        try {
            iArr2[ebk.ui.post_ad.entities.h.Title.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ebk.ui.post_ad.entities.h.Category.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ebk.ui.post_ad.entities.h.KareAddressInput.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ebk.ui.post_ad.entities.h.Attributes.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[ebk.ui.post_ad.entities.h.Description.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[ebk.ui.post_ad.entities.h.Shipping.ordinal()] = 6;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[ebk.ui.post_ad.entities.h.Price.ordinal()] = 7;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[ebk.ui.post_ad.entities.h.BuyNow.ordinal()] = 8;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[ebk.ui.post_ad.entities.h.Profile.ordinal()] = 9;
        } catch (NoSuchFieldError unused12) {
        }
        b = iArr2;
    }
}
