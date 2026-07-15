package ebk.ui.user_targeting.ui.bottom_sheet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class f {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ebk.ui.user_targeting.state.a.values().length];
        try {
            iArr[ebk.ui.user_targeting.state.a.HOW_IT_WORKS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.ui.user_targeting.state.a.TYPE_SELECTION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ebk.ui.user_targeting.state.a.FOLLOWER_TARGETING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ebk.ui.user_targeting.state.a.FAVOURITE_TARGETING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ebk.ui.user_targeting.state.a.MESSAGE_INPUT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
