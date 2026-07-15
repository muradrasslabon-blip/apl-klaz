package com.android.volley;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final /* synthetic */ e[] $VALUES;
    public static final e HIGH;
    public static final e IMMEDIATE;
    public static final e LOW;
    public static final e NORMAL;

    static {
        e eVar = new e("LOW", 0);
        LOW = eVar;
        e eVar2 = new e("NORMAL", 1);
        NORMAL = eVar2;
        e eVar3 = new e("HIGH", 2);
        HIGH = eVar3;
        e eVar4 = new e("IMMEDIATE", 3);
        IMMEDIATE = eVar4;
        $VALUES = new e[]{eVar, eVar2, eVar3, eVar4};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
