package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzxc {
    public final Object zza;
    public final int zzb;
    public final int zzc;
    public final long zzd;
    public final int zze;

    private zzxc(Object obj, int i, int i2, long j, int i3) {
        this.zza = obj;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = j;
        this.zze = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzxc)) {
            return false;
        }
        zzxc zzxcVar = (zzxc) obj;
        return this.zza.equals(zzxcVar.zza) && this.zzb == zzxcVar.zzb && this.zzc == zzxcVar.zzc && this.zzd == zzxcVar.zzd && this.zze == zzxcVar.zze;
    }

    public final int hashCode() {
        return ((((((((this.zza.hashCode() + 527) * 31) + this.zzb) * 31) + this.zzc) * 31) + ((int) this.zzd)) * 31) + this.zze;
    }

    public final zzxc zza(Object obj) {
        return this.zza.equals(obj) ? this : new zzxc(obj, this.zzb, this.zzc, this.zzd, this.zze);
    }

    public final boolean zzb() {
        return this.zzb != -1;
    }

    public zzxc(Object obj, int i, int i2, long j) {
        this(obj, i, i2, j, -1);
    }

    public zzxc(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public zzxc(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }
}
