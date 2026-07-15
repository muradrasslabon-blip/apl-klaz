package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class zzdsp implements zzgsn {
    static final /* synthetic */ zzdsp zza = new zzdsp();

    private /* synthetic */ zzdsp() {
    }

    @Override // com.google.android.gms.internal.ads.zzgsn
    public final /* synthetic */ Object apply(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (zzbld zzbldVar : (List) obj) {
            if (zzbldVar != null) {
                arrayList.add(zzbldVar);
            }
        }
        return arrayList;
    }
}
