package com.amazon.aps.ads;

import android.util.Log;
import com.amazon.aps.ads.model.ApsLogLevel;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class ApsLog {
    private static String DEFAULT_TAG = "APSAndroidShared";
    static boolean isLoggable;
    private static ApsLogLevel logLevel = ApsLogLevel.Warn;

    static {
        initIsLoggable();
    }

    private ApsLog() {
    }

    public static void d(String str, String str2) {
        isOkToLog(ApsLogLevel.Debug);
    }

    public static void e(String str, String str2) {
        if (isOkToLog(ApsLogLevel.Error)) {
            Log.e(str, str2);
        }
    }

    public static ApsLogLevel getLogLevel() {
        return logLevel;
    }

    public static void i(String str, String str2) {
        isOkToLog(ApsLogLevel.Info);
    }

    public static void initIsLoggable() {
        try {
            isLoggable = Log.isLoggable("test", 7);
        } catch (Throwable unused) {
            isLoggable = false;
        }
    }

    public static boolean isOkToLog(ApsLogLevel apsLogLevel) {
        return isLoggable && (logLevel.intValue() <= apsLogLevel.intValue() && logLevel != ApsLogLevel.Off);
    }

    public static void setLogLevel(ApsLogLevel apsLogLevel) {
        logLevel = apsLogLevel;
    }

    public static void d(String str) {
        d(DEFAULT_TAG, str);
    }

    public static void i(String str) {
        i(DEFAULT_TAG, str);
    }

    public static void e(String str) {
        e(DEFAULT_TAG, str);
    }
}
