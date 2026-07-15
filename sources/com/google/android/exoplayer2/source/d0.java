package com.google.android.exoplayer2.source;

import android.os.SystemClock;
import com.google.android.exoplayer2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements com.google.android.exoplayer2.util.j {
    public boolean a;
    public long b;
    public long c;
    public Object d;
    public Object e;

    public d0(long j, int i) {
        this.b = j;
        this.c = j + ((long) i);
    }

    public void a(long j) {
        this.b = j;
        if (this.a) {
            ((com.google.android.exoplayer2.util.r) this.d).getClass();
            this.c = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.google.android.exoplayer2.util.j
    public long b() {
        long j = this.b;
        if (!this.a) {
            return j;
        }
        ((com.google.android.exoplayer2.util.r) this.d).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.c;
        q0 q0Var = (q0) this.e;
        return (q0Var.a == 1.0f ? com.google.android.exoplayer2.e.b(jElapsedRealtime) : jElapsedRealtime * ((long) q0Var.c)) + j;
    }

    @Override // com.google.android.exoplayer2.util.j
    public q0 c() {
        return (q0) this.e;
    }

    @Override // com.google.android.exoplayer2.util.j
    public void d(q0 q0Var) {
        if (this.a) {
            a(b());
        }
        this.e = q0Var;
    }

    public void e() {
        if (this.a) {
            return;
        }
        ((com.google.android.exoplayer2.util.r) this.d).getClass();
        this.c = SystemClock.elapsedRealtime();
        this.a = true;
    }
}
