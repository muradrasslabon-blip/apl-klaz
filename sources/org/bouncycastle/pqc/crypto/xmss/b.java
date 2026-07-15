package org.bouncycastle.pqc.crypto.xmss;

import java.io.Serializable;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements Serializable {
    public final TreeMap a = new TreeMap();
    public final transient long b;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b(org.bouncycastle.pqc.crypto.xmss.n r29, long r30, byte[] r32, byte[] r33) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.xmss.b.<init>(org.bouncycastle.pqc.crypto.xmss.n, long, byte[], byte[]):void");
    }

    public final b a(org.bouncycastle.asn1.n nVar) {
        b bVar = new b(this.b);
        TreeMap treeMap = this.a;
        for (Integer num : treeMap.keySet()) {
            a aVar = (a) treeMap.get(num);
            aVar.getClass();
            bVar.a.put(num, new a(aVar, nVar));
        }
        return bVar;
    }

    public b(b bVar, long j) {
        for (Integer num : bVar.a.keySet()) {
            this.a.put(num, new a((a) bVar.a.get(num)));
        }
        this.b = j;
    }

    public b(long j) {
        this.b = j;
    }
}
