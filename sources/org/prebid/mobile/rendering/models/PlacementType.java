package org.prebid.mobile.rendering.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public enum PlacementType {
    UNDEFINED(-1),
    IN_BANNER(2),
    IN_ARTICLE(3),
    IN_FEED(4),
    INTERSTITIAL(5);

    private final int value;

    PlacementType(int i) {
        this.value = i;
    }

    public final int a() {
        return this.value;
    }
}
