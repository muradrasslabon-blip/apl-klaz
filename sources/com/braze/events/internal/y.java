package com.braze.events.internal;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class y {
    public final com.braze.models.n a;

    public y(com.braze.models.n nVar) {
        nVar.getClass();
        this.a = nVar;
        if (nVar.d) {
            com.google.gson.internal.b.n("Session created events cannot be created with already sealed sessions.");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && kotlin.jvm.internal.n.d(this.a, ((y) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SessionCreatedEvent(session=" + this.a + ")";
    }
}
