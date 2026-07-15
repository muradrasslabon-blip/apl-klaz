package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zzilq extends zzilt implements zzaui {
    protected final String zza = "moov";

    public zzilq(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzaui
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzaui
    public final void zzb(zzilu zziluVar, ByteBuffer byteBuffer, long j, zzauf zzaufVar) {
        zziluVar.zzc();
        byteBuffer.remaining();
        byteBuffer.remaining();
        this.zzc = zziluVar;
        this.zze = zziluVar.zzc();
        zziluVar.zzd(zziluVar.zzc() + j);
        this.zzf = zziluVar.zzc();
        this.zzb = zzaufVar;
    }
}
