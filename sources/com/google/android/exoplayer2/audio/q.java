package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends p {
    public int[] i;
    public int[] j;

    @Override // com.google.android.exoplayer2.audio.p
    public final f a(f fVar) throws AudioProcessor$UnhandledAudioFormatException {
        int[] iArr = this.i;
        if (iArr == null) {
            return f.e;
        }
        int i = fVar.c;
        int i2 = fVar.b;
        if (i != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(fVar);
        }
        boolean z = i2 != iArr.length;
        int i3 = 0;
        while (i3 < iArr.length) {
            int i4 = iArr[i3];
            if (i4 >= i2) {
                throw new AudioProcessor$UnhandledAudioFormatException(fVar);
            }
            z |= i4 != i3;
            i3++;
        }
        return z ? new f(fVar.a, iArr.length, 2) : f.e;
    }

    @Override // com.google.android.exoplayer2.audio.p
    public final void b() {
        this.j = this.i;
    }

    @Override // com.google.android.exoplayer2.audio.g
    public final void f(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferK = k(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                byteBufferK.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferK.flip();
    }

    @Override // com.google.android.exoplayer2.audio.p
    public final void j() {
        this.j = null;
        this.i = null;
    }
}
