package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgte extends zzgtj {
    public zzgte(zzgtl zzgtlVar, CharSequence charSequence, int i) {
        super(zzgtlVar, charSequence);
    }

    @Override // com.google.android.gms.internal.ads.zzgtj
    public final int zzc(int i) {
        int i2 = i + 4000;
        if (i2 < ((zzgtj) this).zzb.length()) {
            return i2;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgtj
    public final int zzd(int i) {
        return i;
    }
}
