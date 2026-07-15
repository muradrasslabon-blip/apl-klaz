package ebk.ui.watchlist.mapper;

import ebk.ui.custom_views.EBKEmptyView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[EBKEmptyView.a.values().length];
        try {
            iArr[EBKEmptyView.a.ERROR_STATE_NO_NETWORK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EBKEmptyView.a.EMPTY_STATE_FAVORITES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
