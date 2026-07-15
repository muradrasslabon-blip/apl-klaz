package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.SparseArray;
import androidx.camera.camera2.adapter.b0;
import androidx.compose.material.c;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzqb {
    public static final zzqb zza;
    static final zzgwc zzb;
    private static final zzgvz zzc;
    private static final zzgvz zzd;
    private static final zzgvz zze;
    private final SparseArray zzf = new SparseArray();
    private final int zzg;
    private final zzgvz zzh;
    private final zzgvz zzi;

    static {
        zzgvz zzgvzVarZzj = zzgvz.zzj(12);
        zzc = zzgvzVarZzj;
        zzgvz zzgvzVarZzi = zzgvz.zzi();
        zzd = zzgvzVarZzi;
        zza = new zzqb(zzgvz.zzj(zzqa.zza), zzgvzVarZzj, zzgvzVarZzi);
        zze = zzgvz.zzl(2, 5, 6);
        zzgwb zzgwbVar = new zzgwb();
        zzgwbVar.zza(5, 6);
        zzgwbVar.zza(17, 6);
        zzgwbVar.zza(7, 6);
        zzgwbVar.zza(30, 10);
        zzgwbVar.zza(18, 6);
        zzgwbVar.zza(6, 8);
        zzgwbVar.zza(8, 8);
        zzgwbVar.zza(14, 8);
        zzb = zzgwbVar.zzc();
    }

    private zzqb(List list, List list2, List list3) {
        for (int i = 0; i < list.size(); i++) {
            zzqa zzqaVar = (zzqa) list.get(i);
            this.zzf.put(zzqaVar.zzb, zzqaVar);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.zzf.size(); i2++) {
            iMax = Math.max(iMax, ((zzqa) this.zzf.valueAt(i2)).zzc);
        }
        this.zzg = iMax;
        this.zzh = zzgvz.zzq(list2);
        this.zzi = zzgvz.zzq(list3);
    }

    public static zzqb zza(Context context, zzd zzdVar, AudioDeviceInfo audioDeviceInfo, List list) {
        return zzb(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), zzdVar, audioDeviceInfo, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzqb zzb(android.content.Context r9, android.content.Intent r10, com.google.android.gms.internal.ads.zzd r11, android.media.AudioDeviceInfo r12, java.util.List r13) {
        /*
            Method dump skipped, instruction units count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzqb.zzb(android.content.Context, android.content.Intent, com.google.android.gms.internal.ads.zzd, android.media.AudioDeviceInfo, java.util.List):com.google.android.gms.internal.ads.zzqb");
    }

    public static Uri zzc() {
        if (zzg()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    private static boolean zzg() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    private static zzgvz zzh(int[] iArr, int i) {
        int i2 = zzgvz.zzd;
        zzgvw zzgvwVar = new zzgvw();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i3 : iArr) {
            zzgvwVar.zzf(new zzqa(i3, i));
        }
        return zzgvwVar.zzi();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzqb)) {
            return false;
        }
        zzqb zzqbVar = (zzqb) obj;
        SparseArray sparseArray = this.zzf;
        SparseArray<?> sparseArray2 = zzqbVar.zzf;
        String str = zzfk.zza;
        if (Build.VERSION.SDK_INT < 31) {
            int size = sparseArray.size();
            if (size == sparseArray2.size()) {
                for (int i = 0; i < size; i++) {
                    if (!Objects.equals(sparseArray.valueAt(i), sparseArray2.get(sparseArray.keyAt(i)))) {
                        break;
                    }
                }
                if (this.zzg != zzqbVar.zzg) {
                }
            }
        } else if (sparseArray.contentEquals(sparseArray2)) {
            if (this.zzg != zzqbVar.zzg && Objects.equals(this.zzh, zzqbVar.zzh) && Objects.equals(this.zzi, zzqbVar.zzi)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iContentHashCode;
        String str = zzfk.zza;
        int i = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.zzf;
        if (i >= 31) {
            iContentHashCode = sparseArray.contentHashCode();
        } else {
            int iHashCode = 17;
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i2)) + ((sparseArray.keyAt(i2) + (iHashCode * 31)) * 31);
            }
            iContentHashCode = iHashCode;
        }
        return Objects.hashCode(this.zzi) + ((Objects.hashCode(this.zzh) + b0.q(this.zzg, 31, iContentHashCode, 31)) * 31);
    }

    public final String toString() {
        zzgvz zzgvzVar = this.zzi;
        zzgvz zzgvzVar2 = this.zzh;
        String string = this.zzf.toString();
        String strValueOf = String.valueOf(zzgvzVar2);
        String strValueOf2 = String.valueOf(zzgvzVar);
        int i = this.zzg;
        int length = String.valueOf(i).length();
        int length2 = string.length();
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 28 + strValueOf.length() + 26 + strValueOf2.length() + 1);
        sb.append("AudioCapabilities[maxChannelCount=");
        sb.append(i);
        sb.append(", audioProfiles=");
        sb.append(string);
        c.A(sb, ", speakerLayoutChannelMasks=", strValueOf, ", spatializerChannelMasks=", strValueOf2);
        sb.append("]");
        return sb.toString();
    }

    public final zzgvz zzd() {
        return this.zzh;
    }

    public final zzgvz zze() {
        return this.zzi;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a A[PHI: r1
      0x003a: PHI (r1v3 int) = (r1v2 int), (r1v7 int) binds: [B:11:0x002c, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair zzf(com.google.android.gms.internal.ads.zzv r9, com.google.android.gms.internal.ads.zzd r10) {
        /*
            r8 = this;
            java.lang.String r0 = r9.zzp
            r0.getClass()
            java.lang.String r1 = r9.zzk
            int r1 = com.google.android.gms.internal.ads.zzas.zzg(r0, r1)
            com.google.android.gms.internal.ads.zzgwc r2 = com.google.android.gms.internal.ads.zzqb.zzb
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r2 = r2.containsKey(r3)
            if (r2 != 0) goto L19
            goto Lbf
        L19:
            r2 = 7
            r3 = 8
            r4 = 6
            r5 = 18
            if (r1 != r5) goto L2c
            android.util.SparseArray r1 = r8.zzf
            boolean r1 = com.google.android.gms.internal.ads.zzfk.zza(r1, r5)
            if (r1 != 0) goto L2b
            r1 = r4
            goto L47
        L2b:
            r1 = r5
        L2c:
            if (r1 != r3) goto L3a
            android.util.SparseArray r1 = r8.zzf
            boolean r1 = com.google.android.gms.internal.ads.zzfk.zza(r1, r3)
            if (r1 == 0) goto L38
            r1 = r3
            goto L3a
        L38:
            r1 = r2
            goto L47
        L3a:
            r6 = 30
            if (r1 != r6) goto L47
            android.util.SparseArray r7 = r8.zzf
            boolean r6 = com.google.android.gms.internal.ads.zzfk.zza(r7, r6)
            if (r6 != 0) goto L47
            goto L38
        L47:
            android.util.SparseArray r8 = r8.zzf
            boolean r6 = com.google.android.gms.internal.ads.zzfk.zza(r8, r1)
            if (r6 == 0) goto Lbf
            java.lang.Object r8 = r8.get(r1)
            com.google.android.gms.internal.ads.zzqa r8 = (com.google.android.gms.internal.ads.zzqa) r8
            r8.getClass()
            int r6 = r9.zzH
            r7 = -1
            if (r6 == r7) goto L7a
            if (r1 != r5) goto L60
            goto L7a
        L60:
            java.lang.String r9 = "audio/vnd.dts.uhd;profile=p2"
            boolean r9 = r0.equals(r9)
            if (r9 == 0) goto L73
            int r9 = android.os.Build.VERSION.SDK_INT
            r10 = 33
            if (r9 >= r10) goto L73
            r8 = 10
            if (r6 <= r8) goto L85
            goto Lbf
        L73:
            boolean r8 = r8.zza(r6)
            if (r8 != 0) goto L85
            goto Lbf
        L7a:
            int r9 = r9.zzI
            if (r9 != r7) goto L81
            r9 = 48000(0xbb80, float:6.7262E-41)
        L81:
            int r6 = r8.zzb(r9, r10)
        L85:
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 28
            if (r8 > r9) goto L99
            if (r6 != r2) goto L8e
            goto L9a
        L8e:
            r9 = 3
            if (r6 == r9) goto L97
            r9 = 4
            if (r6 == r9) goto L97
            r9 = 5
            if (r6 != r9) goto L99
        L97:
            r3 = r4
            goto L9a
        L99:
            r3 = r6
        L9a:
            r9 = 26
            if (r8 > r9) goto Lac
            java.lang.String r8 = "fugu"
            java.lang.String r9 = android.os.Build.DEVICE
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto Lac
            r8 = 1
            if (r3 != r8) goto Lac
            r3 = 2
        Lac:
            int r8 = com.google.android.gms.internal.ads.zzfk.zzD(r3)
            if (r8 == 0) goto Lbf
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            android.util.Pair r8 = android.util.Pair.create(r9, r8)
            return r8
        Lbf:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzqb.zzf(com.google.android.gms.internal.ads.zzv, com.google.android.gms.internal.ads.zzd):android.util.Pair");
    }
}
