package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebView;
import androidx.compose.material.c;
import com.amazon.aps.shared.APSAnalytics;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.device.ads.DtbDeviceData;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class zzfvi {
    private final String zza;
    private zzfwk zzb;
    private long zzc;
    private int zzd;

    public zzfvi(String str) {
        zzp();
        this.zza = str;
        this.zzb = new zzfwk(null);
    }

    public void zzb() {
        this.zzb.clear();
    }

    public final void zzc(WebView webView) {
        this.zzb = new zzfwk(webView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView zzd() {
        return (WebView) this.zzb.get();
    }

    public final boolean zze() {
        return this.zzb.get() != 0;
    }

    public final void zzf(boolean z) {
        if (zze()) {
            zzfuz.zza().zzf(zzd(), this.zza, true != z ? "backgrounded" : "foregrounded");
        }
    }

    public final void zzg(boolean z) {
        if (zze()) {
            zzfuz.zza().zzg(zzd(), this.zza, true != z ? "unlocked" : "locked");
        }
    }

    public final void zzh(String str, long j) {
        if (j >= this.zzc) {
            this.zzd = 2;
            zzfuz.zza().zze(zzd(), this.zza, str);
        }
    }

    public final void zzi(String str, long j) {
        if (j < this.zzc || this.zzd == 3) {
            return;
        }
        this.zzd = 3;
        zzfuz.zza().zze(zzd(), this.zza, str);
    }

    public final void zzj(zzftv zzftvVar) {
        zzfuz.zza().zzb(zzd(), this.zza, zzftvVar.zzb());
    }

    public void zzk(zzfty zzftyVar, zzftw zzftwVar) {
        zzl(zzftyVar, zzftwVar, null);
    }

    public final void zzl(zzfty zzftyVar, zzftw zzftwVar, JSONObject jSONObject) {
        String strZzh = zzftyVar.zzh();
        JSONObject jSONObject2 = new JSONObject();
        zzfvo.zzc(jSONObject2, "environment", "app");
        zzfvo.zzc(jSONObject2, "adSessionType", zzftwVar.zzi());
        JSONObject jSONObject3 = new JSONObject();
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        zzfvo.zzc(jSONObject3, "deviceType", c.k(new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(str2).length()), str, "; ", str2));
        zzfvo.zzc(jSONObject3, DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, Integer.toString(Build.VERSION.SDK_INT));
        zzfvo.zzc(jSONObject3, ApsMetricsDataMap.APSMETRICS_FIELD_OS, APSAnalytics.OS_NAME);
        zzfvo.zzc(jSONObject2, "deviceInfo", jSONObject3);
        zzfvo.zzc(jSONObject2, "deviceCategory", zzfvn.zzb().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        zzfvo.zzc(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        zzfvo.zzc(jSONObject4, "partnerName", zzftwVar.zzc().zzb());
        zzfvo.zzc(jSONObject4, "partnerVersion", zzftwVar.zzc().zzc());
        zzfvo.zzc(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        zzfvo.zzc(jSONObject5, "libraryVersion", "1.5.2-google_20241009");
        zzfvo.zzc(jSONObject5, "appId", zzfux.zza().zzb().getApplicationContext().getPackageName());
        zzfvo.zzc(jSONObject2, "app", jSONObject5);
        if (zzftwVar.zzg() != null) {
            zzfvo.zzc(jSONObject2, "contentUrl", zzftwVar.zzg());
        }
        if (zzftwVar.zzh() != null) {
            zzfvo.zzc(jSONObject2, "customReferenceData", zzftwVar.zzh());
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = zzftwVar.zzd().iterator();
        if (it.hasNext()) {
            throw null;
        }
        zzfuz.zza().zzc(zzd(), strZzh, jSONObject2, jSONObject6, jSONObject);
    }

    public final void zzm() {
        zzfuz.zza().zzd(zzd(), this.zza);
    }

    public final void zzn(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        zzfvo.zzc(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        zzfuz.zza().zzi(zzd(), jSONObject);
    }

    public final void zzo(float f) {
        zzfuz.zza().zzh(zzd(), this.zza, f);
    }

    public final void zzp() {
        this.zzc = System.nanoTime();
        this.zzd = 1;
    }

    public void zza() {
    }
}
