package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhar extends zzhat {
    public zzhar(zzgvv zzgvvVar, boolean z) {
        super(zzgvvVar, z);
        zze();
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final /* bridge */ /* synthetic */ Object zzD(List list) {
        ArrayList arrayListZzb = zzgwz.zzb(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzhas zzhasVar = (zzhas) it.next();
            arrayListZzb.add(zzhasVar != null ? zzhasVar.zza : null);
        }
        return Collections.unmodifiableList(arrayListZzb);
    }
}
