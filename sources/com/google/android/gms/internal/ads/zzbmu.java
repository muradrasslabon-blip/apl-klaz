package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbmu extends zzbds implements zzbmw {
    public zzbmu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbmw
    public final void zze(zzbmj zzbmjVar) {
        Parcel parcelZza = zza();
        zzbdu.zze(parcelZza, zzbmjVar);
        zzda(1, parcelZza);
    }
}
