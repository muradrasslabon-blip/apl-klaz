package com.cyberfend.cyfsecurity;

import tSRLqt.j1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static final e CONSOLE;
    public static final e EXCEPTION;
    public static final e NONE;
    private static final /* synthetic */ e[] NTHfZX;

    static {
        e eVar = new e(j1.a("oRVJ"), 0);
        NONE = eVar;
        e eVar2 = new e(j1.a("bRV\\zNd"), 1);
        CONSOLE = eVar2;
        e eVar3 = new e(j1.a("dE[JeVhld"), 2);
        EXCEPTION = eVar3;
        NTHfZX = new e[]{eVar, eVar2, eVar3};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) NTHfZX.clone();
    }
}
