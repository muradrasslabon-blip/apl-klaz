package atd.b;

import androidx.room.coroutines.f;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class getDeviceData<T> implements atd.i.getDeviceData {
    private static int getSDKAppID = 1;
    private static int getSDKTransactionID;
    private String AuthenticationRequestParameters;
    private T getDeviceData;

    public getDeviceData(String str, T t) {
        this.AuthenticationRequestParameters = str;
        this.getDeviceData = t;
    }

    public static /* synthetic */ Object getDeviceData(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = (~i4) | i7;
        int i9 = ~i8;
        int i10 = (~(i7 | i5)) | i9;
        int i11 = (~(i7 | (~i5) | i4)) | (~(i8 | i5)) | (~(i2 | i5 | i4));
        int i12 = (~(i4 | i2)) | i5 | i9;
        int i13 = ((-1222115328) * i6) + (1616379904 * i3) + (1256718336 * i) + (168349733 * i12) + ((-168349733) * i11) + (i10 * (-168349733)) + (1088368604 * i5) + ((1425068070 * i2) - 1475346432);
        int iC = f.c(i6, -1076018391, (5090439 * i3) + i2 + i5 + i);
        return f.e(iC, -1125187584, (i6 * 741505039) + ((i3 * 1582232257) + ((i * (-1092730761)) + ((i12 * 307) + ((i11 * (-307)) + ((i10 * (-307)) + ((i5 * (-1092731068)) + ((i2 * (-1092730454)) + 799718796))))))), -410583040, (1028194304 * iC) + i13) != 1 ? getDeviceData(objArr) : AuthenticationRequestParameters(objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // atd.i.getDeviceData
    public JSONObject AuthenticationRequestParameters() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int iAuthenticationRequestParameters = atd.ah.getSDKAppID.AuthenticationRequestParameters();
        if (getSDKReferenceNumber(getDeviceData(atd.ah.getSDKAppID.AuthenticationRequestParameters(), -1632602498, atd.ah.getSDKAppID.AuthenticationRequestParameters(), iAuthenticationRequestParameters, 1632602498, atd.ah.getSDKAppID.AuthenticationRequestParameters(), new Object[]{this}))) {
            int i = getSDKTransactionID + 19;
            getSDKAppID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
            if (i % 2 == 0) {
                int iAuthenticationRequestParameters2 = atd.ah.getSDKAppID.AuthenticationRequestParameters();
                String str = (String) getDeviceData(atd.ah.getSDKAppID.AuthenticationRequestParameters(), 754367138, atd.ah.getSDKAppID.AuthenticationRequestParameters(), iAuthenticationRequestParameters2, -754367137, atd.ah.getSDKAppID.AuthenticationRequestParameters(), new Object[]{this});
                int iAuthenticationRequestParameters3 = atd.ah.getSDKAppID.AuthenticationRequestParameters();
                jSONObject.put(str, getDeviceData(atd.ah.getSDKAppID.AuthenticationRequestParameters(), -1632602498, atd.ah.getSDKAppID.AuthenticationRequestParameters(), iAuthenticationRequestParameters3, 1632602498, atd.ah.getSDKAppID.AuthenticationRequestParameters(), new Object[]{this}));
                throw null;
            }
            int iAuthenticationRequestParameters4 = atd.ah.getSDKAppID.AuthenticationRequestParameters();
            String str2 = (String) getDeviceData(atd.ah.getSDKAppID.AuthenticationRequestParameters(), 754367138, atd.ah.getSDKAppID.AuthenticationRequestParameters(), iAuthenticationRequestParameters4, -754367137, atd.ah.getSDKAppID.AuthenticationRequestParameters(), new Object[]{this});
            int iAuthenticationRequestParameters5 = atd.ah.getSDKAppID.AuthenticationRequestParameters();
            jSONObject.put(str2, getDeviceData(atd.ah.getSDKAppID.AuthenticationRequestParameters(), -1632602498, atd.ah.getSDKAppID.AuthenticationRequestParameters(), iAuthenticationRequestParameters5, 1632602498, atd.ah.getSDKAppID.AuthenticationRequestParameters(), new Object[]{this}));
            getSDKTransactionID = (getSDKAppID + 51) % UserVerificationMethods.USER_VERIFY_PATTERN;
        }
        int i2 = getSDKTransactionID;
        int i3 = i2 & 33;
        int i4 = -(-((i2 ^ 33) | i3));
        int i5 = (i3 ^ i4) + ((i4 & i3) << 1);
        getSDKAppID = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return jSONObject;
    }

    public final T getSDKAppID() {
        int iAuthenticationRequestParameters = atd.ah.getSDKAppID.AuthenticationRequestParameters();
        return (T) getDeviceData(atd.ah.getSDKAppID.AuthenticationRequestParameters(), -1632602498, atd.ah.getSDKAppID.AuthenticationRequestParameters(), iAuthenticationRequestParameters, 1632602498, atd.ah.getSDKAppID.AuthenticationRequestParameters(), new Object[]{this});
    }

    public final String getSDKReferenceNumber() {
        int iAuthenticationRequestParameters = atd.ah.getSDKAppID.AuthenticationRequestParameters();
        return (String) getDeviceData(atd.ah.getSDKAppID.AuthenticationRequestParameters(), 754367138, atd.ah.getSDKAppID.AuthenticationRequestParameters(), iAuthenticationRequestParameters, -754367137, atd.ah.getSDKAppID.AuthenticationRequestParameters(), new Object[]{this});
    }

    public abstract boolean getSDKReferenceNumber(T t);

    public void getSDKTransactionID() {
        int i = (getSDKAppID + 47) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKTransactionID = i;
        this.AuthenticationRequestParameters = null;
        this.getDeviceData = null;
        int i2 = ((((i ^ FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) | (i & FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD)) << 1) - (~(-(((~i) & FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD) | (i & (-110)))))) - 1;
        getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object getDeviceData(Object[] objArr) {
        getDeviceData getdevicedata = (getDeviceData) objArr[0];
        int i = getSDKTransactionID;
        int i2 = i | 45;
        int i3 = ((i2 << 1) - ((~(i & 45)) & i2)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        getSDKAppID = i3;
        T t = getdevicedata.getDeviceData;
        int i4 = i3 & 11;
        int i5 = (((~i4) & (i3 | 11)) - (~(i4 << 1))) - 1;
        getSDKTransactionID = i5 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i5 % 2 == 0) {
            return t;
        }
        throw null;
    }

    private static /* synthetic */ Object AuthenticationRequestParameters(Object[] objArr) {
        getDeviceData getdevicedata = (getDeviceData) objArr[0];
        int i = getSDKAppID;
        int i2 = i + 75;
        getSDKTransactionID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i3 = i2 % 2;
        String str = getdevicedata.AuthenticationRequestParameters;
        if (i3 != 0) {
            throw null;
        }
        int i4 = i ^ FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
        int i5 = i & FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS;
        int i6 = (i4 | i5) << 1;
        int i7 = -((i | FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS) & (~i5));
        getSDKTransactionID = ((i6 ^ i7) + ((i7 & i6) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return str;
    }
}
