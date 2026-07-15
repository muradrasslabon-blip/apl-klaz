package ebk.ui.msgbox.messages.mapper;

import ebk.data.entities.models.ad.k7;
import ebk.data.entities.models.messagebox.s;
import ebk.data.entities.models.messagebox.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;

    static {
        int[] iArr = new int[z0.values().length];
        try {
            iArr[z0.PAYMENT_AND_SHIPPING_MESSAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[z0.NO_TYPE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[z0.MESSAGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[z0.INFO.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[z0.SYSTEM_MESSAGE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[z0.SYSTEM.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[z0.INTERACTION_RATING.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        a = iArr;
        int[] iArr2 = new int[s.values().length];
        try {
            iArr2[s.SENDING.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[s.FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[s.DELIVERED.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[s.SENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        b = iArr2;
        int[] iArr3 = new int[k7.values().length];
        try {
            iArr3[k7.PRIVATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[k7.COMMERCIAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        c = iArr3;
        int[] iArr4 = new int[ebk.ui.msgbox.messages.entities.chatbox_ai.a.values().length];
        try {
            iArr4[ebk.ui.msgbox.messages.entities.chatbox_ai.a.THINKING.ordinal()] = 1;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr4[ebk.ui.msgbox.messages.entities.chatbox_ai.a.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr4[ebk.ui.msgbox.messages.entities.chatbox_ai.a.NOT_AVAILABLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr4[ebk.ui.msgbox.messages.entities.chatbox_ai.a.COMPLETED.ordinal()] = 4;
        } catch (NoSuchFieldError unused17) {
        }
        d = iArr4;
    }
}
