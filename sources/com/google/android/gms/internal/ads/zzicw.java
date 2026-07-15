package com.google.android.gms.internal.ads;

import com.braze.l1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzicw extends zzice {
    public static final /* synthetic */ int zzb = 0;
    private static final boolean zzc = zzigo.zza();
    Object zza;

    public /* synthetic */ zzicw(byte[] bArr) {
    }

    public static int zzE(int i) {
        if (i > 4096) {
            return 4096;
        }
        return i;
    }

    public static int zzF(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int zzG(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int zzH(zzifc zzifcVar) {
        int iZzbr = zzifcVar.zzbr();
        return zzF(iZzbr) + iZzbr;
    }

    public final void zzI() {
        if (zzy() > 0) {
            l1.a("Did not write as much data as expected.");
        } else {
            if (zzy() >= 0) {
                return;
            }
            l1.a("Wrote more data than expected.");
        }
    }

    public abstract void zzb(int i, int i2);

    public abstract void zzc(int i, int i2);

    public abstract void zzd(int i, int i2);

    public abstract void zze(int i, int i2);

    public abstract void zzf(int i, long j);

    public abstract void zzg(int i, long j);

    public abstract void zzh(int i, boolean z);

    public abstract void zzi(int i, String str);

    public abstract void zzj(int i, zzicn zzicnVar);

    public abstract void zzk(zzicn zzicnVar);

    public abstract void zzl(byte[] bArr, int i, int i2);

    public abstract void zzm(int i, zzifc zzifcVar);

    public abstract void zzn(int i, zzicn zzicnVar);

    public abstract void zzo(zzifc zzifcVar);

    public abstract void zzp(byte b);

    public abstract void zzq(int i);

    public abstract void zzr(int i);

    public abstract void zzs(int i);

    public abstract void zzt(long j);

    public abstract void zzu(long j);

    public abstract void zzw(String str);

    public abstract void zzx();

    public abstract int zzy();

    private zzicw() {
        throw null;
    }
}
