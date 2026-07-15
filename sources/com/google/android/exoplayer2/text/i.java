package com.google.android.exoplayer2.text;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i extends com.google.android.exoplayer2.decoder.e implements e {
    public e d;
    public long e;

    @Override // com.google.android.exoplayer2.text.e
    public final int b(long j) {
        e eVar = this.d;
        eVar.getClass();
        return eVar.b(j - this.e);
    }

    @Override // com.google.android.exoplayer2.text.e
    public final List d(long j) {
        e eVar = this.d;
        eVar.getClass();
        return eVar.d(j - this.e);
    }

    @Override // com.google.android.exoplayer2.text.e
    public final long f(int i) {
        e eVar = this.d;
        eVar.getClass();
        return eVar.f(i) + this.e;
    }

    @Override // com.google.android.exoplayer2.text.e
    public final int h() {
        e eVar = this.d;
        eVar.getClass();
        return eVar.h();
    }
}
