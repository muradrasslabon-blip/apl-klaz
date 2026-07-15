package com.google.android.gms.internal.ads;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import androidx.compose.material.c;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.gson.internal.b;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzicn implements Iterable<Byte>, Serializable {
    public static final zzicn zza = new zzicl(zziee.zzb);
    private int zzb = 0;

    static {
        int i = zzica.zza;
    }

    public static zzicm zzC() {
        return new zzicm(UserVerificationMethods.USER_VERIFY_PATTERN);
    }

    public static int zzD(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            b.v(com.google.android.exoplayer2.metadata.icy.b.o(new StringBuilder(String.valueOf(i).length() + 21), "Beginning index: ", i, " < 0"));
            return 0;
        }
        if (i2 < i) {
            b.v(com.google.android.exoplayer2.metadata.icy.b.n(new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length()), i, "Beginning index larger than ending index: ", i2, ", "));
            return 0;
        }
        b.v(com.google.android.exoplayer2.metadata.icy.b.n(new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length()), i2, "End index: ", i3, " >= "));
        return 0;
    }

    public static /* synthetic */ boolean zzE(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4 = i + i3;
        zzD(i, i4, bArr.length);
        zzD(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    private static zzicn zzk(Iterator it, int i) {
        if (i <= 0) {
            Locale locale = Locale.ROOT;
            b.n(s.m(i, "length (", ") must be >= 1"));
            return null;
        }
        if (i == 1) {
            return (zzicn) it.next();
        }
        int i2 = i >>> 1;
        zzicn zzicnVarZzk = zzk(it, i2);
        zzicn zzicnVarZzk2 = zzk(it, i - i2);
        if (Api.BaseClientBuilder.API_PRIORITY_OTHER - zzicnVarZzk.zzb() >= zzicnVarZzk2.zzb()) {
            return zzift.zzk(zzicnVarZzk, zzicnVarZzk2);
        }
        int iZzb = zzicnVarZzk.zzb();
        int iZzb2 = zzicnVarZzk2.zzb();
        b.n(com.google.android.exoplayer2.metadata.icy.b.n(new StringBuilder(String.valueOf(iZzb).length() + 31 + String.valueOf(iZzb2).length()), iZzb, "ByteString would be too long: ", iZzb2, "+"));
        return null;
    }

    public static zzicn zzt(byte[] bArr, int i, int i2) {
        try {
            return zzu(bArr, i, i2, false);
        } catch (zzieg e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static zzicn zzu(byte[] bArr, int i, int i2, boolean z) {
        if (i2 == 0) {
            return zza;
        }
        zzD(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new zzicl(bArr2);
    }

    public static zzicn zzv(byte[] bArr) {
        try {
            return zzw(bArr, false);
        } catch (zzieg e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static zzicn zzw(byte[] bArr, boolean z) {
        return bArr.length == 0 ? zza : new zzicl(bArr);
    }

    public static zzicn zzx(String str) {
        return str.isEmpty() ? zza : new zzicl(str.getBytes(zziee.zza));
    }

    public static zzicn zzy(Iterable iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? zza : zzk(iterable.iterator(), size);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzicn)) {
            return false;
        }
        zzicn zzicnVar = (zzicn) obj;
        int iZzb = zzb();
        if (iZzb != zzicnVar.zzb()) {
            return false;
        }
        if (iZzb == 0) {
            return true;
        }
        int i = this.zzb;
        int i2 = zzicnVar.zzb;
        if (i == 0 || i2 == 0 || i == i2) {
            return zzj(zzicnVar);
        }
        return false;
    }

    public final int hashCode() {
        int iZzl = this.zzb;
        if (iZzl == 0) {
            int iZzb = zzb();
            iZzl = zzl(iZzb, 0, iZzb);
            if (iZzl == 0) {
                iZzl = 1;
            }
            this.zzb = iZzl;
        }
        return iZzl;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        return b0.d(zzb() <= 50 ? zzigd.zza(zzA()) : zzigd.zza(zzd(0, 47).zzA()).concat(APSSharedUtil.TRUNCATE_SEPARATOR), "\">", c.n("<ByteString@", Integer.toHexString(System.identityHashCode(this)), " size=", " contents=\"", zzb()));
    }

    public final byte[] zzA() {
        int iZzb = zzb();
        if (iZzb == 0) {
            return zziee.zzb;
        }
        byte[] bArr = new byte[iZzb];
        zze(bArr, 0, 0, iZzb);
        return bArr;
    }

    public final String zzB() {
        return zzs() ? "" : zzh(zziee.zza);
    }

    public abstract byte zza(int i);

    public abstract int zzb();

    public abstract zzicn zzc(int i, int i2);

    public abstract zzicn zzd(int i, int i2);

    public abstract void zze(byte[] bArr, int i, int i2, int i3);

    public abstract ByteBuffer zzf();

    public abstract void zzg(zzice zziceVar);

    public abstract String zzh(Charset charset);

    public abstract boolean zzi();

    public abstract boolean zzj(zzicn zzicnVar);

    public abstract int zzl(int i, int i2, int i3);

    public abstract zzicr zzm();

    public abstract int zzp();

    public abstract boolean zzq();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: zzr, reason: merged with bridge method [inline-methods] */
    public zzici iterator() {
        return new zzicf(this);
    }

    public final boolean zzs() {
        return zzb() == 0;
    }

    @Deprecated
    public final void zzz(byte[] bArr, int i, int i2, int i3) {
        zzD(0, i3, zzb());
        zzD(i2, i2 + i3, bArr.length);
        if (i3 > 0) {
            zze(bArr, 0, i2, i3);
        }
    }
}
