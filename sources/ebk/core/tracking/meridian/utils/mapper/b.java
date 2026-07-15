package ebk.core.tracking.meridian.utils.mapper;

import ebk.data.entities.models.ad.a8;
import ebk.data.entities.models.ad.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class b {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[q0.values().length];
        try {
            iArr[q0.AD_SOURCE_ID_OPENIMMO.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[q0.AD_SOURCE_ID_DESKTOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[q0.AD_SOURCE_ID_MOBILE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[q0.AD_SOURCE_ID_MEINE_STADT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[q0.AD_SOURCE_ID_IPHONE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[q0.AD_SOURCE_ID_ANDROID.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[q0.AD_SOURCE_ID_CHIEF.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[q0.AD_SOURCE_ID_SELLANIZER.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        a = iArr;
        int[] iArr2 = new int[a8.values().length];
        try {
            iArr2[a8.FIXED.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[a8.FREE.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[a8.VB.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        b = iArr2;
    }
}
