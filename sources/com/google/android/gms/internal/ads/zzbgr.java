package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbgr extends zzbds implements IInterface {
    public zzbgr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    public final zzbgm zze(zzbgp zzbgpVar) {
        Parcel parcelZza = zza();
        zzbdu.zzc(parcelZza, zzbgpVar);
        Parcel parcelZzcZ = zzcZ(1, parcelZza);
        zzbgm zzbgmVar = (zzbgm) zzbdu.zzb(parcelZzcZ, zzbgm.CREATOR);
        parcelZzcZ.recycle();
        return zzbgmVar;
    }

    public final zzbgm zzf(zzbgp zzbgpVar) {
        Parcel parcelZza = zza();
        zzbdu.zzc(parcelZza, zzbgpVar);
        Parcel parcelZzcZ = zzcZ(2, parcelZza);
        zzbgm zzbgmVar = (zzbgm) zzbdu.zzb(parcelZzcZ, zzbgm.CREATOR);
        parcelZzcZ.recycle();
        return zzbgmVar;
    }

    public final long zzg(zzbgp zzbgpVar) {
        Parcel parcelZza = zza();
        zzbdu.zzc(parcelZza, zzbgpVar);
        Parcel parcelZzcZ = zzcZ(3, parcelZza);
        long j = parcelZzcZ.readLong();
        parcelZzcZ.recycle();
        return j;
    }
}
