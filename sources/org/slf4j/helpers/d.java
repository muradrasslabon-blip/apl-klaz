package org.slf4j.helpers;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements org.slf4j.spi.b {
    public final c a = new c();
    public final io.ktor.client.engine.h b;

    public d() {
        new ConcurrentHashMap();
        this.b = new io.ktor.client.engine.h(6);
    }

    @Override // org.slf4j.spi.b
    public final org.slf4j.a a() {
        return this.a;
    }

    @Override // org.slf4j.spi.b
    public final String b() {
        return "2.0.99";
    }

    @Override // org.slf4j.spi.b
    public final org.slf4j.spi.a c() {
        return this.b;
    }
}
