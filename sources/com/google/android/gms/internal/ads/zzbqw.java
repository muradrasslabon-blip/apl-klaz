package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbqw extends zzbds implements IInterface {
    public zzbqw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
    }

    public final void zze(zzbqq zzbqqVar, zzbqv zzbqvVar) {
        Parcel parcelZza = zza();
        zzbdu.zzc(parcelZza, zzbqqVar);
        zzbdu.zze(parcelZza, zzbqvVar);
        zzdb(2, parcelZza);
    }
}
