package com.amazon.aps.shared.util;

import com.amazon.aps.ads.ApsLog;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public class APSSharedUtil {
    public static final String EMPTY_STRING = "";
    public static final String TRUNCATE_SEPARATOR = "...";

    public static void checkNullAndThrowException(Object... objArr) {
        if (isNull(objArr)) {
            com.google.gson.internal.b.n("Invalid parameters passed");
        }
    }

    public static boolean isClassExistInPackage(String str) {
        try {
            Class.forName(str);
            ApsLog.d("Class name " + str + " is found");
            return true;
        } catch (Throwable unused) {
            ApsLog.d("Class name " + str + " is not found");
            return false;
        }
    }

    public static boolean isNull(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return true;
        }
        for (Object obj : objArr) {
            if (obj == null) {
                return true;
            }
            if ((obj instanceof String) && ((String) obj).trim().length() == 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.equals("");
    }
}
