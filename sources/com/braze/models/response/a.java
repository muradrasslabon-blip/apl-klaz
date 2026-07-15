package com.braze.models.response;

import com.braze.support.q;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public final com.braze.communication.d a;
    public final Long b;

    public a(com.braze.requests.o oVar, com.braze.communication.d dVar) {
        oVar.getClass();
        dVar.getClass();
        this.a = dVar;
        String str = (String) dVar.b.get("retry-after");
        this.b = str != null ? q.a(str) : null;
    }
}
