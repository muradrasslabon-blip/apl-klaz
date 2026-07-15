package com.google.android.gms.internal.ads;

import java.security.cert.X509Certificate;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzasb extends zzasc {
    private final byte[] zza;

    public zzasb(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzasc, java.security.cert.Certificate
    public final byte[] getEncoded() {
        return this.zza;
    }
}
