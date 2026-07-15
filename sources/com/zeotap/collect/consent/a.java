package com.zeotap.collect.consent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final HashMap a = new HashMap();

    public final void a(String str, b bVar) {
        if (this.a.get(str) == null) {
            return;
        }
        Iterator it = ((ArrayList) this.a.get(str)).iterator();
        while (it.hasNext()) {
            ((Action) it.next()).execute(bVar);
        }
    }

    public final void a(String str, Action action) {
        if (this.a.get(str) != null) {
            ((ArrayList) this.a.get(str)).add(action);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(action);
        this.a.put(str, arrayList);
    }
}
