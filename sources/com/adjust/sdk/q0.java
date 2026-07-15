package com.adjust.sdk;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final String f;
    public final String g;

    public q0(ActivityState activityState) {
        this.a = -1;
        this.b = -1;
        this.c = -1;
        this.d = -1L;
        this.e = -1L;
        this.f = null;
        this.g = null;
        if (activityState == null) {
            return;
        }
        this.a = activityState.eventCount;
        this.b = activityState.sessionCount;
        this.c = activityState.subsessionCount;
        this.d = activityState.timeSpent;
        this.e = activityState.sessionLength;
        this.f = activityState.uuid;
        this.g = activityState.pushToken;
    }
}
