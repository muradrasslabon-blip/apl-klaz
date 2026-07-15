package atd.q;

import android.app.Application;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adyen.threeds2.internal.deviceinfo.parameter.DeviceParameterResult;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKTransactionID extends com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData {
    private static int BuildConfig = 1;
    private static int getDeviceData = 0;
    private static int getSDKAppID = 0;
    private static int getSDKReferenceNumber = 1;
    private static int getSDKTransactionID;
    private final Application AuthenticationRequestParameters;

    static {
        AuthenticationRequestParameters();
        View.MeasureSpec.getSize(0);
        ExpandableListView.getPackedPositionChild(0L);
        ViewConfiguration.getTapTimeout();
        new C0014getSDKTransactionID((byte) 0);
        int i = getSDKAppID + 29;
        BuildConfig = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public getSDKTransactionID(Application application) {
        application.getClass();
        this.AuthenticationRequestParameters = application;
    }

    public static void AuthenticationRequestParameters() {
        getDeviceData = 711855196;
    }

    private int getSDKTransactionID() {
        getSDKReferenceNumber = (getSDKTransactionID + FacebookMediationAdapter.ERROR_NULL_CONTEXT) % UserVerificationMethods.USER_VERIFY_PATTERN;
        int iM37constructorimpl = DeviceParameterResult.Success.IntValue.m37constructorimpl(this.AuthenticationRequestParameters.getPackageManager().getSystemAvailableFeatures().length);
        getSDKReferenceNumber = (getSDKTransactionID + FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return iM37constructorimpl;
    }

    @Override // com.adyen.threeds2.internal.deviceinfo.parameter.getDeviceData
    public final /* synthetic */ DeviceParameterResult getSDKReferenceNumber() {
        int i = getSDKReferenceNumber + 51;
        getSDKTransactionID = i % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i2 = i % 2;
        int sDKTransactionID = getSDKTransactionID();
        if (i2 != 0) {
            DeviceParameterResult.Success.IntValue.m36boximpl(sDKTransactionID);
            throw null;
        }
        DeviceParameterResult.Success.IntValue intValueM36boximpl = DeviceParameterResult.Success.IntValue.m36boximpl(sDKTransactionID);
        int i3 = getSDKReferenceNumber + 113;
        getSDKTransactionID = i3 % UserVerificationMethods.USER_VERIFY_PATTERN;
        if (i3 % 2 != 0) {
            int i4 = 97 / 0;
        }
        return intValueM36boximpl;
    }

    /* JADX INFO: renamed from: atd.q.getSDKTransactionID$getSDKTransactionID, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class C0014getSDKTransactionID {
        public static int AuthenticationRequestParameters;
        public static int getDeviceData;

        private C0014getSDKTransactionID() {
        }

        public static int getDeviceData() {
            int i = getDeviceData;
            int i2 = i % 7701263;
            getDeviceData = i + 1;
            if (i2 != 0) {
                return AuthenticationRequestParameters;
            }
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            AuthenticationRequestParameters = iElapsedRealtime;
            return iElapsedRealtime;
        }

        public /* synthetic */ C0014getSDKTransactionID(byte b) {
            this();
        }
    }
}
