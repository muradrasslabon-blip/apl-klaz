package org.prebid.mobile;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.location.DeviceOrientationRequest;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import org.prebid.mobile.http.HTTPGet;
import org.prebid.mobile.http.HTTPResponse;
import org.prebid.mobile.http.HttpErrorCode;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class SharedNetworkManager {
    public static SharedNetworkManager d;
    public ArrayList a;
    public Timer b;
    public boolean c;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public class UrlObject {
        public final String a;
        public int b = 0;

        public UrlObject(String str) {
            this.a = str;
        }
    }

    public static SharedNetworkManager a(Context context) {
        if (d == null) {
            SharedNetworkManager sharedNetworkManager = new SharedNetworkManager();
            sharedNetworkManager.a = new ArrayList();
            sharedNetworkManager.c = context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0;
            d = sharedNetworkManager;
        }
        return d;
    }

    public final boolean b(Context context) {
        if (!this.c) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final void c(Context context) {
        if (this.b == null) {
            final WeakReference weakReference = new WeakReference(context);
            Timer timer = new Timer();
            this.b = timer;
            timer.scheduleAtFixedRate(new TimerTask() { // from class: org.prebid.mobile.SharedNetworkManager.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    Timer timer2;
                    SharedNetworkManager sharedNetworkManager = SharedNetworkManager.this;
                    ArrayList arrayList = sharedNetworkManager.a;
                    Context context2 = (Context) weakReference.get();
                    if (context2 == null) {
                        Timer timer3 = sharedNetworkManager.b;
                        if (timer3 != null) {
                            timer3.cancel();
                            sharedNetworkManager.b = null;
                            return;
                        }
                        return;
                    }
                    while (!arrayList.isEmpty() && sharedNetworkManager.b(context2)) {
                        final UrlObject urlObject = (UrlObject) arrayList.remove(0);
                        if (urlObject.b < 3) {
                            new HTTPGet() { // from class: org.prebid.mobile.SharedNetworkManager.1.1
                                @Override // org.prebid.mobile.http.HTTPGet
                                public final String c() {
                                    return urlObject.a;
                                }

                                @Override // org.prebid.mobile.http.HTTPGet
                                public final void e(HTTPResponse hTTPResponse) {
                                    if (hTTPResponse.a || hTTPResponse.b != HttpErrorCode.CONNECTION_FAILURE) {
                                        return;
                                    }
                                    UrlObject urlObject2 = urlObject;
                                    urlObject2.b++;
                                    SharedNetworkManager.this.a.add(urlObject2);
                                }
                            }.b();
                        }
                    }
                    if (!arrayList.isEmpty() || (timer2 = sharedNetworkManager.b) == null) {
                        return;
                    }
                    timer2.cancel();
                    sharedNetworkManager.b = null;
                }
            }, DeviceOrientationRequest.OUTPUT_PERIOD_MEDIUM, DeviceOrientationRequest.OUTPUT_PERIOD_MEDIUM);
        }
    }
}
