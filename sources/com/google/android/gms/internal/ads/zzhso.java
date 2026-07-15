package com.google.android.gms.internal.ads;

import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhso extends zzidr implements zzifd {
    private static final zzhso zzc;
    private static volatile zzifk zzd;
    private int zza;
    private zzied zzb = zzidr.zzbM();

    static {
        zzhso zzhsoVar = new zzhso();
        zzc = zzhsoVar;
        zzidr.zzbu(zzhso.class, zzhsoVar);
    }

    private zzhso() {
    }

    public static zzhso zze(byte[] bArr, zzidb zzidbVar) {
        return (zzhso) zzidr.zzbV(zzc, bArr, zzidbVar);
    }

    public static zzhso zzg(InputStream inputStream, zzidb zzidbVar) {
        return (zzhso) zzidr.zzbX(zzc, inputStream, zzidbVar);
    }

    public static zzhsl zzh() {
        return (zzhsl) zzc.zzbn();
    }

    public final int zza() {
        return this.zza;
    }

    public final List zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zzb.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzhsn zzd(int i) {
        return (zzhsn) this.zzb.get(i);
    }

    @Override // com.google.android.gms.internal.ads.zzidr
    public final Object zzdc(zzidq zzidqVar, Object obj, Object obj2) {
        zzifk zzidmVar;
        int iOrdinal = zzidqVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzidr.zzbv(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zza", "zzb", zzhsn.class});
        }
        if (iOrdinal == 3) {
            return new zzhso();
        }
        byte[] bArr = null;
        if (iOrdinal == 4) {
            return new zzhsl(bArr);
        }
        if (iOrdinal == 5) {
            return zzc;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzifk zzifkVar = zzd;
        if (zzifkVar != null) {
            return zzifkVar;
        }
        synchronized (zzhso.class) {
            try {
                zzidmVar = zzd;
                if (zzidmVar == null) {
                    zzidmVar = new zzidm(zzc);
                    zzd = zzidmVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzidmVar;
    }

    public final /* synthetic */ void zzi(int i) {
        this.zza = i;
    }

    public final /* synthetic */ void zzj(zzhsn zzhsnVar) {
        zzhsnVar.getClass();
        zzied zziedVar = this.zzb;
        if (!zziedVar.zza()) {
            this.zzb = zzidr.zzbN(zziedVar);
        }
        this.zzb.add(zzhsnVar);
    }
}
