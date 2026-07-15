package com.braze.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public interface k extends IPutIntoJson {
    default String a() {
        String string = ((com.braze.models.outgoing.event.b) this).forJsonPut().toString();
        string.getClass();
        return string;
    }
}
