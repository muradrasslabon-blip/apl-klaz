package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Choreographer;
import android.view.Surface;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzadt {
    private final Context zzb;
    private zzadp zzc;
    private boolean zzd;
    private Surface zze;
    private float zzg;
    private float zzh;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;
    private long zzr;
    private long zzs;
    private final zzacp zza = new zzacp();
    private float zzf = -1.0f;
    private float zzi = 1.0f;
    private int zzj = 0;

    public zzadt(Context context) {
        this.zzb = context;
    }

    private final void zzj() {
        this.zzm = 0L;
        this.zzq = -1L;
        this.zzn = -1L;
        this.zzk = 0L;
        this.zzl = 0L;
    }

    private final void zzk() {
        if (Build.VERSION.SDK_INT < 30 || this.zze == null) {
            return;
        }
        zzacp zzacpVar = this.zza;
        float fZzg = zzacpVar.zzc() ? zzacpVar.zzg() : this.zzf;
        float f = this.zzg;
        if (fZzg != f) {
            if (fZzg != -1.0f && f != -1.0f) {
                float f2 = 1.0f;
                if (zzacpVar.zzc() && zzacpVar.zze() >= 5000000000L) {
                    f2 = 0.1f;
                }
                if (Math.abs(fZzg - this.zzg) < f2) {
                    return;
                }
            } else if (fZzg == -1.0f && zzacpVar.zzd() < 30) {
                return;
            }
            this.zzg = fZzg;
            zzl(false);
        }
    }

    private final void zzl(boolean z) {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.zze) == null || this.zzj == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        boolean z2 = this.zzd;
        float f = BitmapDescriptorFactory.HUE_RED;
        if (z2) {
            float f2 = this.zzg;
            if (f2 != -1.0f) {
                f = this.zzi * f2;
            }
        }
        if (z || this.zzh != f) {
            this.zzh = f;
            zzado.zza(this.zze, f);
        }
    }

    private final void zzm() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.zze) == null || this.zzj == Integer.MIN_VALUE || this.zzh == BitmapDescriptorFactory.HUE_RED || !surface.isValid()) {
            return;
        }
        this.zzh = BitmapDescriptorFactory.HUE_RED;
        zzado.zza(this.zze, BitmapDescriptorFactory.HUE_RED);
    }

    public final void zza(int i) {
        if (this.zzj == i) {
            return;
        }
        this.zzj = i;
        zzl(true);
    }

    public final void zzb() {
        this.zzd = true;
        zzj();
        DisplayManager displayManager = (DisplayManager) this.zzb.getSystemService("display");
        zzadp zzadsVar = null;
        if (displayManager != null) {
            try {
                Choreographer choreographer = Choreographer.getInstance();
                zzadsVar = Build.VERSION.SDK_INT >= 33 ? new zzads(choreographer, displayManager, null) : new zzadq(choreographer, displayManager, null);
            } catch (RuntimeException e) {
                zzef.zzd("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
            }
        }
        this.zzc = zzadsVar;
        if (zzadsVar != null) {
            zzadsVar.zza();
        }
        zzl(false);
    }

    public final void zzc(Surface surface) {
        if (this.zze == surface) {
            return;
        }
        zzm();
        this.zze = surface;
        zzl(true);
    }

    public final void zzd() {
        zzj();
    }

    public final void zze(float f) {
        this.zzi = f;
        zzl(false);
    }

    public final void zzf(float f) {
        this.zzf = f;
        this.zza.zza();
        zzk();
    }

    public final void zzg(long j) {
        long j2 = this.zzn;
        if (j2 != -1) {
            this.zzq = j2;
            this.zzr = this.zzo;
            this.zzs = this.zzp;
            this.zzk = this.zzl;
        }
        this.zzm++;
        this.zza.zzb(j * 1000);
        zzk();
    }

    public final void zzh() {
        this.zzd = false;
        zzadp zzadpVar = this.zzc;
        if (zzadpVar != null) {
            zzadpVar.zzb();
        }
        zzm();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long zzi(long r19, long r21) {
        /*
            r18 = this;
            r0 = r18
            r1 = r21
            long r3 = r0.zzq
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L43
            com.google.android.gms.internal.ads.zzacp r3 = r0.zza
            boolean r4 = r3.zzc()
            if (r4 == 0) goto L24
            long r3 = r3.zzf()
            long r5 = r0.zzm
            long r7 = r0.zzq
            long r5 = r5 - r7
            long r5 = r5 * r3
            float r3 = r0.zzi
            float r4 = (float) r5
            float r4 = r4 / r3
            long r3 = (long) r4
            goto L30
        L24:
            long r3 = r0.zzs
            long r3 = r1 - r3
            float r5 = r0.zzi
            r6 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r6
            float r3 = (float) r3
            float r3 = r3 / r5
            long r3 = (long) r3
        L30:
            long r5 = r0.zzr
            long r5 = r5 + r3
            long r3 = r19 - r5
            long r3 = java.lang.Math.abs(r3)
            r7 = 20000000(0x1312d00, double:9.881313E-317)
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 <= 0) goto L45
            r0.zzj()
        L43:
            r5 = r19
        L45:
            long r3 = r0.zzm
            r0.zzn = r3
            r0.zzo = r5
            r0.zzp = r1
            com.google.android.gms.internal.ads.zzadp r1 = r0.zzc
            if (r1 != 0) goto L53
            goto Lbb
        L53:
            long r1 = r1.zzc
            com.google.android.gms.internal.ads.zzadp r3 = r0.zzc
            long r3 = r3.zzd
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r9 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r9 == 0) goto Lbb
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 == 0) goto Lbb
            long r7 = r5 - r1
            long r7 = r7 / r3
            long r7 = r7 * r3
            long r7 = r7 + r1
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 > 0) goto L72
            long r1 = r7 - r3
            goto L79
        L72:
            long r1 = r7 + r3
            r16 = r7
            r7 = r1
            r1 = r16
        L79:
            r9 = 2
            long r9 = r3 / r9
            long r11 = r7 - r5
            long r5 = r5 - r1
            long r13 = r11 - r5
            long r13 = java.lang.Math.abs(r13)
            int r9 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r9 >= 0) goto La9
            r9 = 4
            long r9 = r3 / r9
            int r13 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r13 >= 0) goto La6
            r19 = 0
            long r14 = r0.zzk
            int r13 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
            if (r13 == 0) goto L9d
        L9a:
            r0.zzl = r14
            goto Lac
        L9d:
            int r13 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r13 >= 0) goto La2
            long r9 = -r9
        La2:
            r0.zzl = r9
            r14 = r9
            goto Lac
        La6:
            r9 = 0
            goto La2
        La9:
            long r14 = r0.zzk
            goto L9a
        Lac:
            long r11 = r11 + r14
            int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r0 >= 0) goto Lb2
            goto Lb3
        Lb2:
            r7 = r1
        Lb3:
            r0 = 80
            long r3 = r3 * r0
            r0 = 100
            long r3 = r3 / r0
            long r7 = r7 - r3
            return r7
        Lbb:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadt.zzi(long, long):long");
    }
}
