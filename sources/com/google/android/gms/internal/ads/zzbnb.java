package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbnb extends zzbds implements zzbnd {
    public zzbnb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbnd
    public final void zze(zzbnj zzbnjVar) {
        Parcel parcelZza = zza();
        zzbdu.zze(parcelZza, zzbnjVar);
        zzda(1, parcelZza);
    }
}
