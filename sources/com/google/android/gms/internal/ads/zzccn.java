package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.rewarded.RewardItem;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzccn extends zzcbs {
    private final String zza;
    private final int zzb;

    public zzccn(RewardItem rewardItem) {
        this(rewardItem != null ? rewardItem.getType() : "", rewardItem != null ? rewardItem.getAmount() : 1);
    }

    @Override // com.google.android.gms.internal.ads.zzcbt
    public final String zze() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcbt
    public final int zzf() {
        return this.zzb;
    }

    public zzccn(String str, int i) {
        this.zza = str;
        this.zzb = i;
    }
}
