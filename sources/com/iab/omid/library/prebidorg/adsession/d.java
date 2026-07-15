package com.iab.omid.library.prebidorg.adsession;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    private static final /* synthetic */ d[] $VALUES;
    public static final d CLOSE_AD;
    public static final d NOT_VISIBLE;
    public static final d OTHER;
    public static final d VIDEO_CONTROLS;

    static {
        d dVar = new d("VIDEO_CONTROLS", 0);
        VIDEO_CONTROLS = dVar;
        d dVar2 = new d("CLOSE_AD", 1);
        CLOSE_AD = dVar2;
        d dVar3 = new d("NOT_VISIBLE", 2);
        NOT_VISIBLE = dVar3;
        d dVar4 = new d("OTHER", 3);
        OTHER = dVar4;
        $VALUES = new d[]{dVar, dVar2, dVar3, dVar4};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
