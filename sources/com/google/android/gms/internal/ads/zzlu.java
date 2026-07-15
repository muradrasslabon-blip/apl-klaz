package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzlu {
    public final long zza;
    public final float zzb;
    public final long zzc;

    public /* synthetic */ zzlu(zzlt zzltVar, byte[] bArr) {
        this.zza = zzltVar.zze();
        this.zzb = zzltVar.zzf();
        this.zzc = zzltVar.zzg();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzlu)) {
            return false;
        }
        zzlu zzluVar = (zzlu) obj;
        return this.zza == zzluVar.zza && this.zzb == zzluVar.zzb && this.zzc == zzluVar.zzc;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.zza), Float.valueOf(this.zzb), Long.valueOf(this.zzc));
    }

    public final zzlt zza() {
        return new zzlt(this, null);
    }
}
