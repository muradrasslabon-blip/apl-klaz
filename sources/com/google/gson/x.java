package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x {
    private static final /* synthetic */ x[] $VALUES;
    public static final x ALLOW;
    public static final x BLOCK_ALL;
    public static final x BLOCK_INACCESSIBLE;
    public static final x INDECISIVE;

    static {
        x xVar = new x("ALLOW", 0);
        ALLOW = xVar;
        x xVar2 = new x("INDECISIVE", 1);
        INDECISIVE = xVar2;
        x xVar3 = new x("BLOCK_INACCESSIBLE", 2);
        BLOCK_INACCESSIBLE = xVar3;
        x xVar4 = new x("BLOCK_ALL", 3);
        BLOCK_ALL = xVar4;
        $VALUES = new x[]{xVar, xVar2, xVar3, xVar4};
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) $VALUES.clone();
    }
}
