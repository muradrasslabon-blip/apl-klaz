package com.microsoft.clarity.models;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    private static final /* synthetic */ k[] $VALUES;
    public static final k Balanced;
    public static final k Relaxed;
    public static final k Strict;

    static {
        k kVar = new k("Strict", 0);
        Strict = kVar;
        k kVar2 = new k("Balanced", 1);
        Balanced = kVar2;
        k kVar3 = new k("Relaxed", 2);
        Relaxed = kVar3;
        $VALUES = new k[]{kVar, kVar2, kVar3};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }
}
