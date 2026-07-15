package com.google.android.material.search;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    private static final /* synthetic */ j[] $VALUES;
    public static final j HIDDEN;
    public static final j HIDING;
    public static final j SHOWING;
    public static final j SHOWN;

    static {
        j jVar = new j("HIDING", 0);
        HIDING = jVar;
        j jVar2 = new j("HIDDEN", 1);
        HIDDEN = jVar2;
        j jVar3 = new j("SHOWING", 2);
        SHOWING = jVar3;
        j jVar4 = new j("SHOWN", 3);
        SHOWN = jVar4;
        $VALUES = new j[]{jVar, jVar2, jVar3, jVar4};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
