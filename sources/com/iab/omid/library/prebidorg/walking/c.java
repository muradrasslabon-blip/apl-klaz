package com.iab.omid.library.prebidorg.walking;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final c a;
    public static final c b;
    public static final c c;
    private static final /* synthetic */ c[] d;

    static {
        c cVar = new c("PARENT_VIEW", 0);
        a = cVar;
        c cVar2 = new c("OBSTRUCTION_VIEW", 1);
        b = cVar2;
        c cVar3 = new c("UNDERLYING_VIEW", 2);
        c = cVar3;
        d = new c[]{cVar, cVar2, cVar3};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) d.clone();
    }
}
