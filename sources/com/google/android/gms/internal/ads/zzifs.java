package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Iterator;
import retrofit2.q0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzifs implements Iterator {
    private final ArrayDeque zza;
    private zzick zzb;

    public /* synthetic */ zzifs(zzicn zzicnVar, byte[] bArr) {
        if (!(zzicnVar instanceof zzift)) {
            this.zza = null;
            this.zzb = (zzick) zzicnVar;
            return;
        }
        zzift zziftVar = (zzift) zzicnVar;
        ArrayDeque arrayDeque = new ArrayDeque(zziftVar.zzp());
        this.zza = arrayDeque;
        arrayDeque.push(zziftVar);
        this.zzb = zzb(zziftVar.zzo());
    }

    private final zzick zzb(zzicn zzicnVar) {
        while (zzicnVar instanceof zzift) {
            zzift zziftVar = (zzift) zzicnVar;
            this.zza.push(zziftVar);
            zzicnVar = zziftVar.zzo();
        }
        return (zzick) zzicnVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzick next() {
        zzick zzickVar = this.zzb;
        zzick zzickVar2 = null;
        if (zzickVar == null) {
            q0.a();
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque = this.zza;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            zzick zzickVarZzb = zzb(((zzift) arrayDeque.pop()).zzF());
            if (!zzickVarZzb.zzs()) {
                zzickVar2 = zzickVarZzb;
                break;
            }
        }
        this.zzb = zzickVar2;
        return zzickVar;
    }
}
