package okio;

import com.braze.l1;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements f0 {
    public final r a;
    public long b;
    public boolean c;

    public i(r rVar, long j) {
        this.a = rVar;
        this.b = j;
    }

    @Override // okio.f0
    public final long I0(e eVar, long j) {
        long j2;
        long j3;
        int i;
        eVar.getClass();
        if (this.c) {
            l1.a("closed");
            return 0L;
        }
        r rVar = this.a;
        long j4 = this.b;
        if (j < 0) {
            okhttp3.internal.f.o(androidx.appcompat.app.s.o(j, "byteCount < 0: "));
            return 0L;
        }
        long j5 = j + j4;
        long j6 = j4;
        while (true) {
            if (j6 >= j5) {
                j2 = -1;
                break;
            }
            a0 a0VarQ = eVar.Q(1);
            byte[] bArr = a0VarQ.a;
            int i2 = a0VarQ.c;
            j2 = -1;
            int iMin = (int) Math.min(j5 - j6, 8192 - i2);
            synchronized (rVar) {
                bArr.getClass();
                rVar.d.seek(j6);
                i = 0;
                while (true) {
                    if (i >= iMin) {
                        break;
                    }
                    int i3 = rVar.d.read(bArr, i2, iMin - i);
                    if (i3 != -1) {
                        i += i3;
                    } else if (i == 0) {
                        i = -1;
                    }
                }
            }
            if (i == -1) {
                if (a0VarQ.b == a0VarQ.c) {
                    eVar.a = a0VarQ.a();
                    b0.a(a0VarQ);
                }
                if (j4 == j6) {
                    j3 = -1;
                }
            } else {
                a0VarQ.c += i;
                long j7 = i;
                j6 += j7;
                eVar.b += j7;
            }
        }
        j3 = j6 - j4;
        if (j3 != j2) {
            this.b += j3;
        }
        return j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        r rVar = this.a;
        if (this.c) {
            return;
        }
        this.c = true;
        ReentrantLock reentrantLock = rVar.c;
        reentrantLock.lock();
        try {
            int i = rVar.b - 1;
            rVar.b = i;
            if (i == 0) {
                if (rVar.a) {
                    synchronized (rVar) {
                        rVar.d.close();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // okio.f0
    public final h0 f() {
        return h0.d;
    }
}
