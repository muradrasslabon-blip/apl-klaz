package ebk.usecases.messagebox;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x {
    public final Date a;
    public final String b;

    public x(Date date, String str) {
        date.getClass();
        str.getClass();
        this.a = date;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return kotlin.jvm.internal.n.d(this.a, xVar.a) && kotlin.jvm.internal.n.d(this.b, xVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ImportantSurvey(surveyDate=" + this.a + ", conversationId=" + this.b + ")";
    }
}
