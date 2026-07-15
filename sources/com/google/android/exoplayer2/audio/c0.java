package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements g {
    public int b;
    public float c;
    public float d;
    public f e;
    public f f;
    public f g;
    public f h;
    public boolean i;
    public b0 j;
    public ByteBuffer k;
    public ShortBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    @Override // com.google.android.exoplayer2.audio.g
    public final boolean d() {
        if (this.f.a != -1) {
            return Math.abs(this.c - 1.0f) >= 1.0E-4f || Math.abs(this.d - 1.0f) >= 1.0E-4f || this.f.a != this.e.a;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final ByteBuffer e() {
        b0 b0Var = this.j;
        if (b0Var != null) {
            int i = b0Var.b;
            int i2 = b0Var.m * i * 2;
            if (i2 > 0) {
                if (this.k.capacity() < i2) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
                    this.k = byteBufferOrder;
                    this.l = byteBufferOrder.asShortBuffer();
                } else {
                    this.k.clear();
                    this.l.clear();
                }
                ShortBuffer shortBuffer = this.l;
                int iMin = Math.min(shortBuffer.remaining() / i, b0Var.m);
                int i3 = iMin * i;
                shortBuffer.put(b0Var.l, 0, i3);
                int i4 = b0Var.m - iMin;
                b0Var.m = i4;
                short[] sArr = b0Var.l;
                System.arraycopy(sArr, i3, sArr, 0, i4 * i);
                this.o += (long) i2;
                this.k.limit(i2);
                this.m = this.k;
            }
        }
        ByteBuffer byteBuffer = this.m;
        this.m = g.a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            b0 b0Var = this.j;
            b0Var.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.n += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i = b0Var.b;
            int i2 = iRemaining2 / i;
            short[] sArrC = b0Var.c(b0Var.j, b0Var.k, i2);
            b0Var.j = sArrC;
            shortBufferAsShortBuffer.get(sArrC, b0Var.k * i, ((i2 * i) * 2) / 2);
            b0Var.k += i2;
            b0Var.f();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final void flush() {
        if (d()) {
            f fVar = this.e;
            this.g = fVar;
            f fVar2 = this.f;
            this.h = fVar2;
            if (this.i) {
                this.j = new b0(this.c, this.d, fVar.a, fVar.b, fVar2.a);
            } else {
                b0 b0Var = this.j;
                if (b0Var != null) {
                    b0Var.k = 0;
                    b0Var.m = 0;
                    b0Var.o = 0;
                    b0Var.p = 0;
                    b0Var.q = 0;
                    b0Var.r = 0;
                    b0Var.s = 0;
                    b0Var.t = 0;
                    b0Var.u = 0;
                    b0Var.v = 0;
                }
            }
        }
        this.m = g.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final f g(f fVar) throws AudioProcessor$UnhandledAudioFormatException {
        if (fVar.c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(fVar);
        }
        int i = this.b;
        if (i == -1) {
            i = fVar.a;
        }
        this.e = fVar;
        f fVar2 = new f(i, fVar.b, 2);
        this.f = fVar2;
        this.i = true;
        return fVar2;
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final void h() {
        b0 b0Var = this.j;
        if (b0Var != null) {
            int i = b0Var.k;
            float f = b0Var.c;
            float f2 = b0Var.d;
            int i2 = b0Var.m + ((int) ((((i / (f / f2)) + b0Var.o) / (b0Var.e * f2)) + 0.5f));
            short[] sArr = b0Var.j;
            int i3 = b0Var.h * 2;
            b0Var.j = b0Var.c(sArr, i, i3 + i);
            int i4 = 0;
            while (true) {
                int i5 = b0Var.b;
                if (i4 >= i3 * i5) {
                    break;
                }
                b0Var.j[(i5 * i) + i4] = 0;
                i4++;
            }
            b0Var.k = i3 + b0Var.k;
            b0Var.f();
            if (b0Var.m > i2) {
                b0Var.m = i2;
            }
            b0Var.k = 0;
            b0Var.r = 0;
            b0Var.o = 0;
        }
        this.p = true;
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final boolean i() {
        if (!this.p) {
            return false;
        }
        b0 b0Var = this.j;
        return b0Var == null || (b0Var.m * b0Var.b) * 2 == 0;
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final void reset() {
        this.c = 1.0f;
        this.d = 1.0f;
        f fVar = f.e;
        this.e = fVar;
        this.f = fVar;
        this.g = fVar;
        this.h = fVar;
        ByteBuffer byteBuffer = g.a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.b = -1;
        this.i = false;
        this.j = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}
