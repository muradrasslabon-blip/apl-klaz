package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgpx extends zzbds implements zzgpz {
    public zzgpx(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.lmd.protocol.ILmdOverlayService");
    }

    @Override // com.google.android.gms.internal.ads.zzgpz
    public final void zze(String str, Bundle bundle, zzgqb zzgqbVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzbdu.zzc(parcelZza, bundle);
        zzbdu.zze(parcelZza, zzgqbVar);
        zzdb(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzgpz
    public final void zzf(Bundle bundle, zzgqb zzgqbVar) {
        Parcel parcelZza = zza();
        zzbdu.zzc(parcelZza, bundle);
        zzbdu.zze(parcelZza, zzgqbVar);
        zzdb(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzgpz
    public final void zzg(Bundle bundle, zzgqb zzgqbVar) {
        Parcel parcelZza = zza();
        zzbdu.zzc(parcelZza, bundle);
        zzbdu.zze(parcelZza, zzgqbVar);
        zzdb(3, parcelZza);
    }
}
