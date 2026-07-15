package ebk.core.tracking.kameleoon;

import ebk.core.tracking.meridian.constants.f;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[f.values().length];
        try {
            iArr[f.VIP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[f.ResultsBrowse.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[f.ResultsSearch.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[ebk.core.tracking.meridian.constants.b.values().length];
        try {
            iArr2[ebk.core.tracking.meridian.constants.b.PostAdFreeSuccess.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ebk.core.tracking.meridian.constants.b.PostAdPaidSuccess.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ebk.core.tracking.meridian.constants.b.R2SPhoneBegin.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ebk.core.tracking.meridian.constants.b.R2SEmailSuccess.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[ebk.core.tracking.meridian.constants.b.P2PBuyNowSuccess.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[ebk.core.tracking.meridian.constants.b.P2PPaymentOfferSuccess.ordinal()] = 6;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[ebk.core.tracking.meridian.constants.b.P2PPaymentComposedOfferSuccess.ordinal()] = 7;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[ebk.core.tracking.meridian.constants.b.SaveSearchSuccess.ordinal()] = 8;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[ebk.core.tracking.meridian.constants.b.SubscriptionBookingBegin.ordinal()] = 9;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[ebk.core.tracking.meridian.constants.b.BookingFormSuccess.ordinal()] = 10;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr2[ebk.core.tracking.meridian.constants.b.UserRegistrationBegin.ordinal()] = 11;
        } catch (NoSuchFieldError unused14) {
        }
        b = iArr2;
    }
}
