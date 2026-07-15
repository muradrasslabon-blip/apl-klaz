package com.braze.managers;

import com.braze.storage.SdkMetadataDataStoreProvider$Companion;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Set b;

    public /* synthetic */ o1(int i, Set set) {
        this.a = i;
        this.b = set;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Set set = this.b;
        switch (i) {
            case 0:
                return h0.a(set);
            default:
                return SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$2(set);
        }
    }
}
