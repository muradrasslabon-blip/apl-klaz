package com.google.android.exoplayer2.extractor.jpeg;

import androidx.compose.foundation.gestures.d4;
import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.extractor.t;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements s {
    public final /* synthetic */ s a;
    public final /* synthetic */ d4 b;

    public c(d4 d4Var, s sVar) {
        this.b = d4Var;
        this.a = sVar;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r d(long j) {
        r rVarD = this.a.d(j);
        t tVar = rVarD.a;
        long j2 = tVar.a;
        long j3 = tVar.b;
        long j4 = this.b.b;
        t tVar2 = new t(j2, j3 + j4);
        t tVar3 = rVarD.b;
        return new r(tVar2, new t(tVar3.a, tVar3.b + j4));
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean g() {
        return this.a.g();
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.a.i();
    }
}
