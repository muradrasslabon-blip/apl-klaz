package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h2 {
    private static final /* synthetic */ h2[] $VALUES;
    public static final h2 ASCENDING;
    public static final h2 DESCENDING;

    static {
        h2 h2Var = new h2("ASCENDING", 0);
        ASCENDING = h2Var;
        h2 h2Var2 = new h2("DESCENDING", 1);
        DESCENDING = h2Var2;
        $VALUES = new h2[]{h2Var, h2Var2};
    }

    public static h2 valueOf(String str) {
        return (h2) Enum.valueOf(h2.class, str);
    }

    public static h2[] values() {
        return (h2[]) $VALUES.clone();
    }
}
