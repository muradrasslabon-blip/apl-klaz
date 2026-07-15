package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w {
    private static final /* synthetic */ w[] $VALUES;
    public static final w DEFAULT;
    public static final w STRING;

    static {
        w wVar = new w() { // from class: com.google.gson.u
        };
        DEFAULT = wVar;
        w wVar2 = new w() { // from class: com.google.gson.v
        };
        STRING = wVar2;
        $VALUES = new w[]{wVar, wVar2};
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) $VALUES.clone();
    }
}
