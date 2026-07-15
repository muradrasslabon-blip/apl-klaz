package com.iab.omid.library.amazon.publisher;

import android.os.Build;
import android.webkit.WebView;
import androidx.compose.runtime.internal.k;
import com.amazon.aps.shared.APSAnalytics;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.device.ads.DtbDeviceData;
import com.google.firebase.crashlytics.internal.model.t1;
import com.iab.omid.library.amazon.adsession.m;
import com.iab.omid.library.prebidorg.adsession.h;
import com.iab.omid.library.prebidorg.adsession.i;
import com.iab.omid.library.prebidorg.internal.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public final /* synthetic */ int a = 1;
    public long b;
    public Object c;
    public Object d;
    public Object e;
    public Enum f;

    public b(String str) {
        g();
        this.c = str;
        this.d = new k(null);
    }

    public void a(m mVar, com.iab.omid.library.amazon.adsession.d dVar) {
        b(mVar, dVar, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.iab.omid.library.amazon.adsession.m r7, com.iab.omid.library.amazon.adsession.d r8, org.json.JSONObject r9) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.iab.omid.library.amazon.publisher.b.b(com.iab.omid.library.amazon.adsession.m, com.iab.omid.library.amazon.adsession.d, org.json.JSONObject):void");
    }

    public void c(i iVar, com.google.firebase.crashlytics.internal.persistence.c cVar) {
        d(iVar, cVar, null);
    }

    public void d(i iVar, com.google.firebase.crashlytics.internal.persistence.c cVar, JSONObject jSONObject) {
        String str = iVar.h;
        JSONObject jSONObject2 = new JSONObject();
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject2, "environment", "app");
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject2, "adSessionType", (com.iab.omid.library.prebidorg.adsession.a) cVar.h);
        JSONObject jSONObject3 = new JSONObject();
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject3, DtbDeviceData.DEVICE_DATA_OS_VERSION_KEY, Integer.toString(Build.VERSION.SDK_INT));
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject3, ApsMetricsDataMap.APSMETRICS_FIELD_OS, APSAnalytics.OS_NAME);
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject2, "deviceInfo", jSONObject3);
        int currentModeType = com.microsoft.clarity.models.display.common.b.b.getCurrentModeType();
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject2, "deviceCategory", (currentModeType != 1 ? currentModeType != 4 ? com.iab.omid.library.prebidorg.adsession.c.OTHER : com.iab.omid.library.prebidorg.adsession.c.CTV : com.iab.omid.library.prebidorg.adsession.c.MOBILE).toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        com.google.firebase.crashlytics.internal.d dVar = (com.google.firebase.crashlytics.internal.d) cVar.c;
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject4, "partnerName", dVar.a);
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject4, "partnerVersion", dVar.b);
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject5, "libraryVersion", "1.4.1-Prebidorg");
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject5, "appId", f.b.a.getApplicationContext().getPackageName());
        com.iab.omid.library.prebidorg.utils.b.b(jSONObject2, "app", jSONObject5);
        String str2 = (String) cVar.g;
        if (str2 != null) {
            com.iab.omid.library.prebidorg.utils.b.b(jSONObject2, "customReferenceData", str2);
        }
        JSONObject jSONObject6 = new JSONObject();
        for (h hVar : Collections.unmodifiableList((ArrayList) cVar.e)) {
            com.iab.omid.library.prebidorg.utils.b.b(jSONObject6, hVar.a, hVar.c);
        }
        t1.q(j(), "startSession", str, jSONObject2, jSONObject6, jSONObject);
    }

    public void e(String str) {
        t1.q(j(), "publishMediaEvent", str);
    }

    public final void f(Date date) {
        switch (this.a) {
            case 0:
                if (date != null) {
                    JSONObject jSONObject = new JSONObject();
                    com.iab.omid.library.amazon.utils.b.b(jSONObject, "timestamp", Long.valueOf(date.getTime()));
                    com.iab.omid.library.amazon.internal.i.a.a(j(), "setLastActivity", jSONObject);
                    break;
                }
                break;
            default:
                if (date != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    com.iab.omid.library.prebidorg.utils.b.b(jSONObject2, "timestamp", Long.valueOf(date.getTime()));
                    t1.q(j(), "setLastActivity", jSONObject2);
                    break;
                }
                break;
        }
    }

    public void g() {
        this.b = System.nanoTime();
        this.f = a.a;
    }

    public void h() {
        this.b = System.nanoTime();
        this.f = com.iab.omid.library.prebidorg.publisher.a.a;
    }

    public void i() {
        switch (this.a) {
            case 0:
                ((k) this.d).clear();
                break;
            default:
                ((k) this.c).clear();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView j() {
        switch (this.a) {
            case 0:
                return (WebView) ((k) this.d).get();
            default:
                return (WebView) ((k) this.c).get();
        }
    }

    public void k() {
        int i = this.a;
    }

    private void l() {
    }

    private void m() {
    }

    public b() {
        h();
        this.c = new k(null);
    }
}
