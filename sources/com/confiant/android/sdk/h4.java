package com.confiant.android.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h4 {
    public static final String[] g = {"-", "_", ":"};
    public static final String[] h = {" ", "\t", " "};
    public static final String[] i = {"\"", "\"", "'"};
    public static final String[] j = {";\n", ";\n\n", ";", "\n;\t ", ";", ";  \n", "\n;", ";"};
    public static final Boolean[] k;
    public static final Boolean[] l;
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final androidx.compose.runtime.tooling.m[] e;
    public final String f;

    static {
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        k = new Boolean[]{bool, bool, bool2, bool, bool2, bool2, bool};
        l = new Boolean[]{bool, bool2, bool2, bool, bool, bool2, bool2};
    }

    public h4(String str, int i2, int i3, int i4, androidx.compose.runtime.tooling.m[] mVarArr, String str2) {
        this.a = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = mVarArr;
        this.f = str2;
    }
}
