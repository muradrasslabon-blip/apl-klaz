package ebk.ui.payment.kyc.kyc_identity.vm;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends j {
    public final ebk.ui.payment.kyc.bottom_sheet.composables.c a;
    public final int b;

    public i(ebk.ui.payment.kyc.bottom_sheet.composables.c cVar, int i) {
        cVar.getClass();
        this.a = cVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a == iVar.a && this.b == iVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StartImagePicker(documentType=" + this.a + ", maxSelectableImagesCount=" + this.b + ")";
    }
}
