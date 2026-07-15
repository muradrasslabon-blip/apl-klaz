package ebk.data.entities.models.contact;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class l {
    public static final k Companion = new k();
    public final String a;
    public final String b;

    public /* synthetic */ l(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.n.d(this.a, lVar.a) && kotlin.jvm.internal.n.d(this.b, lVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.material.c.i("ContactFieldOption(value=", this.a, ", displayValue=", this.b, ")");
    }

    public l(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
