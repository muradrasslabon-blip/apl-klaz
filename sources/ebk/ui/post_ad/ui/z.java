package ebk.ui.post_ad.ui;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class z {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ebk.ui.post_ad.state.view.bottom_sheets.f.values().length];
        try {
            iArr[ebk.ui.post_ad.state.view.bottom_sheets.f.PREVIEW_AD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.ui.post_ad.state.view.bottom_sheets.f.SAVE_DRAFT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ebk.ui.post_ad.state.view.bottom_sheets.f.DELETE_DRAFT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ebk.ui.post_ad.state.view.bottom_sheets.f.CONFIRM_DELETE_FIELDS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ebk.ui.post_ad.state.view.bottom_sheets.f.CONFIRM_DELETE_ALL.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
