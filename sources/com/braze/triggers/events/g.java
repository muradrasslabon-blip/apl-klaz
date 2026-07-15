package com.braze.triggers.events;

import com.braze.models.k;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends i {
    public final String e;

    public g(String str, k kVar) {
        this.c = kVar;
        this.e = i.a(str);
    }

    @Override // com.braze.triggers.events.b
    public final String a() {
        return "push_click";
    }
}
