package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p0 {
    public static final com.google.android.exoplayer2.source.q t = new com.google.android.exoplayer2.source.q(new Object());
    public final l1 a;
    public final com.google.android.exoplayer2.source.q b;
    public final long c;
    public final long d;
    public final int e;
    public final ExoPlaybackException f;
    public final boolean g;
    public final TrackGroupArray h;
    public final com.google.android.exoplayer2.trackselection.l i;
    public final List j;
    public final com.google.android.exoplayer2.source.q k;
    public final boolean l;
    public final int m;
    public final q0 n;
    public final boolean o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;

    public p0(l1 l1Var, com.google.android.exoplayer2.source.q qVar, long j, long j2, int i, ExoPlaybackException exoPlaybackException, boolean z, TrackGroupArray trackGroupArray, com.google.android.exoplayer2.trackselection.l lVar, List list, com.google.android.exoplayer2.source.q qVar2, boolean z2, int i2, q0 q0Var, long j3, long j4, long j5, boolean z3, boolean z4) {
        this.a = l1Var;
        this.b = qVar;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = exoPlaybackException;
        this.g = z;
        this.h = trackGroupArray;
        this.i = lVar;
        this.j = list;
        this.k = qVar2;
        this.l = z2;
        this.m = i2;
        this.n = q0Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.o = z3;
        this.p = z4;
    }

    public static p0 i(com.google.android.exoplayer2.trackselection.l lVar) {
        TrackGroupArray trackGroupArray = TrackGroupArray.d;
        com.google.common.collect.f0 f0Var = com.google.common.collect.i0.b;
        com.google.common.collect.b1 b1Var = com.google.common.collect.b1.e;
        q0 q0Var = q0.d;
        i1 i1Var = l1.a;
        com.google.android.exoplayer2.source.q qVar = t;
        return new p0(i1Var, qVar, -9223372036854775807L, 0L, 1, null, false, trackGroupArray, lVar, b1Var, qVar, false, 0, q0Var, 0L, 0L, 0L, false, false);
    }

    public final p0 a(com.google.android.exoplayer2.source.q qVar) {
        return new p0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, qVar, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final p0 b(com.google.android.exoplayer2.source.q qVar, long j, long j2, long j3, long j4, TrackGroupArray trackGroupArray, com.google.android.exoplayer2.trackselection.l lVar, List list) {
        return new p0(this.a, qVar, j2, j3, this.e, this.f, this.g, trackGroupArray, lVar, list, this.k, this.l, this.m, this.n, this.q, j4, j, this.o, this.p);
    }

    public final p0 c(boolean z) {
        return new p0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, z, this.p);
    }

    public final p0 d(int i, boolean z) {
        return new p0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final p0 e(ExoPlaybackException exoPlaybackException) {
        return new p0(this.a, this.b, this.c, this.d, this.e, exoPlaybackException, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final p0 f(q0 q0Var) {
        return new p0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, q0Var, this.q, this.r, this.s, this.o, this.p);
    }

    public final p0 g(int i) {
        return new p0(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }

    public final p0 h(l1 l1Var) {
        return new p0(l1Var, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.q, this.r, this.s, this.o, this.p);
    }
}
