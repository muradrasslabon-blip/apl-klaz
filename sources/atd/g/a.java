package atd.g;

import android.app.Application;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Application b;

    public /* synthetic */ a(Application application, int i) {
        this.a = i;
        this.b = application;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Application application = this.b;
        switch (i) {
            case 0:
                return BuildConfig.TransactionResult(application);
            case 1:
                return BuildConfig.getProgressView(application);
            case 2:
                return BuildConfig.TransactionResultSuccess(application);
            case 3:
                return BuildConfig.TransactionResultFailure(application);
            case 4:
                return BuildConfig.TransactionResultKt(application);
            case 5:
                return BuildConfig.Warning(application);
            case 6:
                return BuildConfig.getTransaction(application);
            case 7:
                return BuildConfig.getMessage(application);
            case 8:
                return BuildConfig.getID(application);
            case 9:
                return BuildConfig.WarningSeverity(application);
            case 10:
                return BuildConfig.ThreeDS2Service(application);
            case 11:
                return BuildConfig.getSeverity(application);
            case 12:
                return BuildConfig.values(application);
            case 13:
                return BuildConfig.getCornerRadius(application);
            case 14:
                return BuildConfig.ButtonCustomization(application);
            case 15:
                return BuildConfig.getWarnings(application);
            case 16:
                return BuildConfig.getSDKVersion(application);
            case 17:
                return BuildConfig.createTransaction(application);
            case 18:
                return BuildConfig.cleanup(application);
            case 19:
                return BuildConfig.Transaction(application);
            case 20:
                return BuildConfig.close(application);
            case 21:
                return BuildConfig.getAuthenticationRequestParameters(application);
            case 22:
                return BuildConfig.doChallenge(application);
            case 23:
                return BuildConfig.ChallengeResult(application);
            case 24:
                return BuildConfig.ChallengeStatusHandler(application);
            case 25:
                return BuildConfig.completed(application);
            case 26:
                return BuildConfig.runtimeError(application);
            case 27:
                return BuildConfig.CompletionEvent(application);
            case 28:
                return BuildConfig.cancelled(application);
            default:
                return BuildConfig.protocolError(application);
        }
    }
}
