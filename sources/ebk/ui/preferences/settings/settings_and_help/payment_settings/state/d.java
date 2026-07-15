package ebk.ui.preferences.settings.settings_and_help.payment_settings.state;

import ebk.ui.payment.kyc.KYCInitData;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends f {
    public final KYCInitData a;
    public final boolean b;

    public d(KYCInitData kYCInitData, boolean z) {
        this.a = kYCInitData;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a.equals(dVar.a) && this.b == dVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OpenKYCScreen(initData=" + this.a + ", shouldDisplayIntro=" + this.b + ")";
    }
}
