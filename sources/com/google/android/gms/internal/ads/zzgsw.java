package com.google.android.gms.internal.ads;

import com.adyen.checkout.components.core.internal.data.model.i;
import com.braze.models.r;
import com.google.gson.internal.b;
import okhttp3.internal.f;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgsw {
    public static void zza(boolean z) {
        if (z) {
            return;
        }
        f.m();
    }

    public static void zzb(boolean z, Object obj) {
        if (z) {
            return;
        }
        b.n((String) obj);
    }

    public static void zzc(boolean z, String str, char c) {
        if (z) {
            return;
        }
        b.n(zzgtn.zzd(str, Character.valueOf(c)));
    }

    public static void zzd(boolean z, String str, int i) {
        if (z) {
            return;
        }
        b.n(zzgtn.zzd(str, Integer.valueOf(i)));
    }

    public static void zze(boolean z, String str, long j) {
        if (z) {
            return;
        }
        b.n(zzgtn.zzd(str, Long.valueOf(j)));
    }

    public static void zzf(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        b.n(zzgtn.zzd(str, obj));
    }

    public static void zzg(boolean z, String str, int i, int i2) {
        if (z) {
            return;
        }
        b.n(zzgtn.zzd(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void zzh(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        b.n(zzgtn.zzd(str, obj, obj2));
    }

    public static void zzi(boolean z) {
        if (z) {
            return;
        }
        b.r();
    }

    public static void zzj(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static Object zzk(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        r.c((String) obj2);
        return null;
    }

    public static Object zzl(Object obj, String str, Object obj2) {
        if (obj != null) {
            return obj;
        }
        r.c(zzgtn.zzd(str, obj2));
        return null;
    }

    public static int zzm(int i, int i2, String str) {
        String strZzd;
        if (i >= 0 && i < i2) {
            return i;
        }
        if (i < 0) {
            strZzd = zzgtn.zzd("%s (%s) must not be negative", "index", Integer.valueOf(i));
        } else {
            if (i2 < 0) {
                b.n(i.c(i2, "negative size: ", new StringBuilder(String.valueOf(i2).length() + 15)));
                return 0;
            }
            strZzd = zzgtn.zzd("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IndexOutOfBoundsException(strZzd);
    }

    public static int zzn(int i, int i2, String str) {
        if (i >= 0 && i <= i2) {
            return i;
        }
        b.v(zzp(i, i2, "index"));
        return 0;
    }

    public static void zzo(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? zzp(i, i3, "start index") : (i2 < 0 || i2 > i3) ? zzp(i2, i3, "end index") : zzgtn.zzd("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    private static String zzp(int i, int i2, String str) {
        if (i < 0) {
            return zzgtn.zzd("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return zzgtn.zzd("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        b.n(i.c(i2, "negative size: ", new StringBuilder(String.valueOf(i2).length() + 15)));
        return null;
    }
}
