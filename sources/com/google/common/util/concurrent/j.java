package com.google.common.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends d {
    @Override // com.google.common.util.concurrent.d
    public final boolean a(s sVar, g gVar, g gVar2) {
        synchronized (sVar) {
            try {
                if (sVar.listeners != gVar) {
                    return false;
                }
                sVar.listeners = gVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.d
    public final boolean b(s sVar, Object obj, Object obj2) {
        synchronized (sVar) {
            try {
                if (sVar.value != obj) {
                    return false;
                }
                sVar.value = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.d
    public final boolean c(s sVar, r rVar, r rVar2) {
        synchronized (sVar) {
            try {
                if (sVar.waiters != rVar) {
                    return false;
                }
                sVar.waiters = rVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.d
    public final g d(s sVar) {
        g gVar;
        g gVar2 = g.d;
        synchronized (sVar) {
            try {
                gVar = sVar.listeners;
                if (gVar != gVar2) {
                    sVar.listeners = gVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    @Override // com.google.common.util.concurrent.d
    public final r e(s sVar) {
        r rVar;
        r rVar2 = r.c;
        synchronized (sVar) {
            try {
                rVar = sVar.waiters;
                if (rVar != rVar2) {
                    sVar.waiters = rVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }

    @Override // com.google.common.util.concurrent.d
    public final void f(r rVar, r rVar2) {
        rVar.b = rVar2;
    }

    @Override // com.google.common.util.concurrent.d
    public final void g(r rVar, Thread thread) {
        rVar.a = thread;
    }
}
