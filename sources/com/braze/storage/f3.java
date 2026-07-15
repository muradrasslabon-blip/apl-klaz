package com.braze.storage;

import android.content.Context;
import com.braze.support.StringUtils;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f3 extends DataStoreProvider {
    public static final SdkMetadataDataStoreProvider$Companion d = new SdkMetadataDataStoreProvider$Companion(null);
    public final String a;
    public final String b;
    public final kotlin.h c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(Context context, String str, String str2) {
        super(context);
        context.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = new kotlin.r(new com.braze.push.i(17, context, this));
    }

    public static final String a(Context context, f3 f3Var) {
        return StringUtils.getCacheFileSuffix(context, f3Var.a, f3Var.b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final androidx.datastore.core.e getDataStore() {
        return createOrGetDataStore(kotlin.collections.v.c(new androidx.datastore.migrations.c(getContext(), androidx.appcompat.app.s.r("com.braze.storage.sdk_metadata_cache", (String) this.c.getValue()), (androidx.camera.camera2.adapter.n0) null, new e3(d), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return androidx.appcompat.app.s.r("com.braze.sdk_metadata", (String) this.c.getValue());
    }
}
