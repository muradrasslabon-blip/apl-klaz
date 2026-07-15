package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends d {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public h(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.common.util.concurrent.d
    public final boolean a(s sVar, g gVar, g gVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(sVar, gVar, gVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(sVar) == gVar);
        return false;
    }

    @Override // com.google.common.util.concurrent.d
    public final boolean b(s sVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(sVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(sVar) == obj);
        return false;
    }

    @Override // com.google.common.util.concurrent.d
    public final boolean c(s sVar, r rVar, r rVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(sVar, rVar, rVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(sVar) == rVar);
        return false;
    }

    @Override // com.google.common.util.concurrent.d
    public final g d(s sVar) {
        return (g) this.d.getAndSet(sVar, g.d);
    }

    @Override // com.google.common.util.concurrent.d
    public final r e(s sVar) {
        return (r) this.c.getAndSet(sVar, r.c);
    }

    @Override // com.google.common.util.concurrent.d
    public final void f(r rVar, r rVar2) {
        this.b.lazySet(rVar, rVar2);
    }

    @Override // com.google.common.util.concurrent.d
    public final void g(r rVar, Thread thread) {
        this.a.lazySet(rVar, thread);
    }
}
