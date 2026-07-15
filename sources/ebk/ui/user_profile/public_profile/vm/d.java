package ebk.ui.user_profile.public_profile.vm;

import ebk.data.entities.models.user_profile.m0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends g {
    public final m0 a;

    public d(m0 m0Var) {
        m0Var.getClass();
        this.a = m0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.a == ((d) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowBadgeInfo(badgeType=" + this.a + ")";
    }
}
