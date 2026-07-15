package ebk.data.entities.models.user_profile;

import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class s {
    public static final r Companion = new r();
    public final String a;

    public /* synthetic */ s(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            z0.j(i, 1, q.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && kotlin.jvm.internal.n.d(this.a, ((s) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return androidx.appcompat.app.s.s("ChangeUsernameBody(newUsername=", this.a, ")");
    }

    public s(String str) {
        str.getClass();
        this.a = str;
    }
}
