package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzwx extends zzzh {
    private final boolean zzb;
    private final zzbe zzc;
    private final zzbd zzd;
    private zzwv zze;
    private zzwu zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    public zzwx(zzxe zzxeVar, boolean z) {
        boolean z2;
        super(zzxeVar);
        if (z) {
            zzxeVar.zzI();
            z2 = true;
        } else {
            z2 = false;
        }
        this.zzb = z2;
        this.zzc = new zzbe();
        this.zzd = new zzbd();
        zzxeVar.zzH();
        this.zze = zzwv.zzp(zzxeVar.zzJ());
    }

    private final Object zzK(Object obj) {
        return (this.zze.zzs() == null || !obj.equals(zzwv.zzc)) ? obj : this.zze.zzs();
    }

    private final boolean zzL(long j) {
        zzwu zzwuVar = this.zzf;
        int iZze = this.zze.zze(zzwuVar.zza.zza);
        if (iZze == -1) {
            return false;
        }
        zzwv zzwvVar = this.zze;
        zzbd zzbdVar = this.zzd;
        zzwvVar.zzd(iZze, zzbdVar, false);
        long j2 = zzbdVar.zzd;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        zzwuVar.zzo(j);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzxe
    public final void zzA(zzak zzakVar) {
        if (this.zzi) {
            zzwv zzwvVar = this.zze;
            this.zze = zzwvVar.zzr(zzzd.zzp(zzwvVar.zzb, zzakVar));
        } else {
            this.zze = zzwv.zzp(zzakVar);
        }
        ((zzzh) this).zza.zzA(zzakVar);
    }

    @Override // com.google.android.gms.internal.ads.zzzh
    public final void zzB() {
        if (this.zzb) {
            return;
        }
        this.zzg = true;
        zzv(null, ((zzzh) this).zza);
    }

    @Override // com.google.android.gms.internal.ads.zzzh, com.google.android.gms.internal.ads.zzxe
    /* JADX INFO: renamed from: zzC, reason: merged with bridge method [inline-methods] */
    public final zzwu zzG(zzxc zzxcVar, zzabd zzabdVar, long j) {
        zzwu zzwuVar = new zzwu(zzxcVar, zzabdVar, j);
        zzwuVar.zzr(((zzzh) this).zza);
        if (this.zzh) {
            zzwuVar.zzt(zzxcVar.zza(zzK(zzxcVar.zza)));
            return zzwuVar;
        }
        this.zzf = zzwuVar;
        if (!this.zzg) {
            this.zzg = true;
            zzv(null, ((zzzh) this).zza);
        }
        return zzwuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzh, com.google.android.gms.internal.ads.zzxe
    public final void zzD(zzxa zzxaVar) {
        ((zzwu) zzxaVar).zzu();
        if (zzxaVar == this.zzf) {
            this.zzf = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    @Override // com.google.android.gms.internal.ads.zzzh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzE(com.google.android.gms.internal.ads.zzbf r12) {
        /*
            r11 = this;
            boolean r0 = r11.zzh
            r1 = 0
            if (r0 == 0) goto L1a
            com.google.android.gms.internal.ads.zzwv r0 = r11.zze
            com.google.android.gms.internal.ads.zzwv r12 = r0.zzr(r12)
            r11.zze = r12
            com.google.android.gms.internal.ads.zzwu r12 = r11.zzf
            if (r12 == 0) goto L97
            long r2 = r12.zzq()
            r11.zzL(r2)
            goto L97
        L1a:
            boolean r0 = r12.zzg()
            if (r0 == 0) goto L36
            boolean r0 = r11.zzi
            if (r0 == 0) goto L2b
            com.google.android.gms.internal.ads.zzwv r0 = r11.zze
            com.google.android.gms.internal.ads.zzwv r12 = r0.zzr(r12)
            goto L33
        L2b:
            java.lang.Object r0 = com.google.android.gms.internal.ads.zzbe.zza
            java.lang.Object r2 = com.google.android.gms.internal.ads.zzwv.zzc
            com.google.android.gms.internal.ads.zzwv r12 = com.google.android.gms.internal.ads.zzwv.zzq(r12, r0, r2)
        L33:
            r11.zze = r12
            goto L97
        L36:
            com.google.android.gms.internal.ads.zzbe r3 = r11.zzc
            r0 = 0
            r4 = 0
            r12.zzb(r0, r3, r4)
            java.lang.Object r8 = r3.zzb
            com.google.android.gms.internal.ads.zzwu r2 = r11.zzf
            if (r2 == 0) goto L5d
            long r6 = r2.zza()
            com.google.android.gms.internal.ads.zzwv r9 = r11.zze
            com.google.android.gms.internal.ads.zzbd r10 = r11.zzd
            com.google.android.gms.internal.ads.zzxc r2 = r2.zza
            java.lang.Object r2 = r2.zza
            r9.zzo(r2, r10)
            com.google.android.gms.internal.ads.zzwv r2 = r11.zze
            r2.zzb(r0, r3, r4)
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto L5d
            goto L5e
        L5d:
            r6 = r4
        L5e:
            com.google.android.gms.internal.ads.zzbd r4 = r11.zzd
            r5 = 0
            r2 = r12
            android.util.Pair r12 = r2.zzm(r3, r4, r5, r6)
            java.lang.Object r0 = r12.first
            java.lang.Object r12 = r12.second
            java.lang.Long r12 = (java.lang.Long) r12
            long r3 = r12.longValue()
            boolean r12 = r11.zzi
            if (r12 == 0) goto L7b
            com.google.android.gms.internal.ads.zzwv r12 = r11.zze
            com.google.android.gms.internal.ads.zzwv r12 = r12.zzr(r2)
            goto L7f
        L7b:
            com.google.android.gms.internal.ads.zzwv r12 = com.google.android.gms.internal.ads.zzwv.zzq(r2, r8, r0)
        L7f:
            r11.zze = r12
            com.google.android.gms.internal.ads.zzwu r12 = r11.zzf
            if (r12 == 0) goto L97
            boolean r0 = r11.zzL(r3)
            if (r0 == 0) goto L97
            com.google.android.gms.internal.ads.zzxc r12 = r12.zza
            java.lang.Object r0 = r12.zza
            java.lang.Object r0 = r11.zzK(r0)
            com.google.android.gms.internal.ads.zzxc r1 = r12.zza(r0)
        L97:
            r12 = 1
            r11.zzi = r12
            r11.zzh = r12
            com.google.android.gms.internal.ads.zzwv r12 = r11.zze
            r11.zze(r12)
            if (r1 == 0) goto Lab
            com.google.android.gms.internal.ads.zzwu r11 = r11.zzf
            r11.getClass()
            r11.zzt(r1)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwx.zzE(com.google.android.gms.internal.ads.zzbf):void");
    }

    @Override // com.google.android.gms.internal.ads.zzzh
    public final zzxc zzF(zzxc zzxcVar) {
        Object objZzs = this.zze.zzs();
        Object obj = zzxcVar.zza;
        if (objZzs != null && this.zze.zzs().equals(obj)) {
            obj = zzwv.zzc;
        }
        return zzxcVar.zza(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzwk, com.google.android.gms.internal.ads.zzwb
    public final void zzd() {
        this.zzh = false;
        this.zzg = false;
        super.zzd();
    }

    public final zzbf zzz() {
        return this.zze;
    }
}
