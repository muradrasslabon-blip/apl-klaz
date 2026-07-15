package com.google.android.play.core.appupdate.internal;

import android.content.Context;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.camera.camera2.pipe.g1;
import androidx.work.impl.v;
import com.amazon.device.ads.DtbConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.IllegalFormatException;
import java.util.Locale;
import kotlin.collections.t;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public String a;

    public k(Context context, String str, String str2) {
        context.getClass();
        String[] strArr = {"microsoft_clarity", str};
        char c = File.separatorChar;
        String strF = t.F(strArr, String.valueOf(c), null, null, null, 62);
        if (str2 == null) {
            str2 = context.getCacheDir().toString();
            str2.getClass();
        }
        this.a = t.F(new String[]{str2, strF}, String.valueOf(c), null, null, null, 62);
    }

    public static void a(com.zeotap.collect.sqlite.a aVar, com.google.firebase.crashlytics.internal.settings.e eVar) {
        String str = eVar.a;
        if (str != null) {
            aVar.L("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        aVar.L("X-CRASHLYTICS-API-CLIENT-TYPE", DtbConstants.NATIVE_OS_NAME);
        aVar.L("X-CRASHLYTICS-API-CLIENT-VERSION", "20.0.5");
        aVar.L("Accept", "application/json");
        aVar.L("X-CRASHLYTICS-DEVICE-MODEL", eVar.b);
        String str2 = eVar.c;
        if (str2 != null) {
            aVar.L("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = eVar.d;
        if (str3 != null) {
            aVar.L("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = eVar.e.c().a;
        if (str4 != null) {
            aVar.L("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap c(com.google.firebase.crashlytics.internal.settings.e eVar) {
        HashMap map = new HashMap();
        map.put("build_version", eVar.h);
        map.put("display_version", eVar.g);
        map.put("source", Integer.toString(eVar.i));
        String str = eVar.f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public static String i(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e);
                str2 = androidx.room.coroutines.f.m(str2, " [", TextUtils.join(", ", objArr), "]");
            }
        }
        return g1.q(str, " : ", str2);
    }

    public String b(String str) {
        str.getClass();
        return t.F(new String[]{this.a, str}, String.valueOf(File.separatorChar), null, null, null, 62);
    }

    public JSONObject d(androidx.compose.runtime.tooling.m mVar) {
        String str = this.a;
        int i = mVar.b;
        Log.isLoggable("FirebaseCrashlytics", 2);
        if (i != 200 && i != 201 && i != 202 && i != 203) {
            Log.e("FirebaseCrashlytics", "Settings request failed; (status: " + i + ") from " + str, null);
            return null;
        }
        String str2 = mVar.a;
        try {
            return new JSONObject(str2);
        } catch (Exception e) {
            Log.w("FirebaseCrashlytics", "Failed to parse settings JSON from ".concat(str), e);
            Log.w("FirebaseCrashlytics", "Settings response " + str2, null);
            return null;
        }
    }

    public long e(String str, String str2, com.microsoft.clarity.stores.c cVar) throws IOException {
        str.getClass();
        cVar.getClass();
        File fileD = v.D(this, str, 2);
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileD, cVar == com.microsoft.clarity.stores.c.APPEND), kotlin.text.a.a);
        try {
            outputStreamWriter.write(str2);
            outputStreamWriter.close();
            return fileD.length();
        } finally {
        }
    }

    public void f(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            i(this.a, str, objArr);
        }
    }

    public void g(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", i(this.a, str, objArr), remoteException);
        }
    }

    public void h(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            i(this.a, str, objArr);
        }
    }

    public k(String str) {
        this.a = g1.p("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat(str);
    }
}
