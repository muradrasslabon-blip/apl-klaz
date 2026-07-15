package com.algolia.client.exception;

import java.util.List;
import kotlin.collections.e0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class AlgoliaRetryException extends AlgoliaRuntimeException {
    public final List a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlgoliaRetryException(List list) {
        super("Error(s) while processing the retry strategy. If the error persists, please visit our help center https://alg.li/support-unreachable-hosts or reach out to the Algolia Support team: https://alg.li/support", (Throwable) e0.U(list));
        list.getClass();
        this.a = list;
    }
}
