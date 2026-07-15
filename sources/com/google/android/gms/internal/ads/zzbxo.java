package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.common.util.CollectionUtils;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbxo extends zzbxu {
    private String zza;
    private boolean zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private final Object zzi;
    private final zzcki zzj;
    private final Activity zzk;
    private zzcms zzl;
    private ImageView zzm;
    private LinearLayout zzn;
    private final zzbxv zzo;
    private PopupWindow zzp;
    private RelativeLayout zzq;
    private ViewGroup zzr;

    static {
        CollectionUtils.setOf("top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center");
    }

    public zzbxo(zzcki zzckiVar, zzbxv zzbxvVar) {
        super(zzckiVar, "resize");
        this.zza = "top-right";
        this.zzb = true;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = -1;
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = -1;
        this.zzi = new Object();
        this.zzj = zzckiVar;
        this.zzk = zzckiVar.zzj();
        this.zzo = zzbxvVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: zzm, reason: merged with bridge method [inline-methods] */
    public final void zzf(boolean z) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbie.zzmj)).booleanValue()) {
            this.zzq.removeView((View) this.zzj);
            this.zzp.dismiss();
        } else {
            this.zzp.dismiss();
            this.zzq.removeView((View) this.zzj);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbie.zzmk)).booleanValue()) {
            View view = (View) this.zzj;
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
        }
        ViewGroup viewGroup = this.zzr;
        if (viewGroup != null) {
            viewGroup.removeView(this.zzm);
            boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbie.zzml)).booleanValue();
            ViewGroup viewGroup2 = this.zzr;
            if (zBooleanValue) {
                try {
                    zzcki zzckiVar = this.zzj;
                    viewGroup2.addView((View) zzckiVar);
                    zzckiVar.zzaf(this.zzl);
                } catch (IllegalStateException e) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzg("Unable to add webview back to view hierarchy.", e);
                    com.google.android.gms.ads.internal.zzt.zzh().zzg(e, "MraidCallResizeHandler.collapseInternal");
                }
            } else {
                zzcki zzckiVar2 = this.zzj;
                viewGroup2.addView((View) zzckiVar2);
                zzckiVar2.zzaf(this.zzl);
            }
        }
        if (z) {
            zzk("default");
            zzbxv zzbxvVar = this.zzo;
            if (zzbxvVar != null) {
                zzbxvVar.zzb();
            }
        }
        this.zzp = null;
        this.zzq = null;
        this.zzr = null;
        this.zzn = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026d A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0124, B:63:0x0134, B:126:0x026d, B:127:0x0272, B:129:0x0274, B:131:0x0291, B:133:0x029d, B:135:0x02d6, B:141:0x034a, B:164:0x03a1, B:165:0x03b9, B:166:0x03d5, B:168:0x03dd, B:169:0x03e4, B:170:0x040b, B:173:0x040e, B:175:0x043c, B:176:0x044e, B:145:0x0359, B:149:0x0368, B:153:0x0377, B:157:0x0386, B:162:0x0397, B:163:0x039b, B:134:0x02d3, B:178:0x0450, B:179:0x0455, B:65:0x0142, B:67:0x0146, B:97:0x01ea, B:92:0x01c8, B:99:0x01f7, B:101:0x01fb, B:103:0x01ff, B:108:0x020d, B:109:0x021c, B:116:0x0244, B:122:0x0254, B:119:0x024a, B:121:0x0252, B:112:0x023b, B:114:0x0241, B:73:0x0161, B:77:0x017d, B:83:0x01a2, B:82:0x0198, B:87:0x01af, B:91:0x01c1, B:96:0x01d6, B:123:0x0259, B:124:0x0262, B:181:0x0457, B:182:0x045c, B:184:0x045e, B:185:0x0463), top: B:189:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0274 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0124, B:63:0x0134, B:126:0x026d, B:127:0x0272, B:129:0x0274, B:131:0x0291, B:133:0x029d, B:135:0x02d6, B:141:0x034a, B:164:0x03a1, B:165:0x03b9, B:166:0x03d5, B:168:0x03dd, B:169:0x03e4, B:170:0x040b, B:173:0x040e, B:175:0x043c, B:176:0x044e, B:145:0x0359, B:149:0x0368, B:153:0x0377, B:157:0x0386, B:162:0x0397, B:163:0x039b, B:134:0x02d3, B:178:0x0450, B:179:0x0455, B:65:0x0142, B:67:0x0146, B:97:0x01ea, B:92:0x01c8, B:99:0x01f7, B:101:0x01fb, B:103:0x01ff, B:108:0x020d, B:109:0x021c, B:116:0x0244, B:122:0x0254, B:119:0x024a, B:121:0x0252, B:112:0x023b, B:114:0x0241, B:73:0x0161, B:77:0x017d, B:83:0x01a2, B:82:0x0198, B:87:0x01af, B:91:0x01c1, B:96:0x01d6, B:123:0x0259, B:124:0x0262, B:181:0x0457, B:182:0x045c, B:184:0x045e, B:185:0x0463), top: B:189:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x039b A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:11:0x0017, B:13:0x001f, B:14:0x0024, B:16:0x0026, B:18:0x0030, B:19:0x0035, B:21:0x0037, B:23:0x003d, B:24:0x0042, B:26:0x0044, B:28:0x0052, B:29:0x0063, B:31:0x0071, B:32:0x0082, B:34:0x0090, B:35:0x00a1, B:37:0x00af, B:38:0x00c0, B:40:0x00ce, B:41:0x00dc, B:43:0x00ea, B:44:0x00ec, B:46:0x00f0, B:48:0x00f4, B:50:0x00fa, B:53:0x0102, B:57:0x0124, B:63:0x0134, B:126:0x026d, B:127:0x0272, B:129:0x0274, B:131:0x0291, B:133:0x029d, B:135:0x02d6, B:141:0x034a, B:164:0x03a1, B:165:0x03b9, B:166:0x03d5, B:168:0x03dd, B:169:0x03e4, B:170:0x040b, B:173:0x040e, B:175:0x043c, B:176:0x044e, B:145:0x0359, B:149:0x0368, B:153:0x0377, B:157:0x0386, B:162:0x0397, B:163:0x039b, B:134:0x02d3, B:178:0x0450, B:179:0x0455, B:65:0x0142, B:67:0x0146, B:97:0x01ea, B:92:0x01c8, B:99:0x01f7, B:101:0x01fb, B:103:0x01ff, B:108:0x020d, B:109:0x021c, B:116:0x0244, B:122:0x0254, B:119:0x024a, B:121:0x0252, B:112:0x023b, B:114:0x0241, B:73:0x0161, B:77:0x017d, B:83:0x01a2, B:82:0x0198, B:87:0x01af, B:91:0x01c1, B:96:0x01d6, B:123:0x0259, B:124:0x0262, B:181:0x0457, B:182:0x045c, B:184:0x045e, B:185:0x0463), top: B:189:0x0009, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(java.util.Map r19) {
        /*
            Method dump skipped, instruction units count: 1180
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbxo.zza(java.util.Map):void");
    }

    public final void zzb(final boolean z) {
        synchronized (this.zzi) {
            try {
                if (this.zzp != null) {
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbie.zzmi)).booleanValue() || Looper.getMainLooper().getThread() == Thread.currentThread()) {
                        zzf(z);
                    } else {
                        zzcff.zzf.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbxn
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zzf(z);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzc(int i, int i2, boolean z) {
        synchronized (this.zzi) {
            this.zzc = i;
            this.zzd = i2;
        }
    }

    public final boolean zzd() {
        boolean z;
        synchronized (this.zzi) {
            z = this.zzp != null;
        }
        return z;
    }

    public final void zze(int i, int i2) {
        this.zzc = i;
        this.zzd = i2;
    }
}
