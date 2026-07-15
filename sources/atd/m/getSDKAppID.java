package atd.m;

import android.app.Application;
import android.util.DisplayMetrics;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class getSDKAppID extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int getDeviceData = 1;
    private static int getSDKTransactionID;
    private final Application getSDKReferenceNumber;

    public getSDKAppID(Application application) {
        application.getClass();
        this.getSDKReferenceNumber = application;
    }

    public final DisplayMetrics getSDKAppID() {
        int i = getSDKTransactionID;
        int i2 = i ^ 119;
        int i3 = ((i & 119) | i2) << 1;
        int i4 = -i2;
        int i5 = ((i3 | i4) << 1) - (i3 ^ i4);
        getDeviceData = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i6 = i5 % 2;
        DisplayMetrics displayMetrics = this.getSDKReferenceNumber.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        if (i6 == 0) {
            throw null;
        }
        int i7 = getSDKTransactionID;
        getDeviceData = (((i7 | 75) << 1) - (i7 ^ 75)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return displayMetrics;
    }
}
