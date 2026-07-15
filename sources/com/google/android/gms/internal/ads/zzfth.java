package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class zzfth implements Comparator {
    static final /* synthetic */ zzfth zza = new zzfth();

    private /* synthetic */ zzfth() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zzfsy zzfsyVar = (zzfsy) obj2;
        zzfsy zzfsyVar2 = (zzfsy) obj;
        int iCompare = Double.compare(zzfsyVar.zze(), zzfsyVar2.zze());
        return iCompare == 0 ? Long.compare(zzfsyVar2.zzd(), zzfsyVar.zzd()) : iCompare;
    }
}
