package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzadi implements zzbt {
    private final Context zza;
    private final zzbs zzb;
    private final SparseArray zzc;
    private final boolean zzd;
    private final zzaem zze;
    private final zzdo zzf;
    private final CopyOnWriteArraySet zzg;
    private final long zzh;
    private final zzadn zzi;
    private zzfg zzj = new zzfg(10);
    private zzv zzk;
    private zzdy zzl;
    private Pair zzm;
    private int zzn;
    private int zzo;
    private long zzp;
    private long zzq;
    private int zzr;

    public /* synthetic */ zzadi(zzada zzadaVar, byte[] bArr) {
        this.zza = zzadaVar.zze();
        zzbs zzbsVarZzg = zzadaVar.zzg();
        zzbsVarZzg.getClass();
        this.zzb = zzbsVarZzg;
        this.zzc = new SparseArray();
        zzgvz.zzi();
        this.zzd = zzadaVar.zzh();
        zzdo zzdoVarZzi = zzadaVar.zzi();
        this.zzf = zzdoVarZzi;
        this.zzh = -zzadaVar.zzj();
        zzadn zzadnVarZzk = zzadaVar.zzk();
        this.zzi = zzadnVarZzk;
        this.zze = new zzacn(zzadaVar.zzf(), zzadnVarZzk, zzdoVarZzi);
        new zzacz(this);
        this.zzg = new CopyOnWriteArraySet();
        this.zzk = new zzt().zzO();
        this.zzp = -9223372036854775807L;
        this.zzq = -9223372036854775807L;
        this.zzr = -1;
        this.zzo = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zzi zzC(zzi zziVar) {
        return (zziVar == null || !zziVar.zzf()) ? zzi.zza : zziVar;
    }

    public final /* synthetic */ void zzA(long j) {
        this.zzq = j;
    }

    public final void zza(int i) {
        this.zzr = 1;
    }

    public final zzaem zzb(int i) {
        SparseArray sparseArray = this.zzc;
        if (zzfk.zza(sparseArray, 0)) {
            return (zzaem) sparseArray.get(0);
        }
        zzadc zzadcVar = new zzadc(this, this.zza, 0);
        this.zzg.add(zzadcVar);
        sparseArray.put(0, zzadcVar);
        return zzadcVar;
    }

    public final void zzc(Surface surface, zzet zzetVar) {
        Pair pair = this.zzm;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((zzet) this.zzm.second).equals(zzetVar)) {
            return;
        }
        this.zzm = Pair.create(surface, zzetVar);
        zzetVar.zza();
        zzetVar.zzb();
    }

    public final void zzd() {
        zzet zzetVar = zzet.zza;
        zzetVar.zza();
        zzetVar.zzb();
        this.zzm = null;
    }

    public final void zze() {
        this.zze.zza();
    }

    public final void zzf() {
        this.zze.zzb();
    }

    public final void zzg() {
        if (this.zzo == 2) {
            return;
        }
        zzdy zzdyVar = this.zzl;
        if (zzdyVar != null) {
            zzdyVar.zzl(null);
        }
        this.zzm = null;
        this.zzo = 2;
    }

    public final /* synthetic */ void zzh() {
        this.zzn--;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067 A[Catch: zzdv -> 0x0033, TRY_LEAVE, TryCatch #1 {zzdv -> 0x0033, blocks: (B:7:0x0012, B:9:0x0017, B:11:0x001d, B:14:0x0025, B:18:0x0036, B:20:0x003c, B:23:0x0043, B:28:0x0067), top: B:40:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ boolean zzi(com.google.android.gms.internal.ads.zzv r12, int r13) throws com.google.android.gms.internal.ads.zzael {
        /*
            r11 = this;
            java.lang.String r13 = "Color transfer "
            int r0 = r11.zzo
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            com.google.android.gms.internal.ads.zzgsw.zzi(r0)
            com.google.android.gms.internal.ads.zzi r0 = r12.zzF
            com.google.android.gms.internal.ads.zzi r0 = zzC(r0)
            int r1 = r0.zzd     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            r2 = 7
            if (r1 != r2) goto L36
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            r3 = 34
            if (r1 >= r3) goto L23
            boolean r1 = com.google.android.gms.internal.ads.zzdw.zzd()     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            if (r1 != 0) goto L25
        L23:
            r1 = r2
            goto L36
        L25:
            com.google.android.gms.internal.ads.zzh r13 = r0.zzd()     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            r0 = 6
            r13.zzc(r0)     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            com.google.android.gms.internal.ads.zzi r0 = r13.zzg()     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
        L31:
            r3 = r0
            goto L6a
        L33:
            r0 = move-exception
            r11 = r0
            goto L98
        L36:
            boolean r2 = com.google.android.gms.internal.ads.zzdw.zzc(r1)     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            if (r2 != 0) goto L60
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            r3 = 29
            if (r2 >= r3) goto L43
            goto L60
        L43:
            java.lang.String r0 = "PlaybackVidGraphWrapper"
            java.lang.String r2 = com.google.android.gms.internal.ads.zzfk.zza     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            java.util.Locale r2 = java.util.Locale.US     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            r2.<init>(r13)     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            r2.append(r1)     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            java.lang.String r13 = " is not supported. Falling back to OpenGl tone mapping."
            r2.append(r13)     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            java.lang.String r13 = r2.toString()     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            com.google.android.gms.internal.ads.zzef.zzc(r0, r13)     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            com.google.android.gms.internal.ads.zzi r0 = com.google.android.gms.internal.ads.zzi.zza     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            goto L31
        L60:
            r13 = 2
            if (r1 == r13) goto L67
            r13 = 10
            if (r1 != r13) goto L31
        L67:
            com.google.android.gms.internal.ads.zzi r0 = com.google.android.gms.internal.ads.zzi.zza     // Catch: com.google.android.gms.internal.ads.zzdv -> L33
            goto L31
        L6a:
            com.google.android.gms.internal.ads.zzdo r13 = r11.zzf
            android.os.Looper r0 = android.os.Looper.myLooper()
            r0.getClass()
            r10 = 0
            com.google.android.gms.internal.ads.zzdy r13 = r13.zzd(r0, r10)
            r11.zzl = r13
            com.google.android.gms.internal.ads.zzbs r1 = r11.zzb     // Catch: com.google.android.gms.internal.ads.zzbo -> L90
            android.content.Context r2 = r11.zza     // Catch: com.google.android.gms.internal.ads.zzbo -> L90
            com.google.android.gms.internal.ads.zzl r4 = com.google.android.gms.internal.ads.zzl.zzb     // Catch: com.google.android.gms.internal.ads.zzbo -> L90
            java.util.Objects.requireNonNull(r13)     // Catch: com.google.android.gms.internal.ads.zzbo -> L90
            com.google.android.gms.internal.ads.zzadb r6 = new com.google.android.gms.internal.ads.zzadb     // Catch: com.google.android.gms.internal.ads.zzbo -> L90
            r6.<init>()     // Catch: com.google.android.gms.internal.ads.zzbo -> L90
            r7 = 0
            r9 = 0
            r5 = r11
            r1.zza(r2, r3, r4, r5, r6, r7, r9)     // Catch: com.google.android.gms.internal.ads.zzbo -> L90
            throw r10     // Catch: com.google.android.gms.internal.ads.zzbo -> L90
        L90:
            r0 = move-exception
            r11 = r0
            com.google.android.gms.internal.ads.zzael r13 = new com.google.android.gms.internal.ads.zzael
            r13.<init>(r11, r12)
            throw r13
        L98:
            com.google.android.gms.internal.ads.zzael r13 = new com.google.android.gms.internal.ads.zzael
            r13.<init>(r11, r12)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadi.zzi(com.google.android.gms.internal.ads.zzv, int):boolean");
    }

    public final /* synthetic */ boolean zzj(boolean z) {
        return this.zze.zzh(false);
    }

    public final /* synthetic */ void zzk() {
        this.zze.zzi();
    }

    public final /* synthetic */ void zzl(long j, long j2) {
        this.zze.zzv(j, j2);
    }

    public final /* synthetic */ void zzm(boolean z) {
        zzfg zzfgVar;
        if (this.zzo == 1) {
            this.zzn++;
            zzaem zzaemVar = this.zze;
            zzaemVar.zzg(z);
            while (true) {
                int iZzc = this.zzj.zzc();
                zzfgVar = this.zzj;
                if (iZzc <= 1) {
                    break;
                } else {
                    zzfgVar.zzd();
                }
            }
            if (zzfgVar.zzc() == 1) {
                zzadh zzadhVar = (zzadh) this.zzj.zzd();
                zzadhVar.getClass();
                zzaemVar.zzs(1, this.zzk, zzadhVar.zza, zzadhVar.zzb, zzgvz.zzi());
            }
            this.zzp = -9223372036854775807L;
            if (z) {
                this.zzq = -9223372036854775807L;
            }
            zzdy zzdyVar = this.zzl;
            zzdyVar.getClass();
            zzdyVar.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzadd
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzh();
                }
            });
        }
    }

    public final /* synthetic */ void zzn(boolean z) {
        this.zze.zzw(z);
    }

    public final /* synthetic */ void zzo() {
        this.zze.zzt();
    }

    public final /* synthetic */ void zzp(zzadj zzadjVar) {
        this.zze.zzl(zzadjVar);
    }

    public final /* synthetic */ void zzq(float f) {
        this.zzi.zzc(f);
        this.zze.zzm(f);
    }

    public final /* synthetic */ void zzr(int i) {
        this.zze.zzr(i);
    }

    public final /* synthetic */ boolean zzs() {
        int i = this.zzr;
        return i != -1 && i == 0;
    }

    public final /* synthetic */ boolean zzt() {
        return this.zzd;
    }

    public final /* synthetic */ long zzu() {
        return this.zzh;
    }

    public final /* synthetic */ zzadn zzv() {
        return this.zzi;
    }

    public final /* synthetic */ zzfg zzw() {
        return this.zzj;
    }

    public final /* synthetic */ void zzx(zzfg zzfgVar) {
        this.zzj = zzfgVar;
    }

    public final /* synthetic */ long zzy() {
        return this.zzp;
    }

    public final /* synthetic */ long zzz() {
        return this.zzq;
    }
}
