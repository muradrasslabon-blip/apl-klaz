package ebk.ui.payment.intro.state;

import android.app.PendingIntent;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends f {
    public final PendingIntent a;

    public e(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && n.d(this.a, ((e) obj).a);
    }

    public final int hashCode() {
        PendingIntent pendingIntent = this.a;
        if (pendingIntent == null) {
            return 0;
        }
        return pendingIntent.hashCode();
    }

    public final String toString() {
        return "StartNextIntent(intent=" + this.a + ")";
    }
}
