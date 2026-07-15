package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbuu extends zzbds implements zzbuw {
    public zzbuu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zze() {
        zzda(1, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzf() {
        zzda(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzg(int i) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        zzda(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzh() {
        zzda(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzi() {
        zzda(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzj() {
        zzda(6, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzk() {
        zzda(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzl(String str, String str2) {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzda(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzm(zzbmj zzbmjVar, String str) {
        Parcel parcelZza = zza();
        zzbdu.zze(parcelZza, zzbmjVar);
        parcelZza.writeString(str);
        zzda(10, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzn() {
        zzda(11, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzo() {
        zzda(13, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzp(zzcbp zzcbpVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzq() {
        zzda(15, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzr(zzcbt zzcbtVar) {
        Parcel parcelZza = zza();
        zzbdu.zze(parcelZza, zzcbtVar);
        zzda(16, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzs(int i) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzt() {
        zzda(18, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzu() {
        zzda(20, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzv(String str) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzw(int i, String str) {
        Parcel parcelZza = zza();
        parcelZza.writeInt(i);
        parcelZza.writeString(str);
        zzda(22, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzx(com.google.android.gms.ads.internal.client.zze zzeVar) {
        Parcel parcelZza = zza();
        zzbdu.zzc(parcelZza, zzeVar);
        zzda(23, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzy(com.google.android.gms.ads.internal.client.zze zzeVar) {
        Parcel parcelZza = zza();
        zzbdu.zzc(parcelZza, zzeVar);
        zzda(24, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbuw
    public final void zzz() {
        zzda(25, zza());
    }
}
