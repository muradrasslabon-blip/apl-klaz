package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcac extends zzbds implements zzcae {
    public zzcac(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.zzcae
    public final void zze(zzcar zzcarVar, zzcai zzcaiVar) {
        Parcel parcelZza = zza();
        zzbdu.zzc(parcelZza, zzcarVar);
        zzbdu.zze(parcelZza, zzcaiVar);
        zzda(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzcae
    public final void zzf(zzcar zzcarVar, zzcai zzcaiVar) {
        Parcel parcelZza = zza();
        zzbdu.zzc(parcelZza, zzcarVar);
        zzbdu.zze(parcelZza, zzcaiVar);
        zzda(5, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzcae
    public final void zzg(zzcar zzcarVar, zzcai zzcaiVar) {
        Parcel parcelZza = zza();
        zzbdu.zzc(parcelZza, zzcarVar);
        zzbdu.zze(parcelZza, zzcaiVar);
        zzda(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzcae
    public final void zzh(String str, zzcai zzcaiVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzbdu.zze(parcelZza, zzcaiVar);
        zzda(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzcae
    public final void zzi(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzda(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzcae
    public final void zzj(zzcaa zzcaaVar, zzcaj zzcajVar) {
        throw null;
    }
}
