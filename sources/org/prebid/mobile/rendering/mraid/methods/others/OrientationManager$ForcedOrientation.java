package org.prebid.mobile.rendering.mraid.methods.others;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public enum OrientationManager$ForcedOrientation {
    portrait(1),
    landscape(0),
    none(-1);

    private final int activityInfoOrientation;

    OrientationManager$ForcedOrientation(int i) {
        this.activityInfoOrientation = i;
    }

    public final int a() {
        return this.activityInfoOrientation;
    }
}
