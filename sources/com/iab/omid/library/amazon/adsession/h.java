package com.iab.omid.library.amazon.adsession;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    private static final /* synthetic */ h[] $VALUES;
    public static final h CLOSE_AD;
    public static final h NOT_VISIBLE;
    public static final h OTHER;
    public static final h VIDEO_CONTROLS;

    static {
        h hVar = new h("VIDEO_CONTROLS", 0);
        VIDEO_CONTROLS = hVar;
        h hVar2 = new h("CLOSE_AD", 1);
        CLOSE_AD = hVar2;
        h hVar3 = new h("NOT_VISIBLE", 2);
        NOT_VISIBLE = hVar3;
        h hVar4 = new h("OTHER", 3);
        OTHER = hVar4;
        $VALUES = new h[]{hVar, hVar2, hVar3, hVar4};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}
