package ebk.ui.msgbox.messages.ui;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class p {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ebk.ui.msgbox.messages.entities.view.l.values().length];
        try {
            iArr[ebk.ui.msgbox.messages.entities.view.l.ME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.ui.msgbox.messages.entities.view.l.OTHER_PERSON.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
        int[] iArr2 = new int[ebk.ui.msgbox.messages.entities.view.m.values().length];
        try {
            iArr2[ebk.ui.msgbox.messages.entities.view.m.SENDING.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[ebk.ui.msgbox.messages.entities.view.m.FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        b = iArr2;
    }
}
