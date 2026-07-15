package com.airbnb.lottie;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static final /* synthetic */ g[] $VALUES;
    public static final g PLAY_OPTION;
    public static final g SET_ANIMATION;
    public static final g SET_IMAGE_ASSETS;
    public static final g SET_PROGRESS;
    public static final g SET_REPEAT_COUNT;
    public static final g SET_REPEAT_MODE;

    static {
        g gVar = new g("SET_ANIMATION", 0);
        SET_ANIMATION = gVar;
        g gVar2 = new g("SET_PROGRESS", 1);
        SET_PROGRESS = gVar2;
        g gVar3 = new g("SET_REPEAT_MODE", 2);
        SET_REPEAT_MODE = gVar3;
        g gVar4 = new g("SET_REPEAT_COUNT", 3);
        SET_REPEAT_COUNT = gVar4;
        g gVar5 = new g("SET_IMAGE_ASSETS", 4);
        SET_IMAGE_ASSETS = gVar5;
        g gVar6 = new g("PLAY_OPTION", 5);
        PLAY_OPTION = gVar6;
        $VALUES = new g[]{gVar, gVar2, gVar3, gVar4, gVar5, gVar6};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
