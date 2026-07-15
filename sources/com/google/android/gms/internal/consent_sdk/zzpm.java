package com.google.android.gms.internal.consent_sdk;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import androidx.compose.material.c;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.google.gson.internal.b;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzpm implements Iterable, Serializable {
    public static final zzpm zzb = new zzpk(zzqs.zzb);
    private int zza = 0;

    static {
        int i = zzpc.zza;
    }

    public static int zzi(int i, int i2, int i3) {
        if (((i3 - 47) | 47) >= 0) {
            return 47;
        }
        b.v(s.l(i3, "End index: 47 >= "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzpm)) {
            return false;
        }
        zzpm zzpmVar = (zzpm) obj;
        int iZzd = zzd();
        if (iZzd != zzpmVar.zzd()) {
            return false;
        }
        if (iZzd == 0) {
            return true;
        }
        int i = this.zza;
        int i2 = zzpmVar.zza;
        if (i == 0 || i2 == 0 || i == i2) {
            return zzh(zzpmVar);
        }
        return false;
    }

    public final int hashCode() {
        int iZze = this.zza;
        if (iZze == 0) {
            int iZzd = zzd();
            iZze = zze(iZzd, 0, iZzd);
            if (iZze == 0) {
                iZze = 1;
            }
            this.zza = iZze;
        }
        return iZze;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzpf(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        return b0.d(zzd() <= 50 ? zzsk.zza(this) : zzsk.zza(zzf(0, 47)).concat(APSSharedUtil.TRUNCATE_SEPARATOR), "\">", c.n("<ByteString@", Integer.toHexString(System.identityHashCode(this)), " size=", " contents=\"", zzd()));
    }

    public abstract byte zza(int i);

    public abstract byte zzb(int i);

    public abstract int zzd();

    public abstract int zze(int i, int i2, int i3);

    public abstract zzpm zzf(int i, int i2);

    public abstract void zzg(zzpe zzpeVar);

    public abstract boolean zzh(zzpm zzpmVar);
}
