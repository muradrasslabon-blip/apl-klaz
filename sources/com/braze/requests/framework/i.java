package com.braze.requests.framework;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public enum i {
    PENDING_START,
    PENDING_RETRY,
    IN_FLIGHT,
    BATCHED,
    COMPLETE;

    public final boolean a() {
        return this == PENDING_START || this == PENDING_RETRY;
    }
}
