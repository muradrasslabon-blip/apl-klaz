package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class zzzs implements Comparator {
    static final /* synthetic */ zzzs zza = new zzzs();

    private /* synthetic */ zzzs() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return ((zzaag) ((List) obj).get(0)).compareTo((zzaag) ((List) obj2).get(0));
    }
}
