package com.google.android.ads.mediationtestsuite.utils;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static List a = null;
    public static List b = null;
    public static List c = null;
    public static List d = null;
    public static Bundle e = null;
    public static AdvertisingIdClient.Info f = null;
    public static boolean g = false;

    public static String a() {
        AdvertisingIdClient.Info info = f;
        if (info == null || info.isLimitAdTrackingEnabled()) {
            return null;
        }
        return f.getId();
    }

    public static String b() {
        if (!g) {
            Log.e("gma_test", "App Info not initialized");
            return null;
        }
        Bundle bundle = e;
        if (bundle == null) {
            return null;
        }
        String string = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        if (string.matches("^ca-app-pub-[0-9]{16}~[0-9]{10}$") || string.matches("^/\\d+~.*$")) {
            return string;
        }
        return null;
    }

    public static void c(Context context) {
        if (g) {
            return;
        }
        try {
            PackageInfo packageInfo = context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), 4235);
            d = Arrays.asList(packageInfo.requestedPermissions);
            a = Arrays.asList(packageInfo.activities);
            ActivityInfo[] activityInfoArr = packageInfo.receivers;
            if (activityInfoArr != null) {
                b = Arrays.asList(activityInfoArr);
            } else {
                b = new ArrayList();
            }
            ProviderInfo[] providerInfoArr = packageInfo.providers;
            if (providerInfoArr != null) {
                c = Arrays.asList(providerInfoArr);
            } else {
                c = new ArrayList();
            }
            e = packageInfo.applicationInfo.metaData;
        } catch (Exception unused) {
            Log.e("gma_test", "Failed to load application info from PackageManager.");
        }
        new Thread(new e(context)).start();
        g = true;
    }
}
