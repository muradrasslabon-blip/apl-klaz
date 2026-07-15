package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x0 extends p implements Serializable {
    public transient TreeMap d;
    public transient int e;
    public transient w0 f;

    @Override // com.google.common.collect.p
    public final Map a() {
        Map map = this.c;
        if (map != null) {
            return map;
        }
        TreeMap treeMap = this.d;
        Map gVar = treeMap != null ? new g(this, treeMap) : treeMap != null ? new j(this, treeMap) : new e(this, treeMap);
        this.c = gVar;
        return gVar;
    }

    public final void c() {
        TreeMap treeMap = this.d;
        Iterator it = treeMap.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        treeMap.clear();
        this.e = 0;
    }
}
