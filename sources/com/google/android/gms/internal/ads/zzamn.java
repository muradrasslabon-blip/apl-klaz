package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
final class zzamn {
    public int zza;
    public long zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public final int[] zzf = new int[255];
    private final zzes zzg = new zzes(255);

    public final void zza() {
        this.zza = 0;
        this.zzb = 0L;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (r10 == (-1)) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        if (r9.zzn() >= r10) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r9.zzd(1) != (-1)) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzb(com.google.android.gms.internal.ads.zzafq r9, long r10) {
        /*
            r8 = this;
            long r0 = r9.zzn()
            long r2 = r9.zzm()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            com.google.android.gms.internal.ads.zzgsw.zza(r0)
            com.google.android.gms.internal.ads.zzes r8 = r8.zzg
            r0 = 4
            r8.zza(r0)
        L1a:
            r3 = -1
            int r3 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r3 == 0) goto L2c
            long r4 = r9.zzn()
            r6 = 4
            long r4 = r4 + r6
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 < 0) goto L2c
            goto L4c
        L2c:
            byte[] r4 = r8.zzi()
            boolean r4 = com.google.android.gms.internal.ads.zzaft.zze(r9, r4, r1, r0, r2)
            if (r4 == 0) goto L4c
            r8.zzh(r1)
            long r3 = r8.zzz()
            r5 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L48
            r9.zzl()
            return r2
        L48:
            r9.zzf(r2)
            goto L1a
        L4c:
            if (r3 == 0) goto L56
            long r4 = r9.zzn()
            int r8 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r8 >= 0) goto L5d
        L56:
            int r8 = r9.zzd(r2)
            r0 = -1
            if (r8 != r0) goto L4c
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzamn.zzb(com.google.android.gms.internal.ads.zzafq, long):boolean");
    }

    public final boolean zzc(zzafq zzafqVar, boolean z) throws zzat {
        zza();
        zzes zzesVar = this.zzg;
        zzesVar.zza(27);
        if (zzaft.zze(zzafqVar, zzesVar.zzi(), 0, 27, z) && zzesVar.zzz() == 1332176723) {
            if (zzesVar.zzs() != 0) {
                if (z) {
                    return false;
                }
                throw zzat.zzc("unsupported bit stream revision");
            }
            this.zza = zzesVar.zzs();
            this.zzb = zzesVar.zzE();
            zzesVar.zzA();
            zzesVar.zzA();
            zzesVar.zzA();
            int iZzs = zzesVar.zzs();
            this.zzc = iZzs;
            this.zzd = iZzs + 27;
            zzesVar.zza(iZzs);
            if (zzaft.zze(zzafqVar, zzesVar.zzi(), 0, this.zzc, z)) {
                for (int i = 0; i < this.zzc; i++) {
                    int[] iArr = this.zzf;
                    int iZzs2 = zzesVar.zzs();
                    iArr[i] = iZzs2;
                    this.zze += iZzs2;
                }
                return true;
            }
        }
        return false;
    }
}
