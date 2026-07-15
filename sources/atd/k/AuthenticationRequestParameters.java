package atd.k;

import android.app.Application;
import androidx.room.coroutines.f;
import atd.p.getSDKEphemeralPublicKey;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Locale;
import kotlin.c;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters implements getSDKReferenceNumber {
    private static int getDeviceData = 0;
    private static int getSDKTransactionID = 1;
    private final Application getSDKReferenceNumber;

    public AuthenticationRequestParameters(Application application) {
        application.getClass();
        this.getSDKReferenceNumber = application;
    }

    private static /* synthetic */ Object getDeviceData(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i = getDeviceData;
        int i2 = ((i ^ 64) + ((i & 64) << 1)) - 1;
        getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i3 = i2 % 2;
        Locale locale = authenticationRequestParameters.getSDKReferenceNumber.getResources().getConfiguration().locale;
        locale.getClass();
        if (i3 == 0) {
            throw null;
        }
        int i4 = getSDKTransactionID;
        int i5 = (i4 ^ 80) + ((i4 & 80) << 1);
        getDeviceData = ((i5 ^ (-1)) + (i5 << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return locale;
    }

    private static /* synthetic */ Object getSDKAppID(Object[] objArr) {
        AuthenticationRequestParameters authenticationRequestParameters = (AuthenticationRequestParameters) objArr[0];
        int i = getSDKTransactionID + 61;
        getDeviceData = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        Locale locale = authenticationRequestParameters.getSDKReferenceNumber.getResources().getConfiguration().getLocales().get(0);
        locale.getClass();
        int i3 = getSDKTransactionID;
        int i4 = ((i3 | 105) << 1) - (i3 ^ 105);
        getDeviceData = i4 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i4 % 2 == 0) {
            return locale;
        }
        throw null;
    }

    public static /* synthetic */ Object getSDKReferenceNumber(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i2);
        int i11 = ~i2;
        int i12 = i11 | i4;
        int i13 = ~(i5 | i12);
        int i14 = i9 | i10 | i13;
        int i15 = i13 | (~(i7 | i11 | i8));
        int i16 = (~i12) | i10;
        int i17 = (833617920 * i) + (1316749312 * i3) + ((-377225216) * i6) + ((-1410634874) * i16) + (1473697548 * i15) + ((-1473697548) * i14) + (1033409659 * i2) + ((-1787860089) * i4) + 959184896;
        int iC = f.c(i, -1595597844, ((-573665793) * i3) + i4 + i2 + i6);
        return f.e(iC, 1827733504, (i * (-1943733020)) + ((i3 * 1405922725) + ((i6 * 2143800411) + ((i16 * 162) + ((i15 * 324) + ((i14 * (-324)) + ((i2 * 2143800249) + ((i4 * 2143800573) + (-1595758)))))))), -911933440, (497221632 * iC) + i17) != 1 ? getDeviceData(objArr) : getSDKAppID(objArr);
    }

    @Override // atd.k.getSDKReferenceNumber
    @c
    public final Locale getSDKAppID() {
        int iAuthenticationRequestParameters = getSDKEphemeralPublicKey.getSDKReferenceNumber.AuthenticationRequestParameters();
        int iAuthenticationRequestParameters2 = getSDKEphemeralPublicKey.getSDKReferenceNumber.AuthenticationRequestParameters();
        int iAuthenticationRequestParameters3 = getSDKEphemeralPublicKey.getSDKReferenceNumber.AuthenticationRequestParameters();
        return (Locale) getSDKReferenceNumber(getSDKEphemeralPublicKey.getSDKReferenceNumber.AuthenticationRequestParameters(), -853205831, new Object[]{this}, iAuthenticationRequestParameters3, 853205831, iAuthenticationRequestParameters, iAuthenticationRequestParameters2);
    }

    @Override // atd.k.getSDKReferenceNumber
    public final Locale getDeviceData() {
        int iAuthenticationRequestParameters = getSDKEphemeralPublicKey.getSDKReferenceNumber.AuthenticationRequestParameters();
        int iAuthenticationRequestParameters2 = getSDKEphemeralPublicKey.getSDKReferenceNumber.AuthenticationRequestParameters();
        int iAuthenticationRequestParameters3 = getSDKEphemeralPublicKey.getSDKReferenceNumber.AuthenticationRequestParameters();
        return (Locale) getSDKReferenceNumber(getSDKEphemeralPublicKey.getSDKReferenceNumber.AuthenticationRequestParameters(), 1012469691, new Object[]{this}, iAuthenticationRequestParameters3, -1012469690, iAuthenticationRequestParameters, iAuthenticationRequestParameters2);
    }
}
