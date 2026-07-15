package com.airbnb.lottie.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    private static final /* synthetic */ j[] $VALUES;
    public static final j BITMAP;
    public static final j DIRECT;
    public static final j RENDER_NODE;
    public static final j SAVE_LAYER;

    static {
        j jVar = new j("DIRECT", 0);
        DIRECT = jVar;
        j jVar2 = new j("SAVE_LAYER", 1);
        SAVE_LAYER = jVar2;
        j jVar3 = new j("BITMAP", 2);
        BITMAP = jVar3;
        j jVar4 = new j("RENDER_NODE", 3);
        RENDER_NODE = jVar4;
        $VALUES = new j[]{jVar, jVar2, jVar3, jVar4};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
