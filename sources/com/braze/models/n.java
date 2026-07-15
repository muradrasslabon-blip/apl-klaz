package com.braze.models;

import com.braze.support.DateTimeUtils;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends p {
    /* JADX WARN: Illegal instructions before constructor call */
    public n() {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        super(new q(uuidRandomUUID), DateTimeUtils.nowInSecondsPrecise(), null, false);
    }

    @Override // com.braze.models.p
    public final Double e() {
        return this.c;
    }

    @Override // com.braze.models.p
    public final String toString() {
        return "\nMutableSession(sessionId=" + f() + ", startTime=" + g() + ", endTime=" + this.c + ", isSealed=" + h() + ", duration=" + d() + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, double d, Double d2, boolean z) {
        super(qVar, d, d2, z);
        qVar.getClass();
    }
}
