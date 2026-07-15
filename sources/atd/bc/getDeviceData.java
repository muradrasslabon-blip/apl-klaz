package atd.bc;

import androidx.room.coroutines.f;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getDeviceData {
    public static int AuthenticationRequestParameters = 0;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 1;
    public static int getSDKReferenceNumber;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        r2 = r1.length();
        atd.bc.getDeviceData.getSDKAppID = (atd.bc.getDeviceData.getDeviceData + 9) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        if (r0 >= r2) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        r3 = atd.bc.getDeviceData.getSDKAppID;
        atd.bc.getDeviceData.getDeviceData = androidx.room.coroutines.f.d((r3 & (-92)) | ((~r3) & 91), ~((r3 & 91) << 1), 1, com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN);
        r3 = r1.get(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005f, code lost:
    
        if (r3 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
    
        r8 = atd.bc.getDeviceData.getSDKAppID;
        r9 = r8 & 1;
        r8 = -(-((r8 ^ 1) | r9));
        atd.bc.getDeviceData.getDeviceData = ((r9 & r8) + (r8 | r9)) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
        r14 = atd.ak.getDeviceData.getDeviceData();
        r12 = atd.ak.getDeviceData.getDeviceData();
        getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), r12, atd.ak.getDeviceData.getDeviceData(), r14, -504907962, new java.lang.Object[]{r3}, 504907962);
        r3 = atd.bc.getDeviceData.getSDKAppID;
        r8 = ((r3 & (-20)) | ((~r3) & 19)) + ((r3 & 19) << 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0097, code lost:
    
        atd.bc.getDeviceData.getDeviceData = r8 % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x009b, code lost:
    
        r3 = atd.bc.getDeviceData.getSDKAppID;
        r8 = ((r3 | 19) << 1) - (((~r3) & 19) | (r3 & (-20)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a7, code lost:
    
        r1.put(r0, (java.lang.Object) null);
        r0 = ((r0 & 1) << 1) + ((r0 & (-2)) | ((~r0) & 1));
        r3 = atd.bc.getDeviceData.getDeviceData;
        atd.bc.getDeviceData.getSDKAppID = androidx.room.coroutines.f.d(r3 & com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD, ~(-(-(r3 | com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD))), 1, com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c3, code lost:
    
        r0 = atd.bc.getDeviceData.getSDKAppID;
        r1 = r0 & 117;
        r0 = -(-(r0 | 117));
        atd.bc.getDeviceData.getDeviceData = ((r1 & r0) + (r0 | r1)) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00d2, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001e, code lost:
    
        if (r1 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0021, code lost:
    
        if (r1 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
    
        r1 = r3 & 61;
        r0 = (((r3 ^ 61) | r1) << 1) - ((~r1) & (r3 | 61));
        atd.bc.getDeviceData.getDeviceData = r0 % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
        if ((r0 % 2) != 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object AuthenticationRequestParameters(java.lang.Object[] r18) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.getDeviceData.AuthenticationRequestParameters(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
    
        r0 = new java.util.LinkedHashSet();
        r1 = r14.keys();
        r1.getClass();
        atd.bc.getDeviceData.getSDKAppID = (atd.bc.getDeviceData.getDeviceData + com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        if (r1.hasNext() == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
    
        r4 = atd.bc.getDeviceData.getSDKAppID;
        atd.bc.getDeviceData.getDeviceData = ((-2) - ((((r4 | 16) << 1) - (r4 ^ 16)) ^ (-1))) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
        r4 = r1.next();
        r4.getClass();
        r0.add(r4);
        atd.ak.getDeviceData.getDeviceData();
        atd.ak.getDeviceData.getDeviceData();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        r1 = r0.iterator();
        r4 = atd.bc.getDeviceData.getDeviceData;
        r6 = r4 & com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
        r4 = (r4 | com.google.ads.mediation.facebook.FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) & (~r6);
        r6 = r6 << 1;
        atd.bc.getDeviceData.getSDKAppID = ((r4 ^ r6) + ((r4 & r6) << 1)) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0095, code lost:
    
        if (r1.hasNext() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0097, code lost:
    
        r4 = atd.bc.getDeviceData.getSDKAppID;
        r6 = r4 ^ 67;
        r4 = -(-((r4 & 67) << 1));
        r7 = (r6 & r4) + (r4 | r6);
        atd.bc.getDeviceData.getDeviceData = r7 % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00aa, code lost:
    
        if ((r7 % 2) != 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ac, code lost:
    
        r4 = (java.lang.String) r1.next();
        r6 = r14.get(r4);
        r6.getClass();
        r10 = atd.ak.getDeviceData.getDeviceData();
        r8 = atd.ak.getDeviceData.getDeviceData();
        getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), r8, atd.ak.getDeviceData.getDeviceData(), r10, -504907962, new java.lang.Object[]{r6}, 504907962);
        r14.remove(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00da, code lost:
    
        r0 = (java.lang.String) r1.next();
        r1 = r14.get(r0);
        r1.getClass();
        r6 = atd.ak.getDeviceData.getDeviceData();
        r4 = atd.ak.getDeviceData.getDeviceData();
        getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), r4, atd.ak.getDeviceData.getDeviceData(), r6, -504907962, new java.lang.Object[]{r1}, 504907962);
        r14.remove(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0107, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0108, code lost:
    
        r0.clear();
        r14 = atd.bc.getDeviceData.getDeviceData;
        r0 = r14 & 113;
        atd.bc.getDeviceData.getSDKAppID = androidx.room.coroutines.f.d((r14 | 113) & (~r0), ~(-(-(r0 << 1))), 1, com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x011d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0022, code lost:
    
        if (r14 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0025, code lost:
    
        if (r14 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        r14 = r1 & 17;
        r0 = (~r14) & (r1 | 17);
        r14 = -(-(r14 << 1));
        r1 = ((r0 | r14) << 1) - (r14 ^ r0);
        atd.bc.getDeviceData.getDeviceData = r1 % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003b, code lost:
    
        if ((r1 % 2) != 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object getSDKAppID(java.lang.Object[] r14) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.bc.getDeviceData.getSDKAppID(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object getSDKTransactionID(Object[] objArr) {
        Object obj = objArr[0];
        int i = (getSDKAppID + 83) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getDeviceData = i;
        if (!(obj instanceof JSONObject)) {
            if (obj instanceof JSONArray) {
                getSDKAppID = ((-2) - ((i + 116) ^ (-1))) % UserVerificationMethods.USER_VERIFY_PATTERN;
                int deviceData = atd.ak.getDeviceData.getDeviceData();
                int deviceData2 = atd.ak.getDeviceData.getDeviceData();
                getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), deviceData2, atd.ak.getDeviceData.getDeviceData(), deviceData, -1662235184, new Object[]{(JSONArray) obj}, 1662235186);
                int i2 = getDeviceData;
                int i3 = i2 | 81;
                int i4 = i3 << 1;
                int i5 = -((~(i2 & 81)) & i3);
                getSDKAppID = ((i4 & i5) + (i5 | i4)) % UserVerificationMethods.USER_VERIFY_PATTERN;
            }
            int i6 = getDeviceData;
            int i7 = i6 & 89;
            int i8 = i7 + ((i6 ^ 89) | i7);
            getSDKAppID = i8 % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i8 % 2 != 0) {
                return null;
            }
            throw null;
        }
        int i9 = (i ^ 53) + ((i & 53) << 1);
        getSDKAppID = i9 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i9 % 2 == 0) {
            int deviceData3 = atd.ak.getDeviceData.getDeviceData();
            int deviceData4 = atd.ak.getDeviceData.getDeviceData();
            getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), deviceData4, atd.ak.getDeviceData.getDeviceData(), deviceData3, -1676234569, new Object[]{(JSONObject) obj}, 1676234570);
            int i10 = 7 / 0;
        } else {
            int deviceData5 = atd.ak.getDeviceData.getDeviceData();
            int deviceData6 = atd.ak.getDeviceData.getDeviceData();
            getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), deviceData6, atd.ak.getDeviceData.getDeviceData(), deviceData5, -1676234569, new Object[]{(JSONObject) obj}, 1676234570);
        }
        int i11 = getSDKAppID;
        int i12 = i11 & 49;
        int i13 = (i11 | 49) & (~i12);
        int i14 = -(-(i12 << 1));
        getDeviceData = ((i13 & i14) + (i13 | i14)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return null;
    }

    public static /* synthetic */ Object getSDKTransactionID(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = i7 | i5;
        int i11 = (~i10) | i9;
        int i12 = ~i5;
        int i13 = (~(i4 | i10)) | (~(i12 | i6)) | (~(i8 | i12));
        int i14 = (1912995840 * i3) + ((-1727660032) * i) + (1065222144 * i2) + ((-1616703077) * i9) + (i13 * (-1616703077)) + ((-1061561142) * i11) + ((-1613042074) * i5) + ((-551480932) * i6) + 431816704;
        int iC = f.c(i3, 461141949, ((-1017789379) * i) + i6 + i5 + i2);
        int i15 = i2 * (-1063000885);
        int i16 = i * (-90181537);
        int i17 = i3 * (-1548859681);
        int iE = f.e(iC, 816250880, i17 + i16 + i15 + (i9 * 489) + (i13 * 489) + (i11 * (-978)) + (i5 * (-1063001374)) + ((i6 * (-1063000396)) - 360994079), 1493368832, ((-1005256704) * iC) + i14);
        return iE != 1 ? iE != 2 ? getSDKTransactionID(objArr) : AuthenticationRequestParameters(objArr) : getSDKAppID(objArr);
    }

    public static final void getSDKTransactionID(JSONObject jSONObject) {
        int deviceData = atd.ak.getDeviceData.getDeviceData();
        int deviceData2 = atd.ak.getDeviceData.getDeviceData();
        getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), deviceData2, atd.ak.getDeviceData.getDeviceData(), deviceData, -1676234569, new Object[]{jSONObject}, 1676234570);
    }

    private static final void AuthenticationRequestParameters(Object obj) {
        int deviceData = atd.ak.getDeviceData.getDeviceData();
        int deviceData2 = atd.ak.getDeviceData.getDeviceData();
        getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), deviceData2, atd.ak.getDeviceData.getDeviceData(), deviceData, -504907962, new Object[]{obj}, 504907962);
    }

    private static void AuthenticationRequestParameters(JSONArray jSONArray) {
        int deviceData = atd.ak.getDeviceData.getDeviceData();
        int deviceData2 = atd.ak.getDeviceData.getDeviceData();
        getSDKTransactionID(atd.ak.getDeviceData.getDeviceData(), deviceData2, atd.ak.getDeviceData.getDeviceData(), deviceData, -1662235184, new Object[]{jSONArray}, 1662235186);
    }

    public static int getSDKAppID() {
        int i = getSDKReferenceNumber;
        int i2 = i % 6031423;
        getSDKReferenceNumber = i + 1;
        if (i2 != 0) {
            return AuthenticationRequestParameters;
        }
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        AuthenticationRequestParameters = iFreeMemory;
        return iFreeMemory;
    }
}
