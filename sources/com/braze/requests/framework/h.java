package com.braze.requests.framework;

import com.braze.support.BrazeLogger;
import com.braze.w0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public final com.braze.requests.o a;
    public long b;
    public final long c;
    public i d;
    public int e;
    public Integer f;
    public long g;
    public int h;

    public h(com.braze.requests.o oVar, long j, long j2) {
        i iVar = i.PENDING_START;
        oVar.getClass();
        iVar.getClass();
        this.a = oVar;
        this.b = j;
        this.c = j2;
        this.d = iVar;
        this.e = 0;
        this.f = null;
        this.g = j2;
    }

    public final String a(long j) {
        int iHashCode = this.a.hashCode();
        com.braze.requests.util.d dVarE = ((com.braze.requests.b) this.a).e();
        long j2 = this.b - j;
        long j3 = this.c - j;
        i iVar = this.d;
        long j4 = this.g - j;
        int i = this.h;
        StringBuilder sb = new StringBuilder("\n            |RequestInfo for ");
        sb.append(iHashCode);
        sb.append(" \n            | at ");
        sb.append(j);
        sb.append("\n            | request.target = ");
        sb.append(dVarE);
        sb.append("\n            | nextAdvance = ");
        sb.append(j2);
        androidx.compose.material.c.y(sb, "\n            | createdAt = ", j3, "\n            | state = ");
        sb.append(iVar);
        sb.append("\n            | lastStateMovedAt = ");
        sb.append(j4);
        sb.append("\n            | timesMovedToRetry = ");
        sb.append(i);
        sb.append("\n        ");
        return kotlin.text.p.d(sb.toString());
    }

    public static final String a(h hVar, i iVar, long j) {
        return "Moving from " + hVar.d + " -> " + iVar + " with time " + j + " for \n" + hVar.a(j);
    }

    public static final String a(h hVar, long j) {
        return "Moving to pending retry.Updated retry count: " + hVar.h + " for: \n" + hVar.a(j);
    }

    public final void a(long j, i iVar) {
        iVar.getClass();
        if (this.d != iVar) {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.V;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, true, (Function0) new w0(3, j, this, iVar), 2, (Object) null);
            this.g = j;
            this.d = iVar;
            if (iVar == i.PENDING_RETRY) {
                this.h++;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, true, (Function0) new l(this, j, 3), 2, (Object) null);
            }
        }
    }
}
