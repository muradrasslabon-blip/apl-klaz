package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.Format;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements v {
    public final byte[] a = new byte[4096];

    @Override // com.google.android.exoplayer2.extractor.v
    public final void a(int i, com.google.android.exoplayer2.text.cea.f fVar) {
        fVar.z(i);
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final int b(com.google.android.exoplayer2.upstream.f fVar, int i, boolean z) throws EOFException {
        byte[] bArr = this.a;
        int i2 = fVar.read(bArr, 0, Math.min(bArr.length, i));
        if (i2 != -1) {
            return i2;
        }
        if (z) {
            return -1;
        }
        okhttp3.internal.f.b();
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void c(Format format) {
    }

    @Override // com.google.android.exoplayer2.extractor.v
    public final void d(long j, int i, int i2, int i3, u uVar) {
    }
}
