package ebk.ui.plp.vm;

import ebk.ui.plp.state.ProBookingBottomSheetState;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class g {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[ebk.data.entities.models.plp.k.values().length];
        try {
            iArr[ebk.data.entities.models.plp.k.PROCESSING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.data.entities.models.plp.k.FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ebk.data.entities.models.plp.k.TIMEOUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[ebk.data.entities.models.user_profile.i.values().length];
        try {
            iArr2[ebk.data.entities.models.user_profile.i.PRO_BASIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ebk.data.entities.models.user_profile.i.PRO_POWER.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ebk.data.entities.models.user_profile.i.PRO_PREMIUM.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
        int[] iArr3 = new int[ProBookingBottomSheetState.a.values().length];
        try {
            iArr3[ProBookingBottomSheetState.a.AdQuota.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[ProBookingBottomSheetState.a.Country.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[ProBookingBottomSheetState.a.CountryCode.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[ProBookingBottomSheetState.a.ProPackage.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[ProBookingBottomSheetState.a.Salutation.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
        c = iArr3;
    }
}
