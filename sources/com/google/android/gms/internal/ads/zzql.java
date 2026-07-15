package com.google.android.gms.internal.ads;

import com.braze.l1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzql {
    private boolean zza;
    private boolean zzb;
    private boolean zzc;

    public final zzql zza(boolean z) {
        this.zza = z;
        return this;
    }

    public final zzql zzb(boolean z) {
        this.zzb = z;
        return this;
    }

    public final zzql zzc(boolean z) {
        this.zzc = z;
        return this;
    }

    public final zzqm zzd() {
        if (this.zza || !(this.zzb || this.zzc)) {
            return new zzqm(this, null);
        }
        l1.a("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public final /* synthetic */ boolean zze() {
        return this.zza;
    }

    public final /* synthetic */ boolean zzf() {
        return this.zzb;
    }

    public final /* synthetic */ boolean zzg() {
        return this.zzc;
    }
}
