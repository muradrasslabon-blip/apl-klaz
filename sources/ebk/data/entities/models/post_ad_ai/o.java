package ebk.data.entities.models.post_ad_ai;

import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o {
    public static final n Companion = new n();
    public final String a;
    public final String b;

    public /* synthetic */ o(int i, String str, String str2) {
        if (3 != (i & 3)) {
            z0.j(i, 3, m.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.n.d(this.a, oVar.a) && kotlin.jvm.internal.n.d(this.b, oVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.compose.material.c.i("PostAdAIGenerationRequest(base64image=", this.a, ", userText=", this.b, ")");
    }

    public o(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }
}
