package org.bouncycastle.jcajce.provider.asymmetric.mlkem;

import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static final HashMap a;

    static {
        HashMap map = new HashMap();
        a = map;
        HashMap map2 = org.bouncycastle.jcajce.spec.a.b;
        map.put("ML-KEM-512", org.bouncycastle.pqc.crypto.mlkem.a.c);
        map.put("ML-KEM-768", org.bouncycastle.pqc.crypto.mlkem.a.d);
        map.put("ML-KEM-1024", org.bouncycastle.pqc.crypto.mlkem.a.e);
    }
}
