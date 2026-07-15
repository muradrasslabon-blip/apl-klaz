package com.confiant.android.sdk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class z2 {
    public static final z2 a;
    public static final z2 b;
    public static final z2 c;
    public static final /* synthetic */ z2[] d;

    static {
        z2 z2Var = new z2("WasNotSwizzled", 0);
        a = z2Var;
        z2 z2Var2 = new z2("Unhooked", 1);
        b = z2Var2;
        z2 z2Var3 = new z2("Failed", 2);
        c = z2Var3;
        d = new z2[]{z2Var, z2Var2, z2Var3};
    }

    public static z2 valueOf(String str) {
        return (z2) Enum.valueOf(z2.class, str);
    }

    public static z2[] values() {
        return (z2[]) d.clone();
    }
}
