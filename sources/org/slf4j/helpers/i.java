package org.slf4j.helpers;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements org.slf4j.a {
    public volatile boolean a = false;
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final LinkedBlockingQueue c = new LinkedBlockingQueue();

    @Override // org.slf4j.a
    public final synchronized org.slf4j.b a(String str) {
        h hVar;
        hVar = (h) this.b.get(str);
        if (hVar == null) {
            hVar = new h(str, this.c, this.a);
            this.b.put(str, hVar);
        }
        return hVar;
    }
}
