package com.kameleoon.logging;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public enum d {
    NONE(0),
    ERROR(1),
    WARNING(2),
    INFO(3),
    DEBUG(4);

    private final int level;

    d(int i) {
        this.level = i;
    }

    public final int a() {
        return this.level;
    }
}
