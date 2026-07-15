package ebk.ui.followed_users.state;

import androidx.camera.camera2.pipe.g1;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final boolean a;
    public final String b;

    public b(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(R.string.ka_follow_user_confirm_unfollow) + g1.c(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "FollowedUsersUnfollowDialogViewState(isShowing=" + this.a + ", followedUserId=" + this.b + ", title=2132018831)";
    }
}
