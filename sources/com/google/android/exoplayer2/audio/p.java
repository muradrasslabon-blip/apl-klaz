package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p implements g {
    public f b;
    public f c;
    public f d;
    public f e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public p() {
        ByteBuffer byteBuffer = g.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        f fVar = f.e;
        this.d = fVar;
        this.e = fVar;
        this.b = fVar;
        this.c = fVar;
    }

    public abstract f a(f fVar);

    @Override // com.google.android.exoplayer2.audio.g
    public boolean d() {
        return this.e != f.e;
    }

    @Override // com.google.android.exoplayer2.audio.g
    public ByteBuffer e() {
        ByteBuffer byteBuffer = this.g;
        this.g = g.a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final void flush() {
        this.g = g.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final f g(f fVar) {
        this.d = fVar;
        this.e = a(fVar);
        return d() ? this.e : f.e;
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final void h() {
        this.h = true;
        c();
    }

    @Override // com.google.android.exoplayer2.audio.g
    public boolean i() {
        return this.h && this.g == g.a;
    }

    public final ByteBuffer k(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final void reset() {
        flush();
        this.f = g.a;
        f fVar = f.e;
        this.d = fVar;
        this.e = fVar;
        this.b = fVar;
        this.c = fVar;
        j();
    }

    public void b() {
    }

    public void c() {
    }

    public void j() {
    }
}
