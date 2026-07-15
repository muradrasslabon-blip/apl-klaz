package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbml extends zzbds implements zzbmn {
    public zzbml(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbmn
    public final void zze(zzbme zzbmeVar) {
        Parcel parcelZza = zza();
        zzbdu.zze(parcelZza, zzbmeVar);
        zzda(1, parcelZza);
    }
}
