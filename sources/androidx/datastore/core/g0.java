package androidx.datastore.core;

import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends b1 {
    public final Throwable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Throwable th) {
        super(Api.BaseClientBuilder.API_PRIORITY_OTHER);
        th.getClass();
        this.b = th;
    }
}
