package com.google.android.gms.internal.ads;

import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzpo implements zzpx {
    public static final zzgto zza = zzpm.zza;
    private static final Random zzb = new Random();
    private final zzbe zzc;
    private final zzbd zzd;
    private final HashMap zze;
    private zzpw zzf;
    private zzbf zzg;
    private String zzh;
    private long zzi;

    public zzpo(zzgto zzgtoVar) {
        this.zzc = new zzbe();
        this.zzd = new zzbd();
        this.zze = new HashMap();
        this.zzg = zzbf.zza;
        this.zzi = -1L;
    }

    private final void zzl(zznh zznhVar) {
        if (zznhVar.zzb.zzg()) {
            String str = this.zzh;
            if (str != null) {
                zzpn zzpnVar = (zzpn) this.zze.get(str);
                zzpnVar.getClass();
                zzm(zzpnVar);
                return;
            }
            return;
        }
        zzpn zzpnVar2 = (zzpn) this.zze.get(this.zzh);
        int i = zznhVar.zzc;
        zzxc zzxcVar = zznhVar.zzd;
        this.zzh = zzo(i, zzxcVar).zze();
        zzc(zznhVar);
        if (zzxcVar == null || !zzxcVar.zzb()) {
            return;
        }
        if (zzpnVar2 != null) {
            if (zzpnVar2.zzg() == zzxcVar.zzd && zzpnVar2.zzh() != null) {
                zzxc zzxcVarZzh = zzpnVar2.zzh();
                if (zzxcVarZzh.zzb == zzxcVar.zzb) {
                    zzxc zzxcVarZzh2 = zzpnVar2.zzh();
                    if (zzxcVarZzh2.zzc == zzxcVar.zzc) {
                        return;
                    }
                }
            }
        }
        zzo(i, new zzxc(zzxcVar.zza, zzxcVar.zzd));
    }

    private final void zzm(zzpn zzpnVar) {
        if (zzpnVar.zzg() != -1 && zzpnVar.zzi()) {
            this.zzi = zzpnVar.zzg();
        }
        this.zzh = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzn, reason: merged with bridge method [inline-methods] */
    public final long zzi() {
        zzpn zzpnVar = (zzpn) this.zze.get(this.zzh);
        return (zzpnVar == null || zzpnVar.zzg() == -1) ? this.zzi + 1 : zzpnVar.zzg();
    }

    private final zzpn zzo(int i, zzxc zzxcVar) {
        HashMap map = this.zze;
        long j = Long.MAX_VALUE;
        zzpn zzpnVar = null;
        for (zzpn zzpnVar2 : map.values()) {
            zzpnVar2.zzc(i, zzxcVar);
            if (zzpnVar2.zzb(i, zzxcVar)) {
                long jZzg = zzpnVar2.zzg();
                if (jZzg == -1 || jZzg < j) {
                    zzpnVar = zzpnVar2;
                    j = jZzg;
                } else if (jZzg == j) {
                    String str = zzfk.zza;
                    if (zzpnVar.zzh() != null && zzpnVar2.zzh() != null) {
                        zzpnVar = zzpnVar2;
                    }
                }
            }
        }
        if (zzpnVar != null) {
            return zzpnVar;
        }
        String strZzp = zzp();
        zzpn zzpnVar3 = new zzpn(this, strZzp, i, zzxcVar);
        map.put(strZzp, zzpnVar3);
        return zzpnVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzp() {
        byte[] bArr = new byte[12];
        zzb.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final void zza(zzpw zzpwVar) {
        this.zzf = zzpwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final synchronized String zzb(zzbf zzbfVar, zzxc zzxcVar) {
        return zzo(zzbfVar.zzo(zzxcVar.zza, this.zzd).zzc, zzxcVar).zze();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:10:0x0013, B:12:0x001b, B:17:0x0027, B:19:0x0033, B:21:0x003b, B:23:0x0043, B:25:0x004d, B:28:0x0056, B:30:0x005c, B:32:0x0071, B:33:0x008a, B:35:0x0090, B:36:0x0093, B:38:0x009f, B:40:0x00a5, B:46:0x00b6), top: B:49:0x0001 }] */
    @Override // com.google.android.gms.internal.ads.zzpx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void zzc(com.google.android.gms.internal.ads.zznh r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            com.google.android.gms.internal.ads.zzpw r0 = r9.zzf     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto Lb5
            com.google.android.gms.internal.ads.zzbf r0 = r10.zzb     // Catch: java.lang.Throwable -> L24
            boolean r1 = r0.zzg()     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto Lf
            goto Lb3
        Lf:
            com.google.android.gms.internal.ads.zzxc r1 = r10.zzd     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L43
            long r2 = r1.zzd     // Catch: java.lang.Throwable -> L24
            r4 = -1
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L27
            long r6 = r9.zzi()     // Catch: java.lang.Throwable -> L24
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 < 0) goto Lb3
            goto L27
        L24:
            r10 = move-exception
            goto Lb7
        L27:
            java.util.HashMap r2 = r9.zze     // Catch: java.lang.Throwable -> L24
            java.lang.String r3 = r9.zzh     // Catch: java.lang.Throwable -> L24
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.ads.zzpn r2 = (com.google.android.gms.internal.ads.zzpn) r2     // Catch: java.lang.Throwable -> L24
            if (r2 == 0) goto L43
            long r6 = r2.zzg()     // Catch: java.lang.Throwable -> L24
            int r3 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r3 != 0) goto L43
            int r2 = r2.zzf()     // Catch: java.lang.Throwable -> L24
            int r3 = r10.zzc     // Catch: java.lang.Throwable -> L24
            if (r2 != r3) goto Lb3
        L43:
            int r2 = r10.zzc     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.ads.zzpn r3 = r9.zzo(r2, r1)     // Catch: java.lang.Throwable -> L24
            java.lang.String r4 = r9.zzh     // Catch: java.lang.Throwable -> L24
            if (r4 != 0) goto L53
            java.lang.String r4 = r3.zze()     // Catch: java.lang.Throwable -> L24
            r9.zzh = r4     // Catch: java.lang.Throwable -> L24
        L53:
            r4 = 1
            if (r1 == 0) goto L8a
            boolean r5 = r1.zzb()     // Catch: java.lang.Throwable -> L24
            if (r5 == 0) goto L8a
            java.lang.Object r5 = r1.zza     // Catch: java.lang.Throwable -> L24
            long r6 = r1.zzd     // Catch: java.lang.Throwable -> L24
            int r1 = r1.zzb     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.ads.zzxc r8 = new com.google.android.gms.internal.ads.zzxc     // Catch: java.lang.Throwable -> L24
            r8.<init>(r5, r6, r1)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.ads.zzpn r2 = r9.zzo(r2, r8)     // Catch: java.lang.Throwable -> L24
            boolean r6 = r2.zzi()     // Catch: java.lang.Throwable -> L24
            if (r6 != 0) goto L8a
            r2.zzj(r4)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.ads.zzbd r2 = r9.zzd     // Catch: java.lang.Throwable -> L24
            r0.zzo(r5, r2)     // Catch: java.lang.Throwable -> L24
            r2.zzc(r1)     // Catch: java.lang.Throwable -> L24
            r0 = 0
            long r5 = com.google.android.gms.internal.ads.zzfk.zzr(r0)     // Catch: java.lang.Throwable -> L24
            long r7 = com.google.android.gms.internal.ads.zzfk.zzr(r0)     // Catch: java.lang.Throwable -> L24
            long r5 = r5 + r7
            java.lang.Math.max(r0, r5)     // Catch: java.lang.Throwable -> L24
        L8a:
            boolean r0 = r3.zzi()     // Catch: java.lang.Throwable -> L24
            if (r0 != 0) goto L93
            r3.zzj(r4)     // Catch: java.lang.Throwable -> L24
        L93:
            java.lang.String r0 = r3.zze()     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = r9.zzh     // Catch: java.lang.Throwable -> L24
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto Lb3
            boolean r0 = r3.zzk()     // Catch: java.lang.Throwable -> L24
            if (r0 != 0) goto Lb3
            r3.zzl(r4)     // Catch: java.lang.Throwable -> L24
            com.google.android.gms.internal.ads.zzpw r0 = r9.zzf     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = r3.zze()     // Catch: java.lang.Throwable -> L24
            r0.zzc(r10, r1)     // Catch: java.lang.Throwable -> L24
            monitor-exit(r9)
            return
        Lb3:
            monitor-exit(r9)
            return
        Lb5:
            r10 = 0
            throw r10     // Catch: java.lang.Throwable -> L24
        Lb7:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L24
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzpo.zzc(com.google.android.gms.internal.ads.zznh):void");
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final synchronized void zzd(zznh zznhVar) {
        try {
            if (this.zzf == null) {
                throw null;
            }
            zzbf zzbfVar = this.zzg;
            this.zzg = zznhVar.zzb;
            Iterator it = this.zze.values().iterator();
            while (it.hasNext()) {
                zzpn zzpnVar = (zzpn) it.next();
                if (!zzpnVar.zza(zzbfVar, this.zzg) || zzpnVar.zzd(zznhVar)) {
                    it.remove();
                    if (zzpnVar.zze().equals(this.zzh)) {
                        zzm(zzpnVar);
                    }
                    if (zzpnVar.zzi()) {
                        this.zzf.zzd(zznhVar, zzpnVar.zze(), false);
                    }
                }
            }
            zzl(zznhVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final synchronized void zze(zznh zznhVar, int i) {
        try {
            if (this.zzf == null) {
                throw null;
            }
            Iterator it = this.zze.values().iterator();
            while (it.hasNext()) {
                zzpn zzpnVar = (zzpn) it.next();
                if (zzpnVar.zzd(zznhVar)) {
                    it.remove();
                    boolean zEquals = zzpnVar.zze().equals(this.zzh);
                    if (zEquals) {
                        zzm(zzpnVar);
                    }
                    if (zzpnVar.zzi()) {
                        boolean z = false;
                        if (i == 0 && zEquals && zzpnVar.zzk()) {
                            z = true;
                        }
                        this.zzf.zzd(zznhVar, zzpnVar.zze(), z);
                    }
                }
            }
            zzl(zznhVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final synchronized String zzf() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzpx
    public final synchronized void zzg(zznh zznhVar) {
        zzpw zzpwVar;
        try {
            String str = this.zzh;
            if (str != null) {
                zzpn zzpnVar = (zzpn) this.zze.get(str);
                if (zzpnVar == null) {
                    throw null;
                }
                zzm(zzpnVar);
            }
            Iterator it = this.zze.values().iterator();
            while (it.hasNext()) {
                zzpn zzpnVar2 = (zzpn) it.next();
                it.remove();
                if (zzpnVar2.zzi() && (zzpwVar = this.zzf) != null) {
                    zzpwVar.zzd(zznhVar, zzpnVar2.zze(), false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final /* synthetic */ zzbe zzj() {
        return this.zzc;
    }

    public final /* synthetic */ zzbd zzk() {
        return this.zzd;
    }

    public zzpo() {
        throw null;
    }
}
