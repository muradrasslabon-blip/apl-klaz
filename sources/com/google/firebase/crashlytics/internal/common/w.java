package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.camera.camera2.pipe.compat.e4;
import androidx.compose.foundation.w0;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.android.gms.tasks.Tasks;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w {
    public static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    public static final String h = Pattern.quote("/");
    public final x a;
    public final Context b;
    public final String c;
    public final com.google.firebase.installations.e d;
    public final e4 e;
    public c f;

    public w(Context context, String str, com.google.firebase.installations.e eVar, e4 e4Var) {
        if (context == null) {
            com.google.gson.internal.b.n("appContext must not be null");
            throw null;
        }
        if (str == null) {
            com.google.gson.internal.b.n("appIdentifier must not be null");
            throw null;
        }
        this.b = context;
        this.c = str;
        this.d = eVar;
        this.e = e4Var;
        this.a = new x();
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        Log.isLoggable("FirebaseCrashlytics", 2);
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final v b(boolean z) {
        String str;
        if (!((Boolean) new w0(0, com.google.firebase.crashlytics.internal.concurrency.d.d, com.google.firebase.crashlytics.internal.concurrency.c.class, "isNotMainThread", "isNotMainThread()Z", 0, 11).invoke()).booleanValue()) {
            Thread.currentThread().getName();
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.google.firebase.installations.e eVar = this.d;
        String str2 = null;
        if (z) {
            try {
                str = ((com.google.firebase.installations.a) Tasks.await(((com.google.firebase.installations.d) eVar).d(), DeviceOrientationRequest.OUTPUT_PERIOD_MEDIUM, timeUnit)).a;
            } catch (Exception e) {
                Log.w("FirebaseCrashlytics", "Error getting Firebase authentication token.", e);
                str = null;
            }
        } else {
            str = null;
        }
        try {
            str2 = (String) Tasks.await(((com.google.firebase.installations.d) eVar).c(), DeviceOrientationRequest.OUTPUT_PERIOD_MEDIUM, timeUnit);
        } catch (Exception e2) {
            Log.w("FirebaseCrashlytics", "Error getting Firebase installation id.", e2);
        }
        return new v(str2, str);
    }

    public final synchronized c c() {
        String str;
        c cVar = this.f;
        if (cVar != null && (cVar.b != null || !this.e.A())) {
            return this.f;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        Log.isLoggable("FirebaseCrashlytics", 2);
        if (this.e.A()) {
            v vVarB = b(false);
            Log.isLoggable("FirebaseCrashlytics", 2);
            if (vVarB.a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                vVarB = new v(str, null);
            }
            if (Objects.equals(vVarB.a, string)) {
                this.f = new c(sharedPreferences.getString("crashlytics.installation.id", null), vVarB.a, vVarB.b);
            } else {
                this.f = new c(a(sharedPreferences, vVarB.a), vVarB.a, vVarB.b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f = new c(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.f = new c(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        Objects.toString(this.f);
        Log.isLoggable("FirebaseCrashlytics", 2);
        return this.f;
    }

    public final String d() {
        String str;
        x xVar = this.a;
        Context context = this.b;
        synchronized (xVar) {
            try {
                if (xVar.a == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    xVar.a = installerPackageName;
                }
                str = "".equals(xVar.a) ? null : xVar.a;
            } finally {
            }
        }
        return str;
    }
}
