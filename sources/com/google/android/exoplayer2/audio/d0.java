package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 extends p {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m;
    public int n;
    public long o;

    @Override // com.google.android.exoplayer2.audio.p
    public final f a(f fVar) throws AudioProcessor$UnhandledAudioFormatException {
        if (fVar.c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(fVar);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? f.e : fVar;
    }

    @Override // com.google.android.exoplayer2.audio.p
    public final void b() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // com.google.android.exoplayer2.audio.p
    public final void c() {
        if (this.k) {
            int i = this.n;
            if (i > 0) {
                this.o += (long) (i / this.b.d);
            }
            this.n = 0;
        }
    }

    @Override // com.google.android.exoplayer2.audio.p, com.google.android.exoplayer2.audio.g
    public final ByteBuffer e() {
        int i;
        if (super.i() && (i = this.n) > 0) {
            k(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.e();
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final void f(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.l);
        this.o += (long) (iMin / this.b.d);
        this.l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.l > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.n + i2) - this.m.length;
        ByteBuffer byteBufferK = k(length);
        int iG = com.google.android.exoplayer2.util.v.g(length, 0, this.n);
        byteBufferK.put(this.m, 0, iG);
        int iG2 = com.google.android.exoplayer2.util.v.g(length - iG, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iG2);
        byteBufferK.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iG2;
        int i4 = this.n - iG;
        this.n = i4;
        byte[] bArr = this.m;
        System.arraycopy(bArr, iG, bArr, 0, i4);
        byteBuffer.get(this.m, this.n, i3);
        this.n += i3;
        byteBufferK.flip();
    }

    @Override // com.google.android.exoplayer2.audio.p, com.google.android.exoplayer2.audio.g
    public final boolean i() {
        return super.i() && this.n == 0;
    }

    @Override // com.google.android.exoplayer2.audio.p
    public final void j() {
        this.m = com.google.android.exoplayer2.util.v.f;
    }
}
