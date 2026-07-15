package ebk.core.notifications.notification_builder_handler.launcher;

import kotlin.c0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NotificationIntentLaunchActivity b;

    public /* synthetic */ a(NotificationIntentLaunchActivity notificationIntentLaunchActivity, int i) {
        this.a = i;
        this.b = notificationIntentLaunchActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        c0 c0Var = c0.a;
        NotificationIntentLaunchActivity notificationIntentLaunchActivity = this.b;
        switch (i) {
            case 0:
                int i2 = NotificationIntentLaunchActivity.p;
                notificationIntentLaunchActivity.finish();
                break;
            default:
                int i3 = NotificationIntentLaunchActivity.p;
                notificationIntentLaunchActivity.finish();
                break;
        }
        return c0Var;
    }
}
