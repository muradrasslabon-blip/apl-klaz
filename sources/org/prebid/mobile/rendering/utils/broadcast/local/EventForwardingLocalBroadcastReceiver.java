package org.prebid.mobile.rendering.utils.broadcast.local;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class EventForwardingLocalBroadcastReceiver extends BaseLocalBroadcastReceiver {
    public final EventForwardingBroadcastListener d;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public interface EventForwardingBroadcastListener {
        void a(String str);
    }

    public EventForwardingLocalBroadcastReceiver(long j, EventForwardingBroadcastListener eventForwardingBroadcastListener) {
        super(j);
        this.d = eventForwardingBroadcastListener;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.a == intent.getLongExtra("BROADCAST_IDENTIFIER_KEY", -1L)) {
            this.d.a(intent.getAction());
        }
    }
}
