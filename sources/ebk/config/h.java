package ebk.config;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends i {
    public static final h b = new h();

    @Override // ebk.config.i
    public final /* bridge */ /* synthetic */ Boolean a() {
        return Boolean.FALSE;
    }

    @Override // ebk.config.i
    public final String b() {
        return "Controls visibility of the fallback banner in inline interaction rating";
    }

    @Override // ebk.config.i
    public final String c() {
        return "android_rating_fallback_banner_enabled";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof h);
    }

    public final int hashCode() {
        return 266560202;
    }

    public final String toString() {
        return "RatingFallbackBannerEnabled";
    }
}
