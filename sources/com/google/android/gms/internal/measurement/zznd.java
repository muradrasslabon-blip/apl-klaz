package com.google.android.gms.internal.measurement;

import com.braze.l1;
import com.google.android.exoplayer2.extractor.mp3.c;
import com.google.android.exoplayer2.metadata.icy.b;
import com.google.common.collect.g1;
import com.google.common.collect.l0;
import com.google.common.collect.m0;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class zznd {
    private static final zznd zza = new zznd(zzmw.zzb(), zzmq.zzi());
    private final zzmw zzb;
    private final zzmq zzc;

    private zznd(zzmw zzmwVar, zzmq zzmqVar) {
        zzmwVar.getClass();
        this.zzb = zzmwVar;
        this.zzc = zzmqVar;
    }

    public static zznd zza() {
        return zza;
    }

    public static zznd zzb(zzacv zzacvVar, boolean z) throws zzaeh {
        zzmw zzmwVar;
        int iZzr = zzacvVar.zzr();
        if (iZzr > 1) {
            c.r(b.o(new StringBuilder(String.valueOf(iZzr).length() + 44), "Unsupported version: ", iZzr, ". Current version is: 1"));
            return null;
        }
        zzacvVar.zzr();
        int iZzD = zzacvVar.zzD(zzacvVar.zzp());
        zzmq zzmqVarZzh = zzmq.zzh(zzacvVar, zzadf.zza());
        zzacvVar.zzE(iZzD);
        zzmu zzmuVarZza = zzmu.zza();
        try {
            if (z) {
                int iZzD2 = zzacvVar.zzD(zzacvVar.zzp());
                zzmwVar = (zzmw) zzmuVarZza.zzc(zzacvVar, zznb.zza);
                if (zzacvVar.zzF() != 0) {
                    throw new zzaeh("Unexpected bytes remaining after FlagsBlob parsing.");
                }
                zzacvVar.zzE(iZzD2);
            } else {
                zzmwVar = (zzmw) zzmuVarZza.zzb(zzacvVar.zzo(), zznc.zza);
            }
            zzmuVarZza.close();
            return new zznd(zzmwVar, zzmqVarZzh);
        } catch (Throwable th) {
            try {
                zzmuVarZza.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final zzmw zzc() {
        g1 g1VarA;
        zzmq zzmqVar = this.zzc;
        int iZze = zzmqVar.zze();
        zzmw zzmwVar = this.zzb;
        if (iZze <= 0) {
            return zzmwVar;
        }
        Collection<zzmi> collectionValues = zzmqVar.zzf().values();
        if (collectionValues == null) {
            g1VarA = g1.g;
        } else {
            l0 l0VarA = m0.a();
            for (zzmi zzmiVar : collectionValues) {
                int iZzq = zzmiVar.zzq();
                int i = iZzq - 1;
                if (iZzq == 0) {
                    throw null;
                }
                if (i == 0) {
                    l0VarA.b(zzmiVar.zza(), Long.valueOf(zzmiVar.zzb()));
                } else if (i == 1) {
                    l0VarA.b(zzmiVar.zza(), Boolean.valueOf(zzmiVar.zzc()));
                } else if (i == 2) {
                    l0VarA.b(zzmiVar.zza(), Double.valueOf(zzmiVar.zzd()));
                } else if (i == 3) {
                    l0VarA.b(zzmiVar.zza(), zzmiVar.zze());
                } else {
                    if (i != 4) {
                        l1.a("Could not serialize Flag for override: ".concat(String.valueOf(zzmiVar.zza())));
                        return null;
                    }
                    l0VarA.b(zzmiVar.zza(), zzmiVar.zzf().zzm());
                }
            }
            g1VarA = l0VarA.a(false);
        }
        return zzmw.zza(zzmwVar, g1VarA);
    }

    public final String zzd() {
        return this.zzc.zza();
    }

    public final String zze() {
        return this.zzc.zzc();
    }

    public final long zzf() {
        return this.zzc.zzd();
    }

    public final zzacr zzg() {
        return this.zzc.zzb();
    }

    public final Map zzh() {
        zzmq zzmqVar = this.zzc;
        if (zzmqVar.zze() == 0) {
            return null;
        }
        return zzmqVar.zzf();
    }

    public final boolean zzi() {
        if (this.zzb.zze().isEmpty()) {
            return zzmq.zzi().equals(this.zzc);
        }
        return false;
    }
}
