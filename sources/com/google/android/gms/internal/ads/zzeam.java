package com.google.android.gms.internal.ads;

import com.amazon.device.ads.DTBAdSize;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzeam {
    private final zzbqe zza;

    public zzeam(zzbqe zzbqeVar) {
        this.zza = zzbqeVar;
    }

    private final void zzs(zzeal zzealVar) {
        String strZza = zzealVar.zza();
        String strConcat = "Dispatching AFMA event on publisher webview: ".concat(strZza);
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh(strConcat);
        this.zza.zzb(strZza);
    }

    public final void zza() {
        zzs(new zzeal("initialize", null));
    }

    public final void zzb(long j) {
        zzeal zzealVar = new zzeal("creation", null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("nativeObjectCreated");
        zzs(zzealVar);
    }

    public final void zzc(long j) {
        zzeal zzealVar = new zzeal("creation", null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("nativeObjectNotCreated");
        zzs(zzealVar);
    }

    public final void zzd(long j) {
        zzeal zzealVar = new zzeal(DTBAdSize.AAX_INTERSTITIAL_AD_SIZE, null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onNativeAdObjectNotAvailable");
        zzs(zzealVar);
    }

    public final void zze(long j) {
        zzeal zzealVar = new zzeal(DTBAdSize.AAX_INTERSTITIAL_AD_SIZE, null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onAdLoaded");
        zzs(zzealVar);
    }

    public final void zzf(long j, int i) {
        zzeal zzealVar = new zzeal(DTBAdSize.AAX_INTERSTITIAL_AD_SIZE, null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onAdFailedToLoad");
        zzealVar.zzd(Integer.valueOf(i));
        zzs(zzealVar);
    }

    public final void zzg(long j) {
        zzeal zzealVar = new zzeal(DTBAdSize.AAX_INTERSTITIAL_AD_SIZE, null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onAdOpened");
        zzs(zzealVar);
    }

    public final void zzh(long j) {
        zzeal zzealVar = new zzeal(DTBAdSize.AAX_INTERSTITIAL_AD_SIZE, null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onAdClicked");
        this.zza.zzb(zzealVar.zza());
    }

    public final void zzi(long j) {
        zzeal zzealVar = new zzeal(DTBAdSize.AAX_INTERSTITIAL_AD_SIZE, null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onAdClosed");
        zzs(zzealVar);
    }

    public final void zzj(long j) {
        zzeal zzealVar = new zzeal("rewarded", null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onNativeAdObjectNotAvailable");
        zzs(zzealVar);
    }

    public final void zzk(long j) {
        zzeal zzealVar = new zzeal("rewarded", null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onRewardedAdLoaded");
        zzs(zzealVar);
    }

    public final void zzl(long j, int i) {
        zzeal zzealVar = new zzeal("rewarded", null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onRewardedAdFailedToLoad");
        zzealVar.zzd(Integer.valueOf(i));
        zzs(zzealVar);
    }

    public final void zzm(long j) {
        zzeal zzealVar = new zzeal("rewarded", null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onRewardedAdOpened");
        zzs(zzealVar);
    }

    public final void zzn(long j, int i) {
        zzeal zzealVar = new zzeal("rewarded", null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onRewardedAdFailedToShow");
        zzealVar.zzd(Integer.valueOf(i));
        zzs(zzealVar);
    }

    public final void zzo(long j) {
        zzeal zzealVar = new zzeal("rewarded", null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onRewardedAdClosed");
        zzs(zzealVar);
    }

    public final void zzp(long j, zzcbt zzcbtVar) {
        zzeal zzealVar = new zzeal("rewarded", null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onUserEarnedReward");
        zzealVar.zze(zzcbtVar.zze());
        zzealVar.zzf(Integer.valueOf(zzcbtVar.zzf()));
        zzs(zzealVar);
    }

    public final void zzq(long j) {
        zzeal zzealVar = new zzeal("rewarded", null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onAdImpression");
        zzs(zzealVar);
    }

    public final void zzr(long j) {
        zzeal zzealVar = new zzeal("rewarded", null);
        zzealVar.zzb(Long.valueOf(j));
        zzealVar.zzc("onAdClicked");
        zzs(zzealVar);
    }
}
