package com.microsoft.clarity.models.display.paints.colorfilters;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ b[] $VALUES;
    public static final b MatrixColorFilter;
    public static final b ModeColorFilter;

    static {
        b bVar = new b("ModeColorFilter", 0);
        ModeColorFilter = bVar;
        b bVar2 = new b("MatrixColorFilter", 1);
        MatrixColorFilter = bVar2;
        $VALUES = new b[]{bVar, bVar2};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
