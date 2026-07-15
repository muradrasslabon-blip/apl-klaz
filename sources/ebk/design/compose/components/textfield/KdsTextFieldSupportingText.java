package ebk.design.compose.components.textfield;

import ebk.design.compose.components.icons.KdsIconography;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class KdsTextFieldSupportingText {
    public final String a;
    public final KdsIconography b;

    public KdsTextFieldSupportingText(String str, KdsIconography.DrawableRes drawableRes) {
        str.getClass();
        this.a = str;
        this.b = drawableRes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KdsTextFieldSupportingText)) {
            return false;
        }
        KdsTextFieldSupportingText kdsTextFieldSupportingText = (KdsTextFieldSupportingText) obj;
        return kotlin.jvm.internal.n.d(this.a, kdsTextFieldSupportingText.a) && kotlin.jvm.internal.n.d(this.b, kdsTextFieldSupportingText.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        KdsIconography kdsIconography = this.b;
        return iHashCode + (kdsIconography == null ? 0 : kdsIconography.hashCode());
    }

    public final String toString() {
        return "KdsTextFieldSupportingText(text=" + this.a + ", icon=" + this.b + ")";
    }

    public /* synthetic */ KdsTextFieldSupportingText(String str) {
        this(str, null);
    }
}
