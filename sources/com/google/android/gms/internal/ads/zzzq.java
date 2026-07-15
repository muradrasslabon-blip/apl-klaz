package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class zzzq implements Comparator {
    static final /* synthetic */ zzzq zza = new zzzq();

    private /* synthetic */ zzzq() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return ((zzzp) Collections.max((List) obj)).compareTo((zzzp) Collections.max((List) obj2));
    }
}
