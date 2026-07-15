package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.internal.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl$volatile");
    public final m a;
    public final j0 b;
    public c c;
    public long d;
    public long e;
    public int f;
    public boolean g;
    public final /* synthetic */ d h;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public b(d dVar, int i2) {
        this.h = dVar;
        setDaemon(true);
        setContextClassLoader(d.class.getClassLoader());
        this.a = new m();
        this.b = new j0();
        this.c = c.DORMANT;
        this.nextParkedWorker = d.k;
        int iNanoTime = (int) System.nanoTime();
        this.f = iNanoTime == 0 ? 42 : iNanoTime;
        f(i2);
    }

    public final i a(boolean z) {
        i iVarE;
        i iVarE2;
        long j;
        c cVar = this.c;
        c cVar2 = c.CPU_ACQUIRED;
        d dVar = this.h;
        m mVar = this.a;
        if (cVar != cVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = d.i;
            do {
                j = atomicLongFieldUpdater.get(dVar);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    i iVarG = mVar.g();
                    return (iVarG == null && (iVarG = (i) dVar.f.d()) == null) ? i(1) : iVarG;
                }
            } while (!d.i.compareAndSet(dVar, j, j - 4398046511104L));
            this.c = c.CPU_ACQUIRED;
        }
        if (z) {
            boolean z2 = d(dVar.a * 2) == 0;
            if (z2 && (iVarE2 = e()) != null) {
                return iVarE2;
            }
            i iVarE3 = mVar.e();
            if (iVarE3 != null) {
                return iVarE3;
            }
            if (!z2 && (iVarE = e()) != null) {
                return iVarE;
            }
        } else {
            i iVarE4 = e();
            if (iVarE4 != null) {
                return iVarE4;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i2) {
        int i3 = this.f;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f = i6;
        int i7 = i2 - 1;
        return (i7 & i2) == 0 ? i7 & i6 : (Integer.MAX_VALUE & i6) % i2;
    }

    public final i e() {
        int iD = d(2);
        d dVar = this.h;
        g gVar = dVar.f;
        g gVar2 = dVar.e;
        if (iD == 0) {
            i iVar = (i) gVar2.d();
            return iVar != null ? iVar : (i) gVar.d();
        }
        i iVar2 = (i) gVar.d();
        return iVar2 != null ? iVar2 : (i) gVar2.d();
    }

    public final void f(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.d);
        sb.append("-worker-");
        sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
        setName(sb.toString());
        this.indexInArray = i2;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(c cVar) {
        c cVar2 = this.c;
        boolean z = cVar2 == c.CPU_ACQUIRED;
        if (z) {
            d.i.addAndGet(this.h, 4398046511104L);
        }
        if (cVar2 != cVar) {
            this.c = cVar;
        }
        return z;
    }

    public final i i(int i2) {
        i iVarH;
        long jI;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d.i;
        d dVar = this.h;
        int i3 = (int) (atomicLongFieldUpdater.get(dVar) & 2097151);
        if (i3 < 2) {
            return null;
        }
        int iD = d(i3);
        long jMin = Long.MAX_VALUE;
        for (int i4 = 0; i4 < i3; i4++) {
            iD++;
            if (iD > i3) {
                iD = 1;
            }
            b bVar = (b) dVar.g.b(iD);
            if (bVar != null && bVar != this) {
                m mVar = bVar.a;
                if (i2 == 3) {
                    iVarH = mVar.f();
                } else {
                    mVar.getClass();
                    int i5 = m.d.get(mVar);
                    int i6 = m.c.get(mVar);
                    boolean z = i2 == 1;
                    while (i5 != i6 && (!z || m.e.get(mVar) != 0)) {
                        int i7 = i5 + 1;
                        iVarH = mVar.h(i5, z);
                        if (iVarH != null) {
                            break;
                        }
                        i5 = i7;
                    }
                    iVarH = null;
                }
                j0 j0Var = this.b;
                if (iVarH != null) {
                    j0Var.a = iVarH;
                    jI = -1;
                } else {
                    jI = mVar.i(i2, j0Var);
                }
                if (jI == -1) {
                    i iVar = (i) j0Var.a;
                    j0Var.a = null;
                    return iVar;
                }
                if (jI > 0) {
                    jMin = Math.min(jMin, jI);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.e = jMin;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.b.run():void");
    }
}
