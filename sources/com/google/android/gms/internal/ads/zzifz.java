package com.google.android.gms.internal.ads;

import com.braze.l1;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzifz implements Iterator {
    final /* synthetic */ zzigb zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    public /* synthetic */ zzifz(zzigb zzigbVar, byte[] bArr) {
        Objects.requireNonNull(zzigbVar);
        this.zza = zzigbVar;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzk().entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.zzb + 1;
        zzigb zzigbVar = this.zza;
        if (i >= zzigbVar.zzj()) {
            return !zzigbVar.zzk().isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i = this.zzb + 1;
        this.zzb = i;
        zzigb zzigbVar = this.zza;
        return i < zzigbVar.zzj() ? (zzify) zzigbVar.zzi()[i] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            l1.a("remove() was called before next()");
            return;
        }
        this.zzc = false;
        zzigb zzigbVar = this.zza;
        zzigbVar.zzh();
        int i = this.zzb;
        if (i >= zzigbVar.zzj()) {
            zza().remove();
        } else {
            this.zzb = i - 1;
            zzigbVar.zzg(i);
        }
    }
}
