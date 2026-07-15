package ebk.ui.payment.kyc.kyc_identity.composables;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements i {
    public final ebk.ui.payment.kyc.bottom_sheet.composables.c a;

    public d(ebk.ui.payment.kyc.bottom_sheet.composables.c cVar) {
        cVar.getClass();
        this.a = cVar;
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
        return "InitiateImagePicker(documentType=" + this.a + ")";
    }
}
