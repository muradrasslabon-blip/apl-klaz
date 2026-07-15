package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import com.google.common.base.q;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
final class zzxg extends q {
    @Override // com.google.common.base.q
    public final long read() {
        return SystemClock.elapsedRealtime() * 1000000;
    }
}
