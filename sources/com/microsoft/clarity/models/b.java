package com.microsoft.clarity.models;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final /* synthetic */ b[] $VALUES;
    public static final b Image;
    public static final b Typeface;
    public static final b Unsupported;
    public static final b Web;

    static {
        b bVar = new b("Unsupported", 0);
        Unsupported = bVar;
        b bVar2 = new b("Image", 1);
        Image = bVar2;
        b bVar3 = new b("Typeface", 2);
        Typeface = bVar3;
        b bVar4 = new b("Web", 3);
        Web = bVar4;
        $VALUES = new b[]{bVar, bVar2, bVar3, bVar4};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
