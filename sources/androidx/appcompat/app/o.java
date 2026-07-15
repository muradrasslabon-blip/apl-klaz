package androidx.appcompat.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.adjust.sdk.AdjustInstance;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ o(Context context, int i) {
        this.a = i;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i = this.a;
        Context context = this.b;
        switch (i) {
            case 0:
                if (Build.VERSION.SDK_INT >= 33) {
                    androidx.room.y yVar = AppCompatDelegate.a;
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (AppCompatDelegate.h().e()) {
                            String strE = androidx.core.app.g.e(context);
                            Object systemService = context.getSystemService("locale");
                            if (systemService != null) {
                                q.b(systemService, p.a(strE));
                            }
                        }
                        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                AppCompatDelegate.f = true;
                break;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new o(context, 2));
                break;
            case 2:
                androidx.profileinstaller.d.t(context, new androidx.arch.core.executor.a(1), androidx.profileinstaller.d.a, false);
                break;
            case 3:
                AdjustInstance.lambda$setSendingReferrersAsNotSent$2(context);
                break;
            default:
                ebk.data.local.shared_prefs.c cVar = ebk.util.sponsored_ads.a.a;
                try {
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                    advertisingIdInfo.getClass();
                    String id = advertisingIdInfo.getId();
                    if (id != null) {
                        cVar.getClass();
                        SharedPreferences sharedPreferencesC = cVar.c();
                        sharedPreferencesC.getClass();
                        SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
                        editorEdit.putString("ADVERTISING_IDENTIFIER", id);
                        editorEdit.apply();
                    }
                    boolean zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
                    SharedPreferences sharedPreferencesC2 = cVar.c();
                    sharedPreferencesC2.getClass();
                    SharedPreferences.Editor editorEdit2 = sharedPreferencesC2.edit();
                    editorEdit2.putBoolean("LIMIT_AD_TRACKING_ENABLED", zIsLimitAdTrackingEnabled);
                    editorEdit2.apply();
                } catch (Exception e) {
                    timber.log.c.a.d(e);
                }
                break;
        }
    }
}
