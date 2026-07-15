package com.braze.support;

import android.util.Log;
import androidx.compose.foundation.h2;
import androidx.transition.l0;
import com.braze.storage.f4;
import com.braze.storage.g4;
import io.ktor.http.g0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class BrazeLogger {
    private static boolean hasLogLevelBeenSetForAppRun;
    private static boolean isSystemPropLogLevelSet;
    private static kotlin.jvm.functions.n onLoggedCallback;
    private static kotlin.jvm.functions.o sdkDebuggerCallback;
    public static final BrazeLogger INSTANCE = new BrazeLogger();
    private static int logLevel = 4;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Priority {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ Priority[] $VALUES;
        private final int logLevel;
        public static final Priority D = new Priority("D", 0, 3);
        public static final Priority I = new Priority("I", 1, 4);
        public static final Priority E = new Priority("E", 2, 6);
        public static final Priority V = new Priority("V", 3, 2);
        public static final Priority W = new Priority("W", 4, 5);

        private static final /* synthetic */ Priority[] $values() {
            return new Priority[]{D, I, E, V, W};
        }

        static {
            Priority[] priorityArr$values = $values();
            $VALUES = priorityArr$values;
            $ENTRIES = g0.d(priorityArr$values);
        }

        private Priority(String str, int i, int i2) {
            this.logLevel = i2;
        }

        public static Priority valueOf(String str) {
            return (Priority) Enum.valueOf(Priority.class, str);
        }

        public static Priority[] values() {
            return (Priority[]) $VALUES.clone();
        }

        public final int getLogLevel() {
            return this.logLevel;
        }
    }

    private BrazeLogger() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _set_logLevel_$lambda$0(int i) {
        return androidx.appcompat.app.s.l(i, "Log level already set via system property. BrazeLogger.setLogLevel() ignored for level: ");
    }

    public static /* synthetic */ void brazelog$default(BrazeLogger brazeLogger, Object obj, Priority priority, Throwable th, boolean z, Function0 function0, int i, Object obj2) {
        if ((i & 1) != 0) {
            priority = Priority.D;
        }
        Priority priority2 = priority;
        if ((i & 2) != 0) {
            th = null;
        }
        Throwable th2 = th;
        if ((i & 4) != 0) {
            z = false;
        }
        brazeLogger.brazelog(obj, priority2, th2, z, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String brazelog$lambda$7(Function0 function0) {
        return INSTANCE.toStringSafe(function0);
    }

    public static final void checkForSystemLogLevelProperty(boolean z) {
        String strA = x.a("log.tag.BRAZE");
        if ("verbose".equalsIgnoreCase(kotlin.text.x.o0(x.a("log.tag.APPBOY")).toString()) || "verbose".equalsIgnoreCase(kotlin.text.x.o0(strA).toString())) {
            setLogLevel(2);
            isSystemPropLogLevelSet = true;
            BrazeLogger brazeLogger = INSTANCE;
            brazelog$default(brazeLogger, (Object) brazeLogger, Priority.I, (Throwable) null, false, (Function0) new g4(27), 6, (Object) null);
        }
    }

    public static /* synthetic */ void checkForSystemLogLevelProperty$default(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        checkForSystemLogLevelProperty(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String checkForSystemLogLevelProperty$lambda$1() {
        return "BrazeLogger log level set to VERBOSE via device system property for BRAZE/APPBOY. Note that subsequent calls to BrazeLogger.setLogLevel() will have no effect.";
    }

    public static final void e(String str, String str2, Throwable th) {
        str.getClass();
        str2.getClass();
        th.getClass();
        brazelog$default(INSTANCE, str, Priority.D, th, false, (Function0) new f4(str2, 13), 8, (Object) null);
    }

    public static final String getBrazeLogTag(Class<?> cls) {
        cls.getClass();
        String name = cls.getName();
        int length = name.length();
        if (length > 65) {
            name = name.substring(length - 65);
        }
        return "Braze v41.1.1 .".concat(name);
    }

    public static final void setInitialLogLevelFromConfiguration(int i) {
        if (hasLogLevelBeenSetForAppRun) {
            return;
        }
        setLogLevel(i);
    }

    public static final void setLogLevel(int i) {
        if (isSystemPropLogLevelSet) {
            BrazeLogger brazeLogger = INSTANCE;
            brazelog$default(brazeLogger, (Object) brazeLogger, Priority.W, (Throwable) null, false, (Function0) new h2(i, 13), 6, (Object) null);
        } else {
            hasLogLevelBeenSetForAppRun = true;
            logLevel = i;
        }
    }

    private final String toStringSafe(Function0 function0) {
        try {
            return String.valueOf(function0.invoke());
        } catch (Exception unused) {
            return "";
        }
    }

    public static final void w(String str, String str2, Throwable th) {
        str.getClass();
        str2.getClass();
        brazelog$default(INSTANCE, str, Priority.W, th, false, (Function0) new f4(str2, 12), 8, (Object) null);
    }

    public static /* synthetic */ void w$default(String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        w(str, str2, th);
    }

    public final String brazeLogTag(Object obj) {
        obj.getClass();
        String name = obj.getClass().getName();
        String strK0 = kotlin.text.x.k0(name, '$');
        String strI0 = kotlin.text.x.i0('.', strK0, strK0);
        return strI0.length() == 0 ? getBrazeLogTag(name) : getBrazeLogTag(strI0);
    }

    public final void brazelog(String str, Priority priority, Throwable th, boolean z, Function0 function0) {
        kotlin.jvm.functions.o oVar;
        str.getClass();
        priority.getClass();
        function0.getClass();
        kotlin.r rVar = new kotlin.r(new androidx.camera.camera2.pipe.core.n(7, function0));
        kotlin.jvm.functions.n nVar = onLoggedCallback;
        if (nVar != null) {
            nVar.invoke(priority, rVar.getValue(), th);
        }
        if (!z && (oVar = sdkDebuggerCallback) != null) {
            oVar.invoke(str, priority, rVar.getValue(), th);
        }
        if (logLevel <= priority.getLogLevel()) {
            int i = b.a[priority.ordinal()];
            if (i == 1) {
                if (th == null) {
                    return;
                } else {
                    return;
                }
            }
            if (i == 2) {
                if (th == null) {
                    return;
                } else {
                    return;
                }
            }
            if (i == 3) {
                if (th == null) {
                    Log.w(str, (String) rVar.getValue());
                    return;
                } else {
                    Log.e(str, (String) rVar.getValue(), th);
                    return;
                }
            }
            if (i == 4) {
                if (th == null) {
                    Log.w(str, (String) rVar.getValue());
                    return;
                } else {
                    Log.w(str, (String) rVar.getValue(), th);
                    return;
                }
            }
            if (i != 5) {
                l0.r();
            } else if (th == null) {
            }
        }
    }

    public final void setSdkDebuggerCallback$android_sdk_base_release(kotlin.jvm.functions.o oVar) {
        sdkDebuggerCallback = oVar;
    }

    public static /* synthetic */ void brazelog$default(BrazeLogger brazeLogger, String str, Priority priority, Throwable th, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            priority = Priority.D;
        }
        Priority priority2 = priority;
        if ((i & 4) != 0) {
            th = null;
        }
        Throwable th2 = th;
        if ((i & 8) != 0) {
            z = false;
        }
        brazeLogger.brazelog(str, priority2, th2, z, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e$lambda$6(String str) {
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String w$lambda$5(String str) {
        return str;
    }

    public static final void w(String str, String str2) {
        str.getClass();
        str2.getClass();
        w$default(str, str2, null, 4, null);
    }

    public final String getBrazeLogTag(String str) {
        str.getClass();
        return "Braze v41.1.1 .".concat(str);
    }

    public final void brazelog(Object obj, Priority priority, Throwable th, boolean z, Function0 function0) {
        obj.getClass();
        priority.getClass();
        function0.getClass();
        if (logLevel <= priority.getLogLevel() || sdkDebuggerCallback != null) {
            brazelog(brazeLogTag(obj), priority, th, z, function0);
        }
    }
}
