package org.prebid.mobile.rendering.utils.helpers;

import android.content.pm.PackageManager;
import android.text.TextUtils;
import org.prebid.mobile.rendering.sdk.ManagersResolver;
import org.prebid.mobile.rendering.sdk.deviceData.managers.DeviceInfoImpl;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MraidUtils {
    public static boolean a(String str) {
        PackageManager packageManager;
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            switch (str) {
                case "inlineVideo":
                case "calendar":
                    return true;
                case "sms":
                case "tel":
                    DeviceInfoImpl deviceInfoImpl = ManagersResolver.a().a;
                    if (deviceInfoImpl.c == null || (packageManager = deviceInfoImpl.e) == null) {
                        return false;
                    }
                    return packageManager.hasSystemFeature("android.hardware.telephony");
                case "storePicture":
                    ManagersResolver.a().a.getClass();
                    return true;
                case "location":
                    return ManagersResolver.a().a.e.hasSystemFeature("android.hardware.location.gps");
            }
        }
        return false;
    }
}
