package ebk.config;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends i {
    public static final m b = new m();

    @Override // ebk.config.i
    public final /* bridge */ /* synthetic */ Boolean a() {
        return Boolean.FALSE;
    }

    @Override // ebk.config.i
    public final String b() {
        return "Show the seller trust survey banner on the VIP screen. Default false, enabled gradually via Firebase.";
    }

    @Override // ebk.config.i
    public final String c() {
        return "android_vip_seller_trust_survey_enabled";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof m);
    }

    public final int hashCode() {
        return -1483030561;
    }

    public final String toString() {
        return "VipSellerTrustSurveyEnabled";
    }
}
