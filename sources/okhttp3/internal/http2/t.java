package okhttp3.internal.http2;

import androidx.appcompat.app.v0;
import com.braze.l1;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.TimeZone;
import okio.d0;
import okio.e0;
import okio.f0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t implements e0 {
    public final int a;
    public final l b;
    public final v0 c;
    public long d;
    public long e;
    public final ArrayDeque f;
    public boolean g;
    public final r h;
    public final q i;
    public final s j;
    public final s k;
    public b l;
    public IOException m;

    public t(int i, l lVar, boolean z, boolean z2, okhttp3.s sVar) {
        lVar.getClass();
        this.a = i;
        this.b = lVar;
        this.c = new v0(i);
        this.e = lVar.r.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f = arrayDeque;
        this.h = new r(this, lVar.q.a(), z2);
        this.i = new q(this, z);
        this.j = new s(this);
        this.k = new s(this);
        if (sVar == null) {
            if (h()) {
                return;
            }
            l1.a("remotely-initiated streams should have headers");
            throw null;
        }
        if (h()) {
            l1.a("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(sVar);
    }

    @Override // okio.e0
    public final f0 a() {
        return this.h;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r2 = this;
            java.util.TimeZone r0 = okhttp3.internal.h.a
            monitor-enter(r2)
            okhttp3.internal.http2.r r0 = r2.h     // Catch: java.lang.Throwable -> L18
            boolean r1 = r0.b     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1c
            boolean r0 = r0.e     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L1c
            okhttp3.internal.http2.q r0 = r2.i     // Catch: java.lang.Throwable -> L18
            boolean r1 = r0.a     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1a
            boolean r0 = r0.c     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L1c
            goto L1a
        L18:
            r0 = move-exception
            goto L35
        L1a:
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            boolean r1 = r2.i()     // Catch: java.lang.Throwable -> L18
            monitor-exit(r2)
            if (r0 == 0) goto L2b
            okhttp3.internal.http2.b r0 = okhttp3.internal.http2.b.CANCEL
            r1 = 0
            r2.d(r0, r1)
            return
        L2b:
            if (r1 != 0) goto L34
            okhttp3.internal.http2.l r0 = r2.b
            int r2 = r2.a
            r0.e(r2)
        L34:
            return
        L35:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.t.b():void");
    }

    public final void c() throws IOException {
        q qVar = this.i;
        if (qVar.c) {
            okhttp3.internal.f.i("stream closed");
            return;
        }
        if (qVar.a) {
            okhttp3.internal.f.i("stream finished");
            return;
        }
        if (g() != null) {
            IOException iOException = this.m;
            if (iOException != null) {
                throw iOException;
            }
            b bVarG = g();
            bVarG.getClass();
            throw new StreamResetException(bVarG);
        }
    }

    @Override // okio.e0
    public final void cancel() {
        f(b.CANCEL);
    }

    public final void d(b bVar, IOException iOException) {
        bVar.getClass();
        if (e(bVar, iOException)) {
            l lVar = this.b;
            lVar.getClass();
            lVar.w.r(this.a, bVar);
        }
    }

    public final boolean e(b bVar, IOException iOException) {
        TimeZone timeZone = okhttp3.internal.h.a;
        synchronized (this) {
            if (g() != null) {
                return false;
            }
            this.l = bVar;
            this.m = iOException;
            notifyAll();
            if (this.h.b) {
                if (this.i.a) {
                    return false;
                }
            }
            this.b.e(this.a);
            return true;
        }
    }

    public final void f(b bVar) {
        bVar.getClass();
        if (e(bVar, null)) {
            this.b.r(this.a, bVar);
        }
    }

    public final b g() {
        b bVar;
        synchronized (this) {
            bVar = this.l;
        }
        return bVar;
    }

    public final boolean h() {
        boolean z = (this.a & 1) == 1;
        this.b.getClass();
        return true == z;
    }

    public final boolean i() {
        synchronized (this) {
            try {
                if (g() != null) {
                    return false;
                }
                r rVar = this.h;
                if (rVar.b || rVar.e) {
                    q qVar = this.i;
                    if (qVar.a || qVar.c) {
                        if (this.g) {
                            return false;
                        }
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(okhttp3.s sVar, boolean z) {
        boolean zI;
        sVar.getClass();
        TimeZone timeZone = okhttp3.internal.h.a;
        synchronized (this) {
            try {
                if (this.g && sVar.b(":status") == null && sVar.b(":method") == null) {
                    this.h.getClass();
                } else {
                    this.g = true;
                    this.f.add(sVar);
                }
                if (z) {
                    this.h.b = true;
                }
                zI = i();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zI) {
            return;
        }
        this.b.e(this.a);
    }

    @Override // okio.e0
    public final d0 k() {
        return this.i;
    }
}
