package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class zzaoy implements Comparator {
    static final /* synthetic */ zzaoy zza = new zzaoy();

    private /* synthetic */ zzaoy() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return Long.compare(((zzaop) obj).zzb, ((zzaop) obj2).zzb);
    }
}
