package org.slf4j.event;

import java.io.Serializable;
import java.util.Queue;
import org.slf4j.helpers.h;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements org.slf4j.b, Serializable {
    public String a;
    public h b;
    public Queue c;

    @Override // org.slf4j.b
    public final boolean a() {
        return true;
    }

    @Override // org.slf4j.b
    public final boolean b() {
        return true;
    }

    @Override // org.slf4j.b
    public final boolean c() {
        return true;
    }

    @Override // org.slf4j.b
    public final boolean d() {
        return true;
    }

    @Override // org.slf4j.b
    public final boolean f() {
        return true;
    }

    @Override // org.slf4j.b
    public final void g(String str, Throwable th) {
        k(b.DEBUG);
    }

    @Override // org.slf4j.b
    public final String getName() {
        return this.a;
    }

    @Override // org.slf4j.b
    public final void h(String str) {
        k(b.INFO);
    }

    @Override // org.slf4j.b
    public final void i(String str) {
        k(b.WARN);
    }

    @Override // org.slf4j.b
    public final void j(String str) {
        k(b.TRACE);
    }

    public final void k(b bVar) {
        c cVar = new c();
        System.currentTimeMillis();
        cVar.a = bVar;
        cVar.b = this.b;
        Thread.currentThread().getName();
        this.c.add(cVar);
    }
}
