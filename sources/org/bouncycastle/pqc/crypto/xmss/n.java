package org.bouncycastle.pqc.crypto.xmss;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class n {
    public static final Map e;
    public final d a;
    public final t b;
    public final int c;
    public final int d;

    static {
        HashMap map = new HashMap();
        org.bouncycastle.asn1.n nVar = org.bouncycastle.asn1.nist.a.a;
        map.put(1, new n(20, 2, nVar));
        org.bouncycastle.pqc.crypto.util.a.b(20, 4, nVar, map, 2);
        org.bouncycastle.pqc.crypto.util.a.b(40, 2, nVar, map, 3);
        org.bouncycastle.pqc.crypto.util.a.b(40, 4, nVar, map, 4);
        org.bouncycastle.pqc.crypto.util.a.b(40, 8, nVar, map, 5);
        org.bouncycastle.pqc.crypto.util.a.b(60, 3, nVar, map, 6);
        org.bouncycastle.pqc.crypto.util.a.b(60, 6, nVar, map, 7);
        org.bouncycastle.pqc.crypto.util.a.b(60, 12, nVar, map, 8);
        org.bouncycastle.asn1.n nVar2 = org.bouncycastle.asn1.nist.a.c;
        map.put(9, new n(20, 2, nVar2));
        org.bouncycastle.pqc.crypto.util.a.b(20, 4, nVar2, map, 10);
        org.bouncycastle.pqc.crypto.util.a.b(40, 2, nVar2, map, 11);
        org.bouncycastle.pqc.crypto.util.a.b(40, 4, nVar2, map, 12);
        org.bouncycastle.pqc.crypto.util.a.b(40, 8, nVar2, map, 13);
        org.bouncycastle.pqc.crypto.util.a.b(60, 3, nVar2, map, 14);
        org.bouncycastle.pqc.crypto.util.a.b(60, 6, nVar2, map, 15);
        org.bouncycastle.pqc.crypto.util.a.b(60, 12, nVar2, map, 16);
        org.bouncycastle.asn1.n nVar3 = org.bouncycastle.asn1.nist.a.k;
        map.put(17, new n(20, 2, nVar3));
        org.bouncycastle.pqc.crypto.util.a.b(20, 4, nVar3, map, 18);
        org.bouncycastle.pqc.crypto.util.a.b(40, 2, nVar3, map, 19);
        org.bouncycastle.pqc.crypto.util.a.b(40, 4, nVar3, map, 20);
        org.bouncycastle.pqc.crypto.util.a.b(40, 8, nVar3, map, 21);
        org.bouncycastle.pqc.crypto.util.a.b(60, 3, nVar3, map, 22);
        org.bouncycastle.pqc.crypto.util.a.b(60, 6, nVar3, map, 23);
        org.bouncycastle.pqc.crypto.util.a.b(60, 12, nVar3, map, 24);
        org.bouncycastle.asn1.n nVar4 = org.bouncycastle.asn1.nist.a.l;
        map.put(25, new n(20, 2, nVar4));
        org.bouncycastle.pqc.crypto.util.a.b(20, 4, nVar4, map, 26);
        org.bouncycastle.pqc.crypto.util.a.b(40, 2, nVar4, map, 27);
        org.bouncycastle.pqc.crypto.util.a.b(40, 4, nVar4, map, 28);
        org.bouncycastle.pqc.crypto.util.a.b(40, 8, nVar4, map, 29);
        org.bouncycastle.pqc.crypto.util.a.b(60, 3, nVar4, map, 30);
        org.bouncycastle.pqc.crypto.util.a.b(60, 6, nVar4, map, 31);
        org.bouncycastle.pqc.crypto.util.a.b(60, 12, nVar4, map, 32);
        e = Collections.unmodifiableMap(map);
    }

    public n(int i, int i2, org.bouncycastle.asn1.n nVar) {
        this.c = i;
        this.d = i2;
        if (i < 2) {
            com.google.gson.internal.b.n("totalHeight must be > 1");
            throw null;
        }
        if (i % i2 != 0) {
            com.google.gson.internal.b.n("layers must divide totalHeight without remainder");
            throw null;
        }
        int i3 = i / i2;
        if (i3 == 1) {
            com.google.gson.internal.b.n("height / layers must be greater than 1");
            throw null;
        }
        t tVar = new t(i3, nVar);
        this.b = tVar;
        int i4 = tVar.g.c;
        String str = tVar.e;
        if (str != null) {
            this.a = (d) d.c.get(d.a(tVar.f, tVar.d, i4, i, i2, str));
        } else {
            Map map = d.c;
            com.braze.models.r.c("algorithmName == null");
            throw null;
        }
    }

    public n(int i, int i2, org.bouncycastle.crypto.h hVar) {
        this(i, i2, f.b(hVar.b()));
    }
}
