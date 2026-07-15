package com.google.gson;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public static final i d = new i("", "", false);
    public final String a;
    public final String b;
    public final boolean c;

    static {
        new i("\n", "  ", true);
    }

    public i(String str, String str2, boolean z) {
        if (!str.matches("[\r\n]*")) {
            com.google.gson.internal.b.n("Only combinations of \\n and \\r are allowed in newline.");
            throw null;
        }
        if (!str2.matches("[ \t]*")) {
            com.google.gson.internal.b.n("Only combinations of spaces and tabs are allowed in indent.");
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = z;
    }
}
