package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class o {
    public final com.google.android.exoplayer2.extractor.v a;
    public final boolean b;
    public final boolean c;
    public final com.google.android.exoplayer2.extractor.w f;
    public byte[] g;
    public int h;
    public int i;
    public long j;
    public boolean k;
    public long l;
    public boolean o;
    public long p;
    public long q;
    public boolean r;
    public final SparseArray d = new SparseArray();
    public final SparseArray e = new SparseArray();
    public n m = new n();
    public n n = new n();

    public o(com.google.android.exoplayer2.extractor.v vVar, boolean z, boolean z2) {
        this.a = vVar;
        this.b = z;
        this.c = z2;
        byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_PATTERN];
        this.g = bArr;
        this.f = new com.google.android.exoplayer2.extractor.w(bArr, 0, 0);
        this.k = false;
        this.o = false;
        n nVar = this.n;
        nVar.b = false;
        nVar.a = false;
    }
}
