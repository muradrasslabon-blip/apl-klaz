package ebk.config;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends i {
    public static final b b = new b();

    @Override // ebk.config.i
    public final /* bridge */ /* synthetic */ Boolean a() {
        return Boolean.FALSE;
    }

    @Override // ebk.config.i
    public final String b() {
        return "Controls visibility of the KI-Analyse toggle on the Datenschutz screen for buyers";
    }

    @Override // ebk.config.i
    public final String c() {
        return "android_buyer_ai_analysis_toggle_enabled";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof b);
    }

    public final int hashCode() {
        return -134790590;
    }

    public final String toString() {
        return "BuyerAIAnalysisToggleEnabled";
    }
}
