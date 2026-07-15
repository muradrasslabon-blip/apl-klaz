package com.microsoft.clarity.models;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {
    private static final /* synthetic */ j[] $VALUES;
    public static final j Debug;
    public static final j Error;
    public static final j Info;
    public static final j None;
    public static final j Verbose;
    public static final j Warning;

    static {
        j jVar = new j("Verbose", 0);
        Verbose = jVar;
        j jVar2 = new j("Debug", 1);
        Debug = jVar2;
        j jVar3 = new j("Info", 2);
        Info = jVar3;
        j jVar4 = new j("Warning", 3);
        Warning = jVar4;
        j jVar5 = new j("Error", 4);
        Error = jVar5;
        j jVar6 = new j("None", 5);
        None = jVar6;
        $VALUES = new j[]{jVar, jVar2, jVar3, jVar4, jVar5, jVar6};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
