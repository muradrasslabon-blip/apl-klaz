package com.microsoft.clarity.helpers;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v {
    private static final /* synthetic */ v[] $VALUES;
    public static final v FORCE_MASK;
    public static final v MASK;
    public static final v UNMASK;

    static {
        v vVar = new v("MASK", 0);
        MASK = vVar;
        v vVar2 = new v("UNMASK", 1);
        UNMASK = vVar2;
        v vVar3 = new v("FORCE_MASK", 2);
        FORCE_MASK = vVar3;
        $VALUES = new v[]{vVar, vVar2, vVar3};
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) $VALUES.clone();
    }
}
