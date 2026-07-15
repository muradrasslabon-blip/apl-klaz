package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzfto extends zzgvr {
    private final LinkedList zza = new LinkedList();

    @Override // com.google.android.gms.internal.ads.zzgvo, java.util.Collection, java.util.Queue
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzfsy zzfsyVar = (zzfsy) obj;
        int iZzf = zzfsyVar.zzf();
        LinkedList linkedList = this.zza;
        if (iZzf != 3) {
            linkedList.add(zzfsyVar);
            return true;
        }
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            zzfsy zzfsyVar2 = (zzfsy) listIterator.next();
            if (zzfsyVar2.zzf() == 3) {
                double dZze = zzfsyVar2.zze();
                double dZze2 = zzfsyVar.zze();
                if (dZze < dZze2 || (dZze == dZze2 && zzfsyVar2.zzc() > zzfsyVar.zzc())) {
                    listIterator.set(zzfsyVar);
                    zzfsyVar = zzfsyVar2;
                }
            }
        }
        linkedList.add(zzfsyVar);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgvr
    public final Queue zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgvo, com.google.android.gms.internal.ads.zzgvq
    public final /* synthetic */ Object zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgvr, com.google.android.gms.internal.ads.zzgvo
    public final /* synthetic */ Collection zzc() {
        return this.zza;
    }
}
