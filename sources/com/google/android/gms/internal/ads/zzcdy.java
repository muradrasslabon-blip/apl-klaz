package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.exoplayer2.metadata.icy.b;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzcdy extends zzbds implements zzcea {
    public zzcdy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    @Override // com.google.android.gms.internal.ads.zzcea
    public final void zze(IObjectWrapper iObjectWrapper, zzcee zzceeVar, zzcdx zzcdxVar) {
        Parcel parcelZza = zza();
        zzbdu.zze(parcelZza, iObjectWrapper);
        zzbdu.zzc(parcelZza, zzceeVar);
        zzbdu.zze(parcelZza, zzcdxVar);
        zzda(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzcea
    public final void zzf(IObjectWrapper iObjectWrapper) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcea
    public final void zzg(List list, IObjectWrapper iObjectWrapper, zzbze zzbzeVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcea
    public final void zzh(List list, IObjectWrapper iObjectWrapper, zzbze zzbzeVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcea
    public final void zzi(zzbzh zzbzhVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcea
    public final void zzj(IObjectWrapper iObjectWrapper) {
        Parcel parcelZza = zza();
        zzbdu.zze(parcelZza, iObjectWrapper);
        zzda(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzcea
    public final void zzk(List list, IObjectWrapper iObjectWrapper, zzbze zzbzeVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcea
    public final void zzl(List list, IObjectWrapper iObjectWrapper, zzbze zzbzeVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzcea
    public final IObjectWrapper zzm(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, String str, IObjectWrapper iObjectWrapper3) {
        Parcel parcelZza = zza();
        zzbdu.zze(parcelZza, iObjectWrapper);
        zzbdu.zze(parcelZza, iObjectWrapper2);
        parcelZza.writeString(str);
        zzbdu.zze(parcelZza, iObjectWrapper3);
        return b.i(zzcZ(11, parcelZza));
    }
}
