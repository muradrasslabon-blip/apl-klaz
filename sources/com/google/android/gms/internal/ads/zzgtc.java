package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgtc extends zzgtj {
    final /* synthetic */ zzgsk zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgtc(zzgtl zzgtlVar, CharSequence charSequence, zzgsk zzgskVar) {
        super(zzgtlVar, charSequence);
        this.zza = zzgskVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgtj
    public final int zzc(int i) {
        CharSequence charSequence = ((zzgtj) this).zzb;
        int length = charSequence.length();
        zzgsw.zzn(i, length, "index");
        while (i < length) {
            if (this.zza.zzb(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgtj
    public final int zzd(int i) {
        return i + 1;
    }
}
