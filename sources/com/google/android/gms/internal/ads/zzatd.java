package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzatd {
    public final Object zza;
    public final zzasg zzb;
    public final zzatg zzc;
    public boolean zzd;

    private zzatd(zzatg zzatgVar) {
        this.zzd = false;
        this.zza = null;
        this.zzb = null;
        this.zzc = zzatgVar;
    }

    public static zzatd zza(Object obj, zzasg zzasgVar) {
        return new zzatd(obj, zzasgVar);
    }

    public static zzatd zzb(zzatg zzatgVar) {
        return new zzatd(zzatgVar);
    }

    public final boolean zzc() {
        return this.zzc == null;
    }

    private zzatd(Object obj, zzasg zzasgVar) {
        this.zzd = false;
        this.zza = obj;
        this.zzb = zzasgVar;
        this.zzc = null;
    }
}
