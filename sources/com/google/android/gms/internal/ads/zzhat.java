package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
abstract class zzhat extends zzhak {
    private List zza;

    public zzhat(zzgvv zzgvvVar, boolean z) {
        super(zzgvvVar, z, true);
        List listZzb = zzgvvVar.isEmpty() ? Collections.EMPTY_LIST : zzgwz.zzb(zzgvvVar.size());
        for (int i = 0; i < zzgvvVar.size(); i++) {
            listZzb.add(null);
        }
        this.zza = listZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhak
    public final void zzA(int i) {
        super.zzA(i);
        this.zza = null;
    }

    public abstract Object zzD(List list);

    @Override // com.google.android.gms.internal.ads.zzhak
    public final void zzw(int i, Object obj) {
        List list = this.zza;
        if (list != null) {
            list.set(i, new zzhas(obj));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhak
    public final void zzx() {
        List list = this.zza;
        if (list != null) {
            zza(zzD(list));
        }
    }
}
