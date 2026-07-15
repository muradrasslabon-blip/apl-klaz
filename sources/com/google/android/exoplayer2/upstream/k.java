package com.google.android.exoplayer2.upstream;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k {
    public final /* synthetic */ m a;

    public final void a(int i) {
        m mVar = this.a;
        synchronized (mVar) {
            int i2 = mVar.i;
            if (i2 == 0 || mVar.e) {
                if (i2 == i) {
                    return;
                }
                mVar.i = i;
                if (i != 1 && i != 0 && i != 8) {
                    mVar.l = mVar.a(i);
                    mVar.d.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    mVar.b(mVar.f > 0 ? (int) (jElapsedRealtime - mVar.g) : 0, mVar.h, mVar.l);
                    mVar.g = jElapsedRealtime;
                    mVar.h = 0L;
                    mVar.k = 0L;
                    mVar.j = 0L;
                    com.google.android.exoplayer2.util.q qVar = mVar.c;
                    qVar.b.clear();
                    qVar.d = -1;
                    qVar.e = 0;
                    qVar.f = 0;
                }
            }
        }
    }
}
