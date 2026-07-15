package com.google.android.gms.internal.maps;

import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.exoplayer2.metadata.icy.b;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.PinConfig;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzi extends zza implements zzk {
    public zzi(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final IObjectWrapper zzd() {
        return b.i(zzJ(4, zza()));
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final IObjectWrapper zze(float f) {
        Parcel parcelZza = zza();
        parcelZza.writeFloat(f);
        return b.i(zzJ(5, parcelZza));
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final IObjectWrapper zzf(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        return b.i(zzJ(2, parcelZza));
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final IObjectWrapper zzg(Bitmap bitmap) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, bitmap);
        return b.i(zzJ(6, parcelZza));
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final IObjectWrapper zzh(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        return b.i(zzJ(3, parcelZza));
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final IObjectWrapper zzi(String str) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        return b.i(zzJ(7, parcelZza));
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final IObjectWrapper zzj(PinConfig pinConfig) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, pinConfig);
        return b.i(zzJ(8, parcelZza));
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final IObjectWrapper zzk(int i) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        return b.i(zzJ(1, parcelZza));
    }
}
