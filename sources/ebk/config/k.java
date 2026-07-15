package ebk.config;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends i {
    public static final k b = new k();

    @Override // ebk.config.i
    public final /* bridge */ /* synthetic */ Boolean a() {
        return Boolean.FALSE;
    }

    @Override // ebk.config.i
    public final String b() {
        return "Enable push notifications that trigger the transaction feedback flow. Default is false, enabled via Firebase Remote Config.";
    }

    @Override // ebk.config.i
    public final String c() {
        return "android_notifications_transaction_feedback_push_enabled";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof k);
    }

    public final int hashCode() {
        return -614970352;
    }

    public final String toString() {
        return "TransactionFeedbackPushEnabled";
    }
}
