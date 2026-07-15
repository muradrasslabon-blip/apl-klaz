package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgcd implements zzimi {
    private final zzimr zza;

    private zzgcd(zzimr zzimrVar) {
        this.zza = zzimrVar;
    }

    public static zzgcd zza(zzimr zzimrVar) {
        return new zzgcd(zzimrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimx, com.google.android.gms.internal.ads.zzimw
    public final /* bridge */ /* synthetic */ Object zzb() {
        File dir = ((Context) this.zza.zzb()).getDir("yqzdkcache", 0);
        zzimq.zzb(dir);
        return dir;
    }
}
