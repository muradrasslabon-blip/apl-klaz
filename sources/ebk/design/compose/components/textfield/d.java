package ebk.design.compose.components.textfield;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends KdsTextFieldTrailingIcon {
    public final String a;

    public d(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // ebk.design.compose.components.textfield.KdsTextFieldTrailingIcon
    public final Function0 a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && kotlin.jvm.internal.n.d(this.a, ((d) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return androidx.appcompat.app.s.s("Text(value=", this.a, ", onClick=null)");
    }
}
