package atd.g;

import android.app.Application;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Application b;

    public /* synthetic */ b(Application application, int i) {
        this.a = i;
        this.b = application;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Application application = this.b;
        switch (i) {
            case 0:
                return BuildConfig.timedout(application);
            case 1:
                return BuildConfig.ErrorMessage(application);
            case 2:
                return BuildConfig.getErrorCode(application);
            case 3:
                return BuildConfig.getErrorDescription(application);
            case 4:
                return BuildConfig.BuildConfig(application);
            case 5:
                return BuildConfig.getErrorDetails(application);
            case 6:
                return BuildConfig.getTransactionID(application);
            case 7:
                return BuildConfig.InitializeResultSuccess(application);
            case 8:
                return BuildConfig.hashCode(application);
            case 9:
                return BuildConfig.InitializeResultFailure(application);
            case 10:
                return BuildConfig.toString(application);
            case 11:
                return BuildConfig.InitializeResult(application);
            case 12:
                return BuildConfig.ProgressDialog(application);
            case 13:
                return BuildConfig.InitializeResultKt(application);
            case 14:
                return BuildConfig.show(application);
            case 15:
                return BuildConfig.ChallengeResultError(application);
            case 16:
                return BuildConfig.hide(application);
            case 17:
                return BuildConfig.equals(application);
            case 18:
                return BuildConfig.RuntimeErrorEvent(application);
            case 19:
                return BuildConfig.ProtocolErrorEvent(application);
            case 20:
                return BuildConfig.initialize(application);
            case 21:
                return BuildConfig.getErrorMessage(application);
            case 22:
                return BuildConfig.ChallengeResultCompleted(application);
            case 23:
                return BuildConfig.getAdditionalDetails(application);
            case 24:
                return BuildConfig.getTransactionStatus(application);
            case 25:
                return BuildConfig.ChallengeResultTimeout(application);
            case 26:
                return BuildConfig.ChallengeStatusReceiver(application);
            case 27:
                return BuildConfig.ChallengeResultKt(application);
            case 28:
                return BuildConfig.onCompletion(application);
            default:
                return BuildConfig.setBorderColor(application);
        }
    }
}
