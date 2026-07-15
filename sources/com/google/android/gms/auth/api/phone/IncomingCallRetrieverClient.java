package com.google.android.gms.auth.api.phone;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public interface IncomingCallRetrieverClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    Task<PendingIntent> startIncomingCallRetriever(IncomingCallRetrieverRequest incomingCallRetrieverRequest);

    Task<PendingIntent> startUserConsent();
}
