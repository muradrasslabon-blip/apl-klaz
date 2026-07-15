package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzeem implements zzimi {
    private final zzimr zza;

    private zzeem(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzeem zzc(zzimr zzimrVar) {
        return new zzeem(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final String zzb() {
        String packageName = ((zzcng) this.zza).zza().getPackageName();
        zzimq.zzb(packageName);
        return packageName;
    }
}
