package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zznb {
    public static final zznb zza = new zznb(new zzna());
    public final zzgwj zzb;
    public final Double zzc = null;
    public final Double zzd = null;
    public final boolean zze = true;
    public final boolean zzf = true;
    public final boolean zzi = true;
    public final boolean zzg = true;
    public final boolean zzh = true;

    private zznb(zzna zznaVar) {
        this.zzb = zznaVar.zza();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zznb) && this.zzb.equals(((zznb) obj).zzb);
    }

    public final int hashCode() {
        zzgwj zzgwjVar = this.zzb;
        Boolean bool = Boolean.TRUE;
        return Objects.hash(zzgwjVar, null, null, bool, bool, bool, bool, bool);
    }
}
