package ebk.ui.post_ad.usecases;

import ebk.ui.post_ad.drafts.PostAdDraft;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements e0 {
    public final PostAdDraft a;

    public c0(PostAdDraft postAdDraft) {
        this.a = postAdDraft;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && this.a.equals(((c0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Success(draft=" + this.a + ")";
    }
}
