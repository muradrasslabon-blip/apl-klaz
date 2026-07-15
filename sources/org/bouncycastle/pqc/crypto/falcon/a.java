package org.bouncycastle.pqc.crypto.falcon;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements org.bouncycastle.crypto.a {
    public static final a c = new a("falcon-512", 9);
    public static final a d = new a("falcon-1024", 10);
    public final String a;
    public final int b;

    public a(String str, int i) {
        if (i < 1 || i > 10) {
            com.google.gson.internal.b.n("Log N degree should be between 1 and 10");
            throw null;
        }
        this.a = str;
        this.b = i;
    }
}
