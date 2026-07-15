package ebk.core.tracking.meridian.tracking_models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class y {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof y);
    }

    public final int hashCode() {
        return -485139435;
    }

    public final String toString() {
        com.microsoft.clarity.models.ingest.f fVar = new com.microsoft.clarity.models.ingest.f();
        fVar.b("ic_campaign", "pro_acquisition", false);
        fVar.b("ic_placement", "extension_fee_bookingpage_android", false);
        fVar.b("ic_content", "ka_osmarketing", false);
        return fVar.c();
    }
}
