package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgtd extends zzgtj {
    final /* synthetic */ zzgsl zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgtd(zzgtl zzgtlVar, CharSequence charSequence, zzgsl zzgslVar) {
        super(zzgtlVar, charSequence);
        this.zza = zzgslVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgtj
    public final int zzc(int i) {
        Matcher matcher = ((zzgso) this.zza).zza;
        if (matcher.find(i)) {
            return matcher.start();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgtj
    public final int zzd(int i) {
        return ((zzgso) this.zza).zza.end();
    }
}
