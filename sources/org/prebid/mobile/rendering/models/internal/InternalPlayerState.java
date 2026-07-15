package org.prebid.mobile.rendering.models.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class InternalPlayerState {
    private static final /* synthetic */ InternalPlayerState[] $VALUES;
    public static final InternalPlayerState EXPANDED;
    public static final InternalPlayerState FULLSCREEN;
    public static final InternalPlayerState NORMAL;

    static {
        InternalPlayerState internalPlayerState = new InternalPlayerState("NORMAL", 0);
        NORMAL = internalPlayerState;
        InternalPlayerState internalPlayerState2 = new InternalPlayerState("EXPANDED", 1);
        EXPANDED = internalPlayerState2;
        InternalPlayerState internalPlayerState3 = new InternalPlayerState("FULLSCREEN", 2);
        FULLSCREEN = internalPlayerState3;
        $VALUES = new InternalPlayerState[]{internalPlayerState, internalPlayerState2, internalPlayerState3};
    }

    public static InternalPlayerState valueOf(String str) {
        return (InternalPlayerState) Enum.valueOf(InternalPlayerState.class, str);
    }

    public static InternalPlayerState[] values() {
        return (InternalPlayerState[]) $VALUES.clone();
    }
}
