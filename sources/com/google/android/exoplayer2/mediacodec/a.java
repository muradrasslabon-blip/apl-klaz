package com.google.android.exoplayer2.mediacodec;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.google.android.exoplayer2.decoder.c {
    public long i;
    public int j;
    public int k;

    @Override // com.google.android.exoplayer2.decoder.c
    public final void g() {
        super.g();
        this.j = 0;
    }

    public final boolean l(com.google.android.exoplayer2.decoder.c cVar) {
        ByteBuffer byteBuffer;
        com.google.android.exoplayer2.util.a.f(!cVar.c(1073741824));
        com.google.android.exoplayer2.util.a.f(!cVar.c(268435456));
        com.google.android.exoplayer2.util.a.f(!cVar.c(4));
        int i = this.j;
        if (i > 0) {
            if (i >= this.k || cVar.c(Integer.MIN_VALUE) != c(Integer.MIN_VALUE)) {
                return false;
            }
            ByteBuffer byteBuffer2 = cVar.d;
            if (byteBuffer2 != null && (byteBuffer = this.d) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i2 = this.j;
        this.j = i2 + 1;
        if (i2 == 0) {
            this.f = cVar.f;
            if (cVar.c(1)) {
                this.b = 1;
            }
        }
        if (cVar.c(Integer.MIN_VALUE)) {
            this.b = Integer.MIN_VALUE;
        }
        ByteBuffer byteBuffer3 = cVar.d;
        if (byteBuffer3 != null) {
            j(byteBuffer3.remaining());
            this.d.put(byteBuffer3);
        }
        this.i = cVar.f;
        return true;
    }
}
