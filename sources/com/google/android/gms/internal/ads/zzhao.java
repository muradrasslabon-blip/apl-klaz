package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzhab;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
abstract class zzhao extends zzhab.zzf {
    private static final zzhal zzbp;
    private static final zzhbq zzbq = new zzhbq(zzhao.class);
    volatile int remainingField;
    volatile Set<Throwable> seenExceptionsField = null;

    static {
        Throwable th;
        zzhal zzhanVar;
        byte[] bArr = null;
        try {
            zzhanVar = new zzham(bArr);
            th = null;
        } catch (Throwable th2) {
            th = th2;
            zzhanVar = new zzhan(bArr);
        }
        zzbp = zzhanVar;
        if (th != null) {
            zzbq.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
    }

    public zzhao(int i) {
        this.remainingField = i;
    }

    public final Set zzB() {
        Set<Throwable> set = this.seenExceptionsField;
        if (set != null) {
            return set;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        zzf(setNewSetFromMap);
        zzbp.zza(this, null, setNewSetFromMap);
        Set<Throwable> set2 = this.seenExceptionsField;
        Objects.requireNonNull(set2);
        return set2;
    }

    public final int zzC() {
        return zzbp.zzb(this);
    }

    public abstract void zzf(Set set);
}
