package com.kameleoon.data;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements g {
    public final h a;

    public i(h hVar) {
        this.a = hVar;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof i) && this.a == ((i) obj).a;
    }

    public final String toString() {
        return "Device{deviceType:" + this.a + "}";
    }
}
