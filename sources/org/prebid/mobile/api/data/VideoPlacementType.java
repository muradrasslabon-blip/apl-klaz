package org.prebid.mobile.api.data;

import org.prebid.mobile.rendering.models.PlacementType;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public enum VideoPlacementType {
    IN_BANNER(2),
    IN_ARTICLE(3),
    IN_FEED(4);

    private final int value;

    VideoPlacementType(int i) {
        this.value = i;
    }

    public static PlacementType a(VideoPlacementType videoPlacementType) {
        if (videoPlacementType == null) {
            return PlacementType.UNDEFINED;
        }
        for (PlacementType placementType : PlacementType.values()) {
            if (placementType.a() == videoPlacementType.value) {
                return placementType;
            }
        }
        return PlacementType.UNDEFINED;
    }

    public static VideoPlacementType b(int i) {
        for (VideoPlacementType videoPlacementType : values()) {
            if (videoPlacementType.value == i) {
                return videoPlacementType;
            }
        }
        return null;
    }
}
