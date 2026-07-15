package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzcib extends zzaue {
    static final zzcib zzb = new zzcib();

    @Override // com.google.android.gms.internal.ads.zzaue
    public final zzaui zza(String str, byte[] bArr, String str2) {
        return "moov".equals(str) ? new zzauk() : "mvhd".equals(str) ? new zzaul() : new zzaum(str);
    }
}
