package org.slf4j.helpers;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements org.slf4j.spi.b {
    public final i a = new i();
    public final kotlinx.coroutines.rx3.a b;

    public j() {
        new ConcurrentHashMap();
        this.b = new kotlinx.coroutines.rx3.a(2);
    }

    @Override // org.slf4j.spi.b
    public final org.slf4j.a a() {
        return this.a;
    }

    @Override // org.slf4j.spi.b
    public final String b() {
        throw new UnsupportedOperationException();
    }

    @Override // org.slf4j.spi.b
    public final org.slf4j.spi.a c() {
        return this.b;
    }
}
