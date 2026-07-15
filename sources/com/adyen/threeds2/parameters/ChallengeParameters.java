package com.adyen.threeds2.parameters;

import android.content.Context;
import atd.bc.BuildConfig;
import atd.j.getDeviceData;
import kotlin.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeParameters {
    private String mAcsRefNumber;
    private String mAcsSignedContent;
    private String mAcsTransactionID;
    private String mThreeDSRequestorAppURL;
    private String mThreeDSServerTransactionID;

    @c
    public static String getEmbeddedRequestorAppURL(Context context) {
        return "adyen3ds2://" + context.getPackageName();
    }

    public final String get3DSServerTransactionID() {
        return this.mThreeDSServerTransactionID;
    }

    public final String getAcsRefNumber() {
        return this.mAcsRefNumber;
    }

    public final String getAcsSignedContent() {
        return this.mAcsSignedContent;
    }

    public final String getAcsTransactionID() {
        return this.mAcsTransactionID;
    }

    public final String getThreeDSRequestorAppURL() {
        return this.mThreeDSRequestorAppURL;
    }

    public final void set3DSServerTransactionID(String str) {
        this.mThreeDSServerTransactionID = str;
    }

    public final void setAcsRefNumber(String str) {
        this.mAcsRefNumber = str;
    }

    public final void setAcsSignedContent(String str) {
        this.mAcsSignedContent = str;
    }

    public final void setAcsTransactionID(String str) {
        this.mAcsTransactionID = str;
    }

    public final void setThreeDSRequestorAppURL(String str) {
        if (str != null && !getDeviceData.getSDKTransactionID(str)) {
            BuildConfig.getSDKReferenceNumber.getSDKAppID("ChallengeParameters", "Provided threeDSRequestorAppURL is not complete URL.");
            return;
        }
        if (!getDeviceData.getSDKAppID(str)) {
            BuildConfig.getSDKReferenceNumber.getSDKTransactionID("ChallengeParameters", "Provided threeDSRequestorAppURL is not an Android App Link. This may negatively impact your 3DS2 challenge performance. For better performance it is strongly recommended to provide threeDSRequestorAppUrl in Android App Link format.");
        }
        this.mThreeDSRequestorAppURL = str;
    }
}
