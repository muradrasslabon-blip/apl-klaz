package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzcop implements zzfeu {
    private final zzcol zza;
    private Context zzb;
    private String zzc;

    public /* synthetic */ zzcop(zzcol zzcolVar, byte[] bArr) {
        this.zza = zzcolVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfeu
    public final zzfev zza() {
        zzimq.zzc(this.zzb, Context.class);
        zzimq.zzc(this.zzc, String.class);
        return new zzcoq(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzfeu
    public final /* bridge */ /* synthetic */ zzfeu zzb(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfeu
    public final /* bridge */ /* synthetic */ zzfeu zzc(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }
}
