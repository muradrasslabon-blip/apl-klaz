package org.prebid.mobile.rendering.models;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class TrackingEvent$Events {
    private static final /* synthetic */ TrackingEvent$Events[] $VALUES;
    public static final TrackingEvent$Events CLICK;
    public static final TrackingEvent$Events DEFAULT;
    public static final TrackingEvent$Events IMPRESSION;
    public static final TrackingEvent$Events LOADED;

    static {
        TrackingEvent$Events trackingEvent$Events = new TrackingEvent$Events("DEFAULT", 0);
        DEFAULT = trackingEvent$Events;
        TrackingEvent$Events trackingEvent$Events2 = new TrackingEvent$Events("IMPRESSION", 1);
        IMPRESSION = trackingEvent$Events2;
        TrackingEvent$Events trackingEvent$Events3 = new TrackingEvent$Events("CLICK", 2);
        CLICK = trackingEvent$Events3;
        TrackingEvent$Events trackingEvent$Events4 = new TrackingEvent$Events("LOADED", 3);
        LOADED = trackingEvent$Events4;
        $VALUES = new TrackingEvent$Events[]{trackingEvent$Events, trackingEvent$Events2, trackingEvent$Events3, trackingEvent$Events4};
    }

    public static TrackingEvent$Events valueOf(String str) {
        return (TrackingEvent$Events) Enum.valueOf(TrackingEvent$Events.class, str);
    }

    public static TrackingEvent$Events[] values() {
        return (TrackingEvent$Events[]) $VALUES.clone();
    }
}
