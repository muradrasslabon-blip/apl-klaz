package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzimt {
    private final List zza;
    private final List zzb;

    public /* synthetic */ zzimt(int i, int i2, zzims zzimsVar) {
        this.zza = zzimf.zza(i);
        this.zzb = zzimf.zza(i2);
    }

    public final zzimt zza(zzimr zzimrVar) {
        this.zza.add(zzimrVar);
        return this;
    }

    public final zzimt zzb(zzimr zzimrVar) {
        this.zzb.add(zzimrVar);
        return this;
    }

    public final zzimu zzc() {
        return new zzimu(this.zza, this.zzb, null);
    }
}
