package com.google.android.gms.internal.p001authapiphone;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.phone.IncomingCallRetrieverRequest;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzh extends zza implements IInterface {
    public zzh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.phone.internal.IMissedCallRetrieverService");
    }

    public final void zzc(zzg zzgVar, IncomingCallRetrieverRequest incomingCallRetrieverRequest) {
        Parcel parcelZza = zza();
        zzc.zzb(parcelZza, zzgVar);
        if (incomingCallRetrieverRequest == null) {
            parcelZza.writeInt(0);
        } else {
            parcelZza.writeInt(1);
            incomingCallRetrieverRequest.writeToParcel(parcelZza, 0);
        }
        zzb(1, parcelZza);
    }

    public final void zzd(zzg zzgVar) {
        Parcel parcelZza = zza();
        zzc.zzb(parcelZza, zzgVar);
        zzb(2, parcelZza);
    }
}
