package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcah extends zzbdt implements zzcai {
    public zzcah() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbdt
    public final boolean zzdd(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) zzbdu.zzb(parcel, ParcelFileDescriptor.CREATOR);
            zzbdu.zzh(parcel);
            zze(parcelFileDescriptor);
        } else if (i == 2) {
            com.google.android.gms.ads.internal.util.zzba zzbaVar = (com.google.android.gms.ads.internal.util.zzba) zzbdu.zzb(parcel, com.google.android.gms.ads.internal.util.zzba.CREATOR);
            zzbdu.zzh(parcel);
            zzf(zzbaVar);
        } else {
            if (i != 3) {
                return false;
            }
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) zzbdu.zzb(parcel, ParcelFileDescriptor.CREATOR);
            zzcar zzcarVar = (zzcar) zzbdu.zzb(parcel, zzcar.CREATOR);
            zzbdu.zzh(parcel);
            zzg(parcelFileDescriptor2, zzcarVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
