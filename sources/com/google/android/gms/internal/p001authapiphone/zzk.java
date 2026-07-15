package com.google.android.gms.internal.p001authapiphone;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzk extends zza implements IInterface {
    public zzk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
    }

    public final void zzc(zzm zzmVar) {
        Parcel parcelZza = zza();
        zzc.zzb(parcelZza, zzmVar);
        zzb(1, parcelZza);
    }

    public final void zzd(String str, zzm zzmVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzc.zzb(parcelZza, zzmVar);
        zzb(2, parcelZza);
    }

    public final void zze(IStatusCallback iStatusCallback) {
        Parcel parcelZza = zza();
        zzc.zzb(parcelZza, iStatusCallback);
        zzb(3, parcelZza);
    }

    public final void zzf(zze zzeVar) {
        Parcel parcelZza = zza();
        zzc.zzb(parcelZza, zzeVar);
        zzb(4, parcelZza);
    }

    public final void zzg(String str, zzj zzjVar) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzc.zzb(parcelZza, zzjVar);
        zzb(5, parcelZza);
    }

    public final void zzh(IStatusCallback iStatusCallback) {
        Parcel parcelZza = zza();
        zzc.zzb(parcelZza, iStatusCallback);
        zzb(6, parcelZza);
    }
}
