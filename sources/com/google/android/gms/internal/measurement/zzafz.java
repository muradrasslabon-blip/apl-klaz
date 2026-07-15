package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.extractor.mp3.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzafz {
    private static volatile int zza = 100;

    public abstract void zza(Object obj, int i, long j);

    public abstract void zzb(Object obj, int i, int i2);

    public abstract void zzc(Object obj, int i, long j);

    public abstract void zzd(Object obj, int i, zzacr zzacrVar);

    public abstract void zze(Object obj, int i, Object obj2);

    public abstract Object zzf();

    public abstract Object zzg(Object obj);

    public abstract Object zzh(Object obj);

    public abstract void zzi(Object obj, Object obj2);

    public abstract void zzj(Object obj);

    public final boolean zzk(Object obj, zzafo zzafoVar, int i) throws zzaeh {
        int iZzc = zzafoVar.zzc();
        int i2 = iZzc >>> 3;
        int i3 = iZzc & 7;
        if (i3 == 0) {
            zza(obj, i2, zzafoVar.zzh());
            return true;
        }
        if (i3 == 1) {
            zzc(obj, i2, zzafoVar.zzj());
            return true;
        }
        if (i3 == 2) {
            zzd(obj, i2, zzafoVar.zzq());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                if (i != 0) {
                    return false;
                }
                c.r("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i3 == 5) {
                zzb(obj, i2, zzafoVar.zzk());
                return true;
            }
            c.q();
            return false;
        }
        Object objZzf = zzf();
        int i4 = i2 << 3;
        int i5 = i + 1;
        if (i5 >= zza) {
            c.r("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (zzafoVar.zzb() != Integer.MAX_VALUE && zzk(objZzf, zzafoVar, i5)) {
        }
        if ((i4 | 4) == zzafoVar.zzc()) {
            zze(obj, i2, zzg(objZzf));
            return true;
        }
        c.r("Protocol message end-group tag did not match expected tag.");
        return false;
    }
}
