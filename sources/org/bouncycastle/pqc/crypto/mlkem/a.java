package org.bouncycastle.pqc.crypto.mlkem;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements org.bouncycastle.crypto.a {
    public static final a c = new a("ML-KEM-512", 2);
    public static final a d = new a("ML-KEM-768", 3);
    public static final a e = new a("ML-KEM-1024", 4);
    public final String a;
    public final int b;

    public a(String str, int i) {
        this.a = str;
        this.b = i;
    }
}
