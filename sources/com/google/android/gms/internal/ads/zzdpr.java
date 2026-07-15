package com.google.android.gms.internal.ads;

import androidx.collection.a1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdpr {
    public static final zzdpr zza = new zzdpr(new zzdpq());
    private final zzbmq zzb;
    private final zzbmn zzc;
    private final zzbnd zzd;
    private final zzbna zze;
    private final zzbry zzf;
    private final a1 zzg;
    private final a1 zzh;

    private zzdpr(zzdpq zzdpqVar) {
        this.zzb = zzdpqVar.zza;
        this.zzc = zzdpqVar.zzb;
        this.zzd = zzdpqVar.zzc;
        this.zzg = new a1(zzdpqVar.zzf);
        this.zzh = new a1(zzdpqVar.zzg);
        this.zze = zzdpqVar.zzd;
        this.zzf = zzdpqVar.zze;
    }

    public final zzbmq zza() {
        return this.zzb;
    }

    public final zzbmn zzb() {
        return this.zzc;
    }

    public final zzbnd zzc() {
        return this.zzd;
    }

    public final zzbna zzd() {
        return this.zze;
    }

    public final zzbry zze() {
        return this.zzf;
    }

    public final zzbmw zzf(String str) {
        if (str == null) {
            return null;
        }
        return (zzbmw) this.zzg.get(str);
    }

    public final zzbmt zzg(String str) {
        return (zzbmt) this.zzh.get(str);
    }

    public final ArrayList zzh() {
        ArrayList arrayList = new ArrayList();
        if (this.zzd != null) {
            arrayList.add(Integer.toString(6));
        }
        if (this.zzb != null) {
            arrayList.add(Integer.toString(1));
        }
        if (this.zzc != null) {
            arrayList.add(Integer.toString(2));
        }
        if (!this.zzg.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (this.zzf != null) {
            arrayList.add(Integer.toString(7));
        }
        return arrayList;
    }

    public final ArrayList zzi() {
        a1 a1Var = this.zzg;
        ArrayList arrayList = new ArrayList(a1Var.c);
        for (int i = 0; i < a1Var.c; i++) {
            arrayList.add((String) a1Var.g(i));
        }
        return arrayList;
    }

    public /* synthetic */ zzdpr(zzdpq zzdpqVar, byte[] bArr) {
        this(zzdpqVar);
    }
}
