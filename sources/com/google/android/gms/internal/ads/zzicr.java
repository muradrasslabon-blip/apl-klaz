package com.google.android.gms.internal.ads;

import androidx.compose.ui.graphics.colorspace.c;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzicr {
    public static final /* synthetic */ int zze = 0;
    private static volatile int zzf = 100;
    int zza;
    int zzb;
    final int zzc = zzf;
    Object zzd;

    private zzicr() {
    }

    public static zzicr zzH(InputStream inputStream, int i) {
        if (inputStream != null) {
            return new zzicq(inputStream, 4096, null);
        }
        byte[] bArr = zziee.zzb;
        int length = bArr.length;
        return zzI(bArr, 0, 0, false);
    }

    public static zzicr zzI(byte[] bArr, int i, int i2, boolean z) {
        zzicp zzicpVar = new zzicp(bArr, i, i2, z, null);
        try {
            zzicpVar.zzB(i2);
            return zzicpVar;
        } catch (zzieg e) {
            c.o(e);
            return null;
        }
    }

    public static int zzM(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static long zzN(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public static int zzO(int i, InputStream inputStream) throws IOException {
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            return i;
        }
        int i2 = i & 127;
        int i3 = 7;
        while (i3 < 32) {
            int i4 = inputStream.read();
            if (i4 == -1) {
                com.google.android.exoplayer2.extractor.mp3.c.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            i2 |= (i4 & 127) << i3;
            if ((i4 & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
                return i2;
            }
            i3 += 7;
        }
        while (i3 < 64) {
            int i5 = inputStream.read();
            if (i5 == -1) {
                com.google.android.exoplayer2.extractor.mp3.c.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0;
            }
            if ((i5 & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
                return i2;
            }
            i3 += 7;
        }
        com.google.android.exoplayer2.extractor.mp3.c.p("CodedInputStream encountered a malformed varint.");
        return 0;
    }

    public abstract int zzB(int i);

    public abstract void zzC(int i);

    public abstract boolean zzD();

    public abstract int zzE();

    public final void zzJ() throws zzieg {
        if (this.zza + this.zzb < this.zzc) {
            return;
        }
        com.google.android.exoplayer2.extractor.mp3.c.p("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void zzK() {
        if (this.zzb == 0) {
            zzb(0);
        }
    }

    public final void zzL() throws zzieg {
        int iZza;
        do {
            iZza = zza();
            if (iZza == 0) {
                return;
            }
            zzJ();
            this.zzb++;
            this.zzb--;
        } while (zzc(iZza));
    }

    public abstract int zza();

    public abstract void zzb(int i);

    public abstract boolean zzc(int i);

    public abstract double zzd();

    public abstract float zze();

    public abstract long zzf();

    public abstract long zzg();

    public abstract int zzh();

    public abstract long zzi();

    public abstract int zzj();

    public abstract boolean zzk();

    public abstract String zzl();

    public abstract String zzm();

    public abstract zzicn zzn();

    public abstract int zzo();

    public abstract int zzp();

    public abstract int zzq();

    public abstract long zzr();

    public abstract int zzs();

    public abstract long zzt();

    public /* synthetic */ zzicr(byte[] bArr) {
    }
}
