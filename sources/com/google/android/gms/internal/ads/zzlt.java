package com.google.android.gms.internal.ads;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzlt {
    private long zza;
    private float zzb;
    private long zzc;

    public zzlt() {
        this.zza = -9223372036854775807L;
        this.zzb = -3.4028235E38f;
        this.zzc = -9223372036854775807L;
    }

    public final zzlt zza(long j) {
        this.zza = j;
        return this;
    }

    public final zzlt zzb(float f) {
        boolean z = true;
        if (f <= BitmapDescriptorFactory.HUE_RED && f != -3.4028235E38f) {
            z = false;
        }
        zzgsw.zza(z);
        this.zzb = f;
        return this;
    }

    public final zzlt zzc(long j) {
        boolean z = true;
        if (j < 0) {
            if (j == -9223372036854775807L) {
                j = -9223372036854775807L;
            } else {
                z = false;
            }
        }
        zzgsw.zza(z);
        this.zzc = j;
        return this;
    }

    public final zzlu zzd() {
        return new zzlu(this, null);
    }

    public final /* synthetic */ long zze() {
        return this.zza;
    }

    public final /* synthetic */ float zzf() {
        return this.zzb;
    }

    public final /* synthetic */ long zzg() {
        return this.zzc;
    }

    public /* synthetic */ zzlt(zzlu zzluVar, byte[] bArr) {
        this.zza = zzluVar.zza;
        this.zzb = zzluVar.zzb;
        this.zzc = zzluVar.zzc;
    }
}
