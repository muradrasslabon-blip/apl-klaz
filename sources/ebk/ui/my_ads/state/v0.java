package ebk.ui.my_ads.state;

import ebk.ui.my_ads.private_profile_badge_info.PrivateProfileUserBadgeInfo;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 extends c1 {
    public final PrivateProfileUserBadgeInfo a;

    public v0(PrivateProfileUserBadgeInfo privateProfileUserBadgeInfo) {
        this.a = privateProfileUserBadgeInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v0) && this.a.equals(((v0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowPrivateProfileBadgeInfoDialog(info=" + this.a + ")";
    }
}
