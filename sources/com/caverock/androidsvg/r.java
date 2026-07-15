package com.caverock.androidsvg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r {
    private static final /* synthetic */ r[] $VALUES;
    public static final r Document;
    public static final r RenderOptions;

    static {
        r rVar = new r("Document", 0);
        Document = rVar;
        r rVar2 = new r("RenderOptions", 1);
        RenderOptions = rVar2;
        $VALUES = new r[]{rVar, rVar2};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }
}
