package atd.au;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import com.adyen.threeds2.R;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequestParameters extends getDeviceData<atd.c.getSDKTransactionID, atd.ax.getSDKAppID> {
    private static int AuthenticationRequestParameters = 1;
    private static int getSDKAppID;

    public AuthenticationRequestParameters(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Button button = (Button) findViewById(R.id.button_cancel);
        if (button != null) {
            button.setEnabled(false);
        }
    }

    @Override // atd.au.getDeviceData
    public final int AuthenticationRequestParameters() {
        int i = (getSDKAppID + 43) % UserVerificationMethods.USER_VERIFY_PATTERN;
        AuthenticationRequestParameters = i;
        int i2 = R.layout.a3ds2_view_challenge_loading;
        int i3 = (i & (-50)) | ((~i) & 49);
        int i4 = (i & 49) << 1;
        getSDKAppID = ((i3 ^ i4) + ((i4 & i3) << 1)) % UserVerificationMethods.USER_VERIFY_PATTERN;
        return i2;
    }

    public AuthenticationRequestParameters(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AuthenticationRequestParameters(Context context) {
        this(context, null);
    }
}
