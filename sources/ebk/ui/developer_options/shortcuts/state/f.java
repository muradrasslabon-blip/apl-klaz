package ebk.ui.developer_options.shortcuts.state;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends h {
    public final ebk.data.entities.models.messagebox.fraud_protection.c a;

    public f(ebk.data.entities.models.messagebox.fraud_protection.c cVar) {
        cVar.getClass();
        this.a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.a == ((f) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowFraudProtectionDialog(warningType=" + this.a + ")";
    }
}
