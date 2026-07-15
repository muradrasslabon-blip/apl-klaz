package atd.g;

import com.adyen.threeds2.parameters.ConfigParameters;
import com.adyen.threeds2.util.AdyenConfigParameters;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class getSDKAppID {
    private static int getSDKAppID = 1;
    private static int getSDKTransactionID;

    public static Collection<String> getSDKTransactionID(ConfigParameters configParameters) {
        int i = getSDKTransactionID;
        int i2 = (i ^ 23) + ((i & 23) << 1);
        getSDKAppID = i2 % UserVerificationMethods.USER_VERIFY_PATTERN;
        int i3 = i2 % 2;
        Collection<String> paramValues = AdyenConfigParameters.getParamValues(configParameters, AdyenConfigParameters.DEVICE_PARAMETER_BLOCK_LIST);
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
        return paramValues;
    }
}
