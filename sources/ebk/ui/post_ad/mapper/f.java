package ebk.ui.post_ad.mapper;

import ebk.data.entities.models.ad.a8;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class f {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[a8.values().length];
        try {
            iArr[a8.FIXED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[a8.VB.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[a8.FREE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[a8.UNDEFINED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
        int[] iArr2 = new int[n.values().length];
        try {
            iArr2[n.V2.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[n.V1.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
        int[] iArr3 = new int[ebk.ui.post_ad.tracking.b.values().length];
        try {
            iArr3[ebk.ui.post_ad.tracking.b.ThumbsDownAdvertising.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[ebk.ui.post_ad.tracking.b.ThumbsDownTooGeneral.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[ebk.ui.post_ad.tracking.b.ThumbsDownIncorrect.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[ebk.ui.post_ad.tracking.b.ThumbsDownInaccurateDescription.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[ebk.ui.post_ad.tracking.b.ThumbsDownInappropriateTone.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[ebk.ui.post_ad.tracking.b.ThumbsDownOther.ordinal()] = 6;
        } catch (NoSuchFieldError unused12) {
        }
        c = iArr3;
    }
}
