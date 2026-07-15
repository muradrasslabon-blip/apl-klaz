package atd.g;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ d(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return BuildConfig.ChallengeResultError();
            case 1:
                return BuildConfig.show();
            case 2:
                return BuildConfig.getTransactionStatus();
            case 3:
                return BuildConfig.ChallengeResultKt();
            case 4:
                return BuildConfig.ChallengeStatusReceiver();
            case 5:
                return BuildConfig.ChallengeStatusHandler();
            case 6:
                return BuildConfig.onCompletion();
            case 7:
                return BuildConfig.BuildConfig();
            case 8:
                return BuildConfig.completed();
            case 9:
                return BuildConfig.cancelled();
            case 10:
                return BuildConfig.InitializeResult();
            case 11:
                return BuildConfig.InitializeResultSuccess();
            case 12:
                return BuildConfig.InitializeResultFailure();
            case 13:
                return BuildConfig.ProgressDialog();
            case 14:
                return BuildConfig.hide();
            case 15:
                return BuildConfig.getSDKTransactionID();
            case 16:
                return BuildConfig.protocolError();
            case 17:
                return BuildConfig.ChallengeResult();
            case 18:
                return BuildConfig.getMessageVersion();
            case 19:
                return BuildConfig.getSDKEphemeralPublicKey();
            case 20:
                return BuildConfig.getSDKAppID();
            case 21:
                return BuildConfig.getDeviceData();
            case 22:
                return BuildConfig.AuthenticationRequestParameters();
            case 23:
                return BuildConfig.getSDKReferenceNumber();
            case 24:
                return BuildConfig.runtimeError();
            case 25:
                return BuildConfig.InitializeResultKt();
            case 26:
                return BuildConfig.timedout();
            case 27:
                return BuildConfig.CompletionEvent();
            case 28:
                return BuildConfig.equals();
            default:
                return BuildConfig.ChallengeResultCancelled();
        }
    }
}
