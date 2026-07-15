package com.google.android.exoplayer2.upstream;

import android.os.SystemClock;
import com.google.common.collect.j0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d implements i {
    public final boolean a;
    public final ArrayList b = new ArrayList(1);
    public int c;
    public com.google.android.exoplayer2.extractor.g d;

    public d(boolean z) {
        this.a = z;
    }

    public final void h(int i) {
        boolean z;
        com.google.android.exoplayer2.extractor.g gVar = this.d;
        int i2 = com.google.android.exoplayer2.util.v.a;
        for (int i3 = 0; i3 < this.c; i3++) {
            m mVar = (m) this.b.get(i3);
            boolean z2 = this.a;
            synchronized (mVar) {
                j0 j0Var = m.n;
                if (z2) {
                    int i4 = gVar.f;
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    mVar.h += (long) i;
                }
            }
        }
    }

    public final void l() {
        boolean z;
        com.google.android.exoplayer2.extractor.g gVar = this.d;
        int i = com.google.android.exoplayer2.util.v.a;
        for (int i2 = 0; i2 < this.c; i2++) {
            m mVar = (m) this.b.get(i2);
            boolean z2 = this.a;
            synchronized (mVar) {
                try {
                    j0 j0Var = m.n;
                    if (z2) {
                        int i3 = gVar.f;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        com.google.android.exoplayer2.util.a.i(mVar.f > 0);
                        mVar.d.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i4 = (int) (jElapsedRealtime - mVar.g);
                        mVar.j += (long) i4;
                        long j = mVar.k;
                        long j2 = mVar.h;
                        mVar.k = j + j2;
                        if (i4 > 0) {
                            mVar.c.a((j2 * 8000.0f) / i4, (int) Math.sqrt(j2));
                            if (mVar.j >= 2000 || mVar.k >= 524288) {
                                mVar.l = (long) mVar.c.b();
                            }
                            mVar.b(i4, mVar.h, mVar.l);
                            mVar.g = jElapsedRealtime;
                            mVar.h = 0L;
                        }
                        mVar.f--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.d = null;
    }

    public final void n() {
        for (int i = 0; i < this.c; i++) {
            ((m) this.b.get(i)).getClass();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.i
    public final void o(m mVar) {
        mVar.getClass();
        ArrayList arrayList = this.b;
        if (arrayList.contains(mVar)) {
            return;
        }
        arrayList.add(mVar);
        this.c++;
    }

    public final void p(com.google.android.exoplayer2.extractor.g gVar) {
        boolean z;
        this.d = gVar;
        for (int i = 0; i < this.c; i++) {
            m mVar = (m) this.b.get(i);
            boolean z2 = this.a;
            synchronized (mVar) {
                try {
                    j0 j0Var = m.n;
                    if (z2) {
                        int i2 = gVar.f;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (mVar.f == 0) {
                            mVar.d.getClass();
                            mVar.g = SystemClock.elapsedRealtime();
                        }
                        mVar.f++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
