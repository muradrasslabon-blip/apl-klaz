package com.adjust.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.braze.l1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class GooglePlayServicesClient {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class GooglePlayServicesInfo {
        private final String gpsAdid;
        private final Boolean trackingEnabled;

        public GooglePlayServicesInfo(String str, Boolean bool) {
            this.gpsAdid = str;
            this.trackingEnabled = bool;
        }

        public String getGpsAdid() {
            return this.gpsAdid;
        }

        public Boolean isTrackingEnabled() {
            return this.trackingEnabled;
        }
    }

    public static GooglePlayServicesInfo getGooglePlayServicesInfo(Context context, long j) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            l1.a("Google Play Services info can't be accessed from the main thread");
            return null;
        }
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        o0 o0Var = new o0(j);
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        if (!context.bindService(intent, o0Var, 1)) {
            okhttp3.internal.f.i("Google Play connection failed");
            return null;
        }
        try {
            try {
                p0 p0Var = new p0(o0Var.a());
                return new GooglePlayServicesInfo(p0Var.e(), p0Var.f());
            } catch (Exception e) {
                throw e;
            }
        } finally {
            context.unbindService(o0Var);
        }
    }
}
