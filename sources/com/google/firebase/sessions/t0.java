package com.google.firebase.sessions;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t0 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ t0[] $VALUES;
    public static final t0 FALLBACK;
    public static final t0 GENERAL;

    static {
        t0 t0Var = new t0("GENERAL", 0);
        GENERAL = t0Var;
        t0 t0Var2 = new t0("FALLBACK", 1);
        FALLBACK = t0Var2;
        t0[] t0VarArr = {t0Var, t0Var2};
        $VALUES = t0VarArr;
        $ENTRIES = new kotlin.enums.b(t0VarArr);
    }

    public static t0 valueOf(String str) {
        return (t0) Enum.valueOf(t0.class, str);
    }

    public static t0[] values() {
        return (t0[]) $VALUES.clone();
    }
}
