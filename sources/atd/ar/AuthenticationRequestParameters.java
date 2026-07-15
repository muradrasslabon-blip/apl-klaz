package atd.ar;

import android.content.Context;
import com.adyen.threeds2.Warning;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AuthenticationRequestParameters {
    private static int AuthenticationRequestParameters = 1;
    private static int getSDKAppID;

    public abstract Warning AuthenticationRequestParameters();

    public abstract boolean AuthenticationRequestParameters(Context context);

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        r2 = atd.ar.AuthenticationRequestParameters.getSDKAppID + 11;
        atd.ar.AuthenticationRequestParameters.AuthenticationRequestParameters = r2 % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0047, code lost:
    
        if ((r2 % 2) == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
    
        if (AuthenticationRequestParameters(r3) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        if (AuthenticationRequestParameters(r3) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        r2 = AuthenticationRequestParameters();
        r3 = atd.ar.AuthenticationRequestParameters.getSDKAppID;
        r0 = r3 & 7;
        atd.ar.AuthenticationRequestParameters.AuthenticationRequestParameters = (((r3 | 7) & (~r0)) + (r0 << 1)) % com.google.android.gms.fido.fido2.api.common.UserVerificationMethods.USER_VERIFY_PATTERN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.adyen.threeds2.Warning getSDKTransactionID(android.content.Context r3) {
        /*
            r2 = this;
            int r0 = atd.ar.AuthenticationRequestParameters.getSDKAppID
            r1 = r0 | 33
            int r1 = r1 << 1
            r0 = r0 ^ 33
            int r1 = r1 - r0
            int r0 = r1 % 128
            atd.ar.AuthenticationRequestParameters.AuthenticationRequestParameters = r0
            int r1 = r1 % 2
            if (r1 != 0) goto L1f
            r3.getClass()
            boolean r3 = r2.AuthenticationRequestParameters(r3)
            r0 = 38
            int r0 = r0 / 0
            if (r3 == 0) goto L3c
            goto L28
        L1f:
            r3.getClass()
            boolean r3 = r2.AuthenticationRequestParameters(r3)
            if (r3 == 0) goto L3c
        L28:
            com.adyen.threeds2.Warning r2 = r2.AuthenticationRequestParameters()
            int r3 = atd.ar.AuthenticationRequestParameters.getSDKAppID
            r0 = r3 & 7
            int r1 = ~r0
            r3 = r3 | 7
            r3 = r3 & r1
            int r0 = r0 << 1
            int r3 = r3 + r0
            int r3 = r3 % 128
            atd.ar.AuthenticationRequestParameters.AuthenticationRequestParameters = r3
            return r2
        L3c:
            int r2 = atd.ar.AuthenticationRequestParameters.getSDKAppID
            int r2 = r2 + 11
            int r3 = r2 % 128
            atd.ar.AuthenticationRequestParameters.AuthenticationRequestParameters = r3
            int r2 = r2 % 2
            r3 = 0
            if (r2 == 0) goto L4a
            return r3
        L4a:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: atd.ar.AuthenticationRequestParameters.getSDKTransactionID(android.content.Context):com.adyen.threeds2.Warning");
    }
}
