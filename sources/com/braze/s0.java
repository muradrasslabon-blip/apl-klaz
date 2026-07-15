package com.braze;

import com.braze.Braze;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s0 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ s0(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return Braze.lambda$27$lambda$23();
            case 1:
                return Braze.lambda$27$lambda$24();
            case 2:
                return Braze._init_$lambda$3();
            case 3:
                return Braze.lambda$27$lambda$5();
            case 4:
                return Braze.lambda$27$lambda$25();
            case 5:
                return Braze.lambda$27$lambda$26();
            case 6:
                return Braze.lambda$27$lambda$6();
            case 7:
                return Braze.lambda$27$lambda$7();
            case 8:
                return Braze.lambda$27$lambda$8();
            case 9:
                return Braze.lambda$27$lambda$9();
            case 10:
                return Braze.lambda$27$lambda$10();
            case 11:
                return Braze.lambda$27$lambda$11();
            case 12:
                return Braze.lambda$27$lambda$12();
            case 13:
                return Braze.lambda$27$lambda$13();
            case 14:
                return Braze.requestImmediateDataFlush$lambda$101$lambda$100();
            case 15:
                return Braze.deleteRegisteredGeofenceCache$lambda$183();
            case 16:
                return Braze.handleInAppMessageTestPush$lambda$179();
            case 17:
                return Braze.subscribeToChangeUserEvents$lambda$123$lambda$122();
            case 18:
                return Braze.Companion.getInstance$lambda$8$lambda$7();
            case 19:
                return Braze.Companion._get_isDisabled_$lambda$3();
            case 20:
                return Braze.Companion._get_isDisabled_$lambda$4();
            case 21:
                return Braze.Companion.getApiEndpoint$lambda$14$lambda$13$lambda$12();
            case 22:
                return Braze.Companion.getConfiguredApiKey$lambda$9();
            case 23:
                return Braze.Companion.requestTriggersIfInAppMessageTestPush$lambda$47();
            case 24:
                return Braze.Companion.enableDelayedInitialization$lambda$32();
            case 25:
                return Braze.Companion.enableDelayedInitialization$lambda$33();
            case 26:
                return Braze.Companion.enableDelayedInitialization$lambda$34();
            case 27:
                return Braze.Companion.shouldAllowSingletonInitialization$lambda$44();
            case 28:
                return Braze.Companion.configure$lambda$18$lambda$16();
            default:
                return Braze.Companion.configure$lambda$18$lambda$17();
        }
    }
}
