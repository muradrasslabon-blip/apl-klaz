package com.cyberfend.cyfsecurity;

import tSRLqt.j1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final c CCA;
    public static final c DEFAULT;
    public static final c NONE;
    private static final /* synthetic */ c[] NTHfZX;
    public static final c POW_WITH_CCA;

    static {
        c cVar = new c(j1.a("oRVJ"), 0);
        NONE = cVar;
        c cVar2 = new c(j1.a("eX^N`Nu"), 1);
        DEFAULT = cVar2;
        c cVar3 = new c(j1.a("b^Y"), 2);
        CCA = cVar3;
        c cVar4 = new c(j1.a("qROPbKukujkf"), 3);
        POW_WITH_CCA = cVar4;
        NTHfZX = new c[]{cVar, cVar2, cVar3, cVar4};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) NTHfZX.clone();
    }
}
