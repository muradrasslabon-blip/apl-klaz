package org.slf4j.helpers;

import com.zeotap.collect.consent.Consent;
import java.lang.reflect.Method;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements org.slf4j.b {
    public final String a;
    public volatile org.slf4j.b b;
    public Boolean c;
    public Method d;
    public org.slf4j.event.a e;
    public final Queue f;
    public final boolean g;

    public h(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z) {
        this.a = str;
        this.f = linkedBlockingQueue;
        this.g = z;
    }

    @Override // org.slf4j.b
    public final boolean a() {
        return k().a();
    }

    @Override // org.slf4j.b
    public final boolean b() {
        return k().b();
    }

    @Override // org.slf4j.b
    public final boolean c() {
        return k().c();
    }

    @Override // org.slf4j.b
    public final boolean d() {
        return k().d();
    }

    @Override // org.slf4j.b
    public final boolean e(org.slf4j.event.b bVar) {
        return k().e(bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && h.class == obj.getClass() && this.a.equals(((h) obj).a);
    }

    @Override // org.slf4j.b
    public final boolean f() {
        return k().f();
    }

    @Override // org.slf4j.b
    public final void g(String str, Throwable th) {
        k().g(str, th);
    }

    @Override // org.slf4j.b
    public final String getName() {
        return this.a;
    }

    @Override // org.slf4j.b
    public final void h(String str) {
        k().h(str);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // org.slf4j.b
    public final void i(String str) {
        k().i(str);
    }

    @Override // org.slf4j.b
    public final void j(String str) {
        k().j(str);
    }

    public final org.slf4j.b k() {
        if (this.b != null) {
            return this.b;
        }
        if (this.g) {
            return b.a;
        }
        if (this.e == null) {
            Queue queue = this.f;
            org.slf4j.event.a aVar = new org.slf4j.event.a();
            aVar.b = this;
            aVar.a = this.a;
            aVar.c = queue;
            this.e = aVar;
        }
        return this.e;
    }

    public final boolean l() {
        Boolean bool = this.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.d = this.b.getClass().getMethod(Consent.CONSENT_LOG, org.slf4j.event.c.class);
            this.c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.c = Boolean.FALSE;
        }
        return this.c.booleanValue();
    }
}
