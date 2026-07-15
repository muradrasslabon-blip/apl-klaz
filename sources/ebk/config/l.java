package ebk.config;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends i {
    public static final l b = new l();

    @Override // ebk.config.i
    public final /* bridge */ /* synthetic */ Boolean a() {
        return Boolean.FALSE;
    }

    @Override // ebk.config.i
    public final String b() {
        return "Enable MVVM architecture for the status page. This is a prerequisite for upcoming features and improvements on the status page. Default is false, will be enabled via Firebase Remote Config when ready.";
    }

    @Override // ebk.config.i
    public final String c() {
        return "android_onyx_mvvm_status_page";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof l);
    }

    public final int hashCode() {
        return 2097451200;
    }

    public final String toString() {
        return "TransactionsOnyxMvvmStatusPage";
    }
}
