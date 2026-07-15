package atd.g;

import android.app.Application;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Application b;

    public /* synthetic */ e(Application application, int i) {
        this.a = i;
        this.b = application;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Application application = this.b;
        switch (i) {
            case 0:
                return BuildConfig.getScreenCustomization(application);
            case 1:
                return BuildConfig.setToolbarCustomization(application);
            case 2:
                return BuildConfig.getTextBoxCustomization(application);
            case 3:
                return BuildConfig.setTextBoxCustomization(application);
            case 4:
                return BuildConfig.getStatusBarColor(application);
            case 5:
                return BuildConfig.getLabelCustomization(application);
            case 6:
                return BuildConfig.setLabelCustomization(application);
            case 7:
                return BuildConfig.setSelectionItemCustomization(application);
            case 8:
                return BuildConfig.setToolbarTitle(application);
            case 9:
                return BuildConfig.getSelectionItemCustomization(application);
            case 10:
                return BuildConfig.TextBoxCustomization(application);
            case 11:
                return BuildConfig.setHeaderText(application);
            case 12:
                return BuildConfig.ToolbarCustomization(application);
            case 13:
                return BuildConfig.setSelectionIndicatorTintColor(application);
            case 14:
                return BuildConfig.getHeaderText(application);
            case 15:
                return BuildConfig.describeContents(application);
            case 16:
                return BuildConfig.writeToParcel(application);
            case 17:
                return BuildConfig.setButtonText(application);
            case 18:
                return BuildConfig.setScreenBackgroundColor(application);
            case 19:
                return BuildConfig.e1(application);
            case 20:
                return BuildConfig.SDKRuntimeException(application);
            case 21:
                return BuildConfig.InvalidInputException(application);
            case 22:
                return BuildConfig.SDKAlreadyInitializedException(application);
            case 23:
                return BuildConfig.SDKNotInitializedException(application);
            case 24:
                return BuildConfig.getSDKEphemeralPublicKey(application);
            case 25:
                return BuildConfig.ChallengeResultCancelled(application);
            case 26:
                return BuildConfig.getSDKReferenceNumber(application);
            case 27:
                return BuildConfig.AuthenticationRequestParameters(application);
            case 28:
                return BuildConfig.getSDKTransactionID(application);
            default:
                return BuildConfig.getSDKAppID(application);
        }
    }
}
