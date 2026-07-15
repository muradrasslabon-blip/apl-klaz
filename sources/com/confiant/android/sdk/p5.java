package com.confiant.android.sdk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p5 {
    public static final o5 a;
    public static final p5 b;
    public static final p5 c;
    public static final p5 d;
    public static final p5 e;
    public static final p5 f;
    public static final p5 g;
    public static final p5 h;
    public static final /* synthetic */ p5[] i;

    static {
        p5 p5Var = new p5("CDNAppendedByInApp", 0);
        b = p5Var;
        p5 p5Var2 = new p5("CDNMutatedByInApp", 1);
        c = p5Var2;
        p5 p5Var3 = new p5("CDNOverwrittenByInApp", 2);
        d = p5Var3;
        p5 p5Var4 = new p5("InApp", 3);
        e = p5Var4;
        p5 p5Var5 = new p5("InAppAppendedByCDN", 4);
        f = p5Var5;
        p5 p5Var6 = new p5("InAppMutatedByCDN", 5);
        g = p5Var6;
        p5 p5Var7 = new p5("InAppOverwrittenByCDN", 6);
        h = p5Var7;
        i = new p5[]{p5Var, p5Var2, p5Var3, p5Var4, p5Var5, p5Var6, p5Var7};
        a = new o5();
    }

    public static p5 valueOf(String str) {
        return (p5) Enum.valueOf(p5.class, str);
    }

    public static p5[] values() {
        return (p5[]) i.clone();
    }
}
