package ebk.ui.post_ad.vm;

import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k {
    public final int a;
    public final Integer b;

    public h(int i, int i2, Integer num) {
        num = (i2 & 16) != 0 ? null : num;
        this.a = i;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && kotlin.jvm.internal.n.d(this.b, hVar.b);
    }

    public final int hashCode() {
        int iC = androidx.appcompat.app.s.c(R.string.ka_gbl_cancel, androidx.appcompat.app.s.c(R.string.ka_discard_positive_button, androidx.appcompat.app.s.c(this.a, Integer.hashCode(R.string.ka_discard_changes_title) * 31, 31), 31), 31);
        Integer num = this.b;
        return (iC + (num == null ? 0 : num.hashCode())) * 31;
    }

    public final String toString() {
        return "ShowGoBackConfirmation(titleResId=2132018437, messageResId=" + this.a + ", positiveButtonTextId=2132018438, negativeButtonTextId=2132018873, positiveButtonTextColorId=" + this.b + ", negativeButtonTextColorId=null)";
    }
}
