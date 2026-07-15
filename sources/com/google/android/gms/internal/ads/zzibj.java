package com.google.android.gms.internal.ads;

import com.braze.models.r;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzibj extends AbstractMap implements Serializable {
    private static final Comparator zze = new zzibc();
    zzibi zza;
    int zzb;
    int zzc;
    final zzibi zzd;
    private final Comparator zzf;
    private final boolean zzg;
    private zzibe zzh;
    private zzibg zzi;

    public zzibj(Comparator comparator, boolean z) {
        this.zzb = 0;
        this.zzc = 0;
        this.zzf = comparator;
        this.zzg = z;
        this.zzd = new zzibi(z);
    }

    private final void zzf(zzibi zzibiVar, zzibi zzibiVar2) {
        zzibi zzibiVar3 = zzibiVar.zza;
        zzibiVar.zza = null;
        if (zzibiVar2 != null) {
            zzibiVar2.zza = zzibiVar3;
        }
        if (zzibiVar3 == null) {
            this.zza = zzibiVar2;
        } else if (zzibiVar3.zzb == zzibiVar) {
            zzibiVar3.zzb = zzibiVar2;
        } else {
            zzibiVar3.zzc = zzibiVar2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0080 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzg(com.google.android.gms.internal.ads.zzibi r9, boolean r10) {
        /*
            r8 = this;
        L0:
            if (r9 == 0) goto L84
            com.google.android.gms.internal.ads.zzibi r0 = r9.zzb
            com.google.android.gms.internal.ads.zzibi r1 = r9.zzc
            r2 = 0
            if (r0 == 0) goto Lc
            int r3 = r0.zzi
            goto Ld
        Lc:
            r3 = r2
        Ld:
            if (r1 == 0) goto L12
            int r4 = r1.zzi
            goto L13
        L12:
            r4 = r2
        L13:
            int r5 = r3 - r4
            r6 = -2
            r7 = 1
            if (r5 != r6) goto L42
            com.google.android.gms.internal.ads.zzibi r0 = r1.zzb
            com.google.android.gms.internal.ads.zzibi r3 = r1.zzc
            if (r3 == 0) goto L22
            int r3 = r3.zzi
            goto L23
        L22:
            r3 = r2
        L23:
            if (r0 == 0) goto L28
            int r0 = r0.zzi
            goto L29
        L28:
            r0 = r2
        L29:
            int r0 = r0 - r3
            r3 = -1
            if (r0 == r3) goto L3a
            if (r0 != 0) goto L32
            if (r10 != 0) goto L33
            goto L3b
        L32:
            r7 = r10
        L33:
            r8.zzi(r1)
            r8.zzh(r9)
            goto L3f
        L3a:
            r2 = r10
        L3b:
            r8.zzh(r9)
            r7 = r2
        L3f:
            if (r7 != 0) goto L84
            goto L80
        L42:
            r1 = 2
            if (r5 != r1) goto L6d
            com.google.android.gms.internal.ads.zzibi r1 = r0.zzb
            com.google.android.gms.internal.ads.zzibi r3 = r0.zzc
            if (r3 == 0) goto L4e
            int r3 = r3.zzi
            goto L4f
        L4e:
            r3 = r2
        L4f:
            if (r1 == 0) goto L54
            int r1 = r1.zzi
            goto L55
        L54:
            r1 = r2
        L55:
            int r1 = r1 - r3
            if (r1 == r7) goto L65
            if (r1 != 0) goto L5d
            if (r10 != 0) goto L5e
            goto L66
        L5d:
            r7 = r10
        L5e:
            r8.zzh(r0)
            r8.zzi(r9)
            goto L6a
        L65:
            r2 = r10
        L66:
            r8.zzi(r9)
            r7 = r2
        L6a:
            if (r7 == 0) goto L80
            goto L84
        L6d:
            if (r5 != 0) goto L76
            int r3 = r3 + 1
            r9.zzi = r3
            if (r10 == 0) goto L80
            goto L84
        L76:
            int r0 = java.lang.Math.max(r3, r4)
            int r0 = r0 + r7
            r9.zzi = r0
            if (r10 != 0) goto L80
            goto L84
        L80:
            com.google.android.gms.internal.ads.zzibi r9 = r9.zza
            goto L0
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzibj.zzg(com.google.android.gms.internal.ads.zzibi, boolean):void");
    }

    private final void zzh(zzibi zzibiVar) {
        zzibi zzibiVar2 = zzibiVar.zzb;
        zzibi zzibiVar3 = zzibiVar.zzc;
        zzibi zzibiVar4 = zzibiVar3.zzb;
        zzibi zzibiVar5 = zzibiVar3.zzc;
        zzibiVar.zzc = zzibiVar4;
        if (zzibiVar4 != null) {
            zzibiVar4.zza = zzibiVar;
        }
        zzf(zzibiVar, zzibiVar3);
        zzibiVar3.zzb = zzibiVar;
        zzibiVar.zza = zzibiVar3;
        int iMax = Math.max(zzibiVar2 != null ? zzibiVar2.zzi : 0, zzibiVar4 != null ? zzibiVar4.zzi : 0) + 1;
        zzibiVar.zzi = iMax;
        zzibiVar3.zzi = Math.max(iMax, zzibiVar5 != null ? zzibiVar5.zzi : 0) + 1;
    }

    private final void zzi(zzibi zzibiVar) {
        zzibi zzibiVar2 = zzibiVar.zzb;
        zzibi zzibiVar3 = zzibiVar.zzc;
        zzibi zzibiVar4 = zzibiVar2.zzb;
        zzibi zzibiVar5 = zzibiVar2.zzc;
        zzibiVar.zzb = zzibiVar5;
        if (zzibiVar5 != null) {
            zzibiVar5.zza = zzibiVar;
        }
        zzf(zzibiVar, zzibiVar2);
        zzibiVar2.zzc = zzibiVar;
        zzibiVar.zza = zzibiVar2;
        int iMax = Math.max(zzibiVar3 != null ? zzibiVar3.zzi : 0, zzibiVar5 != null ? zzibiVar5.zzi : 0) + 1;
        zzibiVar.zzi = iMax;
        zzibiVar2.zzi = Math.max(iMax, zzibiVar4 != null ? zzibiVar4.zzi : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.zza = null;
        this.zzb = 0;
        this.zzc++;
        zzibi zzibiVar = this.zzd;
        zzibiVar.zze = zzibiVar;
        zzibiVar.zzd = zzibiVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return zzb(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        zzibe zzibeVar = this.zzh;
        if (zzibeVar != null) {
            return zzibeVar;
        }
        zzibe zzibeVar2 = new zzibe(this);
        this.zzh = zzibeVar2;
        return zzibeVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        zzibi zzibiVarZzb = zzb(obj);
        if (zzibiVarZzb != null) {
            return zzibiVarZzb.zzh;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        zzibg zzibgVar = this.zzi;
        if (zzibgVar != null) {
            return zzibgVar;
        }
        zzibg zzibgVar2 = new zzibg(this);
        this.zzi = zzibgVar2;
        return zzibgVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            r.c("key == null");
            return null;
        }
        if (obj2 == null && !this.zzg) {
            r.c("value == null");
            return null;
        }
        zzibi zzibiVarZza = zza(obj, true);
        Object obj3 = zzibiVarZza.zzh;
        zzibiVarZza.zzh = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        zzibi zzibiVarZze = zze(obj);
        if (zzibiVarZze != null) {
            return zzibiVarZze.zzh;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.zzb;
    }

    public final zzibi zza(Object obj, boolean z) {
        int iCompareTo;
        zzibi zzibiVar;
        Comparator comparator = this.zzf;
        zzibi zzibiVar2 = this.zza;
        if (zzibiVar2 != null) {
            Comparable comparable = comparator == zze ? (Comparable) obj : null;
            while (true) {
                Object obj2 = zzibiVar2.zzf;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return zzibiVar2;
                }
                zzibi zzibiVar3 = iCompareTo < 0 ? zzibiVar2.zzb : zzibiVar2.zzc;
                if (zzibiVar3 == null) {
                    break;
                }
                zzibiVar2 = zzibiVar3;
            }
        } else {
            iCompareTo = 0;
        }
        int i = iCompareTo;
        if (!z) {
            return null;
        }
        zzibi zzibiVar4 = this.zzd;
        if (zzibiVar2 != null) {
            zzibi zzibiVar5 = zzibiVar2;
            zzibiVar = new zzibi(this.zzg, zzibiVar5, obj, zzibiVar4, zzibiVar4.zze);
            if (i < 0) {
                zzibiVar5.zzb = zzibiVar;
            } else {
                zzibiVar5.zzc = zzibiVar;
            }
            zzg(zzibiVar5, true);
        } else {
            if (comparator == zze && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            zzibiVar = new zzibi(this.zzg, null, obj, zzibiVar4, zzibiVar4.zze);
            this.zza = zzibiVar;
        }
        this.zzb++;
        this.zzc++;
        return zzibiVar;
    }

    public final zzibi zzb(Object obj) {
        if (obj != null) {
            try {
                return zza(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public final zzibi zzc(Map.Entry entry) {
        zzibi zzibiVarZzb = zzb(entry.getKey());
        if (zzibiVarZzb == null || !Objects.equals(zzibiVarZzb.zzh, entry.getValue())) {
            return null;
        }
        return zzibiVarZzb;
    }

    public final void zzd(zzibi zzibiVar, boolean z) {
        zzibi zzibiVar2;
        zzibi zzibiVar3;
        int i;
        if (z) {
            zzibi zzibiVar4 = zzibiVar.zze;
            zzibiVar4.zzd = zzibiVar.zzd;
            zzibiVar.zzd.zze = zzibiVar4;
        }
        zzibi zzibiVar5 = zzibiVar.zzb;
        zzibi zzibiVar6 = zzibiVar.zzc;
        zzibi zzibiVar7 = zzibiVar.zza;
        int i2 = 0;
        if (zzibiVar5 == null || zzibiVar6 == null) {
            if (zzibiVar5 != null) {
                zzf(zzibiVar, zzibiVar5);
                zzibiVar.zzb = null;
            } else if (zzibiVar6 != null) {
                zzf(zzibiVar, zzibiVar6);
                zzibiVar.zzc = null;
            } else {
                zzf(zzibiVar, null);
            }
            zzg(zzibiVar7, false);
            this.zzb--;
            this.zzc++;
            return;
        }
        if (zzibiVar5.zzi > zzibiVar6.zzi) {
            do {
                zzibiVar3 = zzibiVar5;
                zzibiVar5 = zzibiVar5.zzc;
            } while (zzibiVar5 != null);
        } else {
            do {
                zzibiVar2 = zzibiVar6;
                zzibiVar6 = zzibiVar6.zzb;
            } while (zzibiVar6 != null);
            zzibiVar3 = zzibiVar2;
        }
        zzd(zzibiVar3, false);
        zzibi zzibiVar8 = zzibiVar.zzb;
        if (zzibiVar8 != null) {
            i = zzibiVar8.zzi;
            zzibiVar3.zzb = zzibiVar8;
            zzibiVar8.zza = zzibiVar3;
            zzibiVar.zzb = null;
        } else {
            i = 0;
        }
        zzibi zzibiVar9 = zzibiVar.zzc;
        if (zzibiVar9 != null) {
            i2 = zzibiVar9.zzi;
            zzibiVar3.zzc = zzibiVar9;
            zzibiVar9.zza = zzibiVar3;
            zzibiVar.zzc = null;
        }
        zzibiVar3.zzi = Math.max(i, i2) + 1;
        zzf(zzibiVar, zzibiVar3);
    }

    public final zzibi zze(Object obj) {
        zzibi zzibiVarZzb = zzb(obj);
        if (zzibiVarZzb != null) {
            zzd(zzibiVarZzb, true);
        }
        return zzibiVarZzb;
    }

    public zzibj() {
        this(zze, true);
    }

    public zzibj(boolean z) {
        this(zze, false);
    }
}
