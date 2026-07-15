package ebk.data.entities.models.payment.dispute;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class b1 {
    public static final a1 Companion = new a1();
    public final String a;

    public /* synthetic */ b1(int i, String str) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b1) && kotlin.jvm.internal.n.d(this.a, ((b1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return androidx.appcompat.app.s.s("DrcTimelineAdInfoImage(href=", this.a, ")");
    }

    public b1() {
        this.a = "https://media.posterstore.com/site_images/68631c70f416e9f1f400385c_1792454887_WB0057-5.jpg";
    }
}
