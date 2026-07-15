package com.microsoft.clarity.models.display.paints.loopers;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ d[] $VALUES;
    public static final d LayerDrawLooper;

    static {
        d dVar = new d("LayerDrawLooper", 0);
        LayerDrawLooper = dVar;
        $VALUES = new d[]{dVar};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
