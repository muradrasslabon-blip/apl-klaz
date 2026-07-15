package com.braze.events.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public e() {
        com.braze.requests.c.DUST_INITIATED.getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        com.braze.requests.c cVar = com.braze.requests.c.SESSION_START;
        return true;
    }

    public final int hashCode() {
        return com.braze.requests.c.DUST_INITIATED.hashCode();
    }

    public final String toString() {
        return "ContentCardRefreshRequestedEvent(requestInitiatedBy=" + com.braze.requests.c.DUST_INITIATED + ")";
    }
}
