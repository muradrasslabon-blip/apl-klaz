package ebk.ui.custom_views;

import ebk.ui.custom_views.EBKEmptyView;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[EBKEmptyView.a.values().length];
        try {
            iArr[EBKEmptyView.a.EMPTY_STATE_MY_ADS_NO_SEARCH_RESULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EBKEmptyView.a.EMPTY_STATE_MY_ADS_SEARCH_HINT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EBKEmptyView.a.EMPTY_STATE_MY_ADS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EBKEmptyView.a.EMPTY_STATE_OTHER_USER_ADS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EBKEmptyView.a.EMPTY_STATE_FAVORITES.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[EBKEmptyView.a.EMPTY_STATE_FOLLOWED_USERS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[EBKEmptyView.a.EMPTY_STATE_EASY_ANALYTICS.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[EBKEmptyView.a.EMPTY_STATE_SAVED_SEARCHES.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[EBKEmptyView.a.EMPTY_STATE_CONVERSATIONS.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[EBKEmptyView.a.EMPTY_STATE_NOTIFICATIONS.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[EBKEmptyView.a.ERROR_STATE_USER_ADS_SEARCH_FILTER.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[EBKEmptyView.a.ERROR_STATE_NO_NETWORK.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[EBKEmptyView.a.ERROR_STATE_GDPR.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[EBKEmptyView.a.ERROR_STATE_GLOBAL.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        a = iArr;
    }
}
