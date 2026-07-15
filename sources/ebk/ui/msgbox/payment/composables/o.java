package ebk.ui.msgbox.payment.composables;

import ebk.data.entities.models.messagebox.u0;
import ebk.data.entities.models.payment.o7;
import ebk.data.entities.models.payment.w7;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class o {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[w7.values().length];
        try {
            iArr[w7.PRIMARY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[w7.TERTIARY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[w7.SECONDARY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[w7.GHOST.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[w7.CRITICAL.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[w7.UNKNOWN.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        a = iArr;
        int[] iArr2 = new int[u0.values().length];
        try {
            iArr2[u0.PAY_NOW_ACTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[u0.BUY_NOW_ACTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[u0.MAKE_OFFER_BUYER_ACTION.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[u0.RETRIEVE_SHIPPING_TRACKING_INFO_ACTION.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[u0.GENERATE_SHIPPING_LABEL_ACTION.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[u0.RETRIEVE_SHIPPING_LABEL_ACTION.ordinal()] = 6;
        } catch (NoSuchFieldError unused12) {
        }
        b = iArr2;
        int[] iArr3 = new int[o7.values().length];
        try {
            iArr3[o7.FULL_PROMOTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[o7.INTEGRATED.ordinal()] = 2;
        } catch (NoSuchFieldError unused14) {
        }
        c = iArr3;
    }
}
