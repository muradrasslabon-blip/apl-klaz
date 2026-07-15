package ebk.ui.contact_form.vm;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends l {
    public final Integer a;
    public final String b;

    public /* synthetic */ i(String str, int i, Integer num) {
        this((i & 2) != 0 ? null : str, (i & 1) != 0 ? null : num);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.n.d(this.a, iVar.a) && kotlin.jvm.internal.n.d(this.b, iVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "ShowSnackbarError(messageResId=" + this.a + ", message=" + this.b + ")";
    }

    public i(String str, Integer num) {
        this.a = num;
        this.b = str;
    }
}
