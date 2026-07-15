package com.adyen.threeds2.internal.deviceinfo.parameter;

import android.app.Application;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.util.concurrent.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID implements AuthenticationRequestParameters {
    private static int getSDKAppID = 0;
    private static int getSDKTransactionID = 1;
    private final Application getSDKReferenceNumber;

    public getSDKTransactionID(Application application) {
        application.getClass();
        this.getSDKReferenceNumber = application;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.AuthenticationRequestParameters
    public final boolean getSDKAppID(String str) {
        int i = getSDKAppID;
        int i2 = ((i | 93) << 1) - (i ^ 93);
        getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            str.getClass();
            g0.r(this.getSDKReferenceNumber, str);
            throw null;
        }
        str.getClass();
        if (g0.r(this.getSDKReferenceNumber, str) != 0) {
            getSDKTransactionID = (getSDKAppID + 49) % UserVerificationMethods.USER_VERIFY_PATTERN;
            return false;
        }
        int i3 = getSDKTransactionID;
        int i4 = (-2) - (((i3 & 116) + (i3 | 116)) ^ (-1));
        int i5 = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKAppID = i5;
        boolean z = i4 % 2 == 0;
        int i6 = (i5 ^ 22) + ((i5 & 22) << 1);
        getSDKTransactionID = ((i6 ^ (-1)) + (i6 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return z;
    }
}
