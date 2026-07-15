package org.prebid.mobile.rendering.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public enum AdPosition {
    UNDEFINED(-1),
    UNKNOWN(0),
    ABOVE_THE_FOLD(1),
    LOCKED(2),
    BELOW_THE_FOLD(3),
    HEADER(4),
    FOOTER(5),
    SIDEBAR(6),
    FULLSCREEN(7);

    private final int value;

    AdPosition(int i) {
        this.value = i;
    }

    public final int a() {
        return this.value;
    }
}
