package com.braze;

import com.braze.configuration.CachedConfigurationProvider;
import com.braze.storage.TriggerDataStoreProvider$Companion;
import com.braze.storage.h2;
import com.braze.storage.u3;
import com.braze.storage.w2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k1(String str, Object obj, int i) {
        this.a = i;
        this.b = str;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Object obj = this.c;
        String str = this.b;
        switch (i) {
            case 0:
                return BrazeUser.setCustomAttribute$lambda$73$lambda$71(str, obj);
            case 1:
                return BrazeUser.setCustomAttribute$lambda$73$lambda$72(str, obj);
            case 2:
                return CachedConfigurationProvider.getResourceConfigurationValue$lambda$1(str, obj);
            case 3:
                return CachedConfigurationProvider.getRuntimeConfigurationValue$lambda$0(str, obj);
            case 4:
                return CachedConfigurationProvider.readResourceValue$lambda$2(str, obj);
            case 5:
                return TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$4$lambda$3(str, obj);
            case 6:
                return h2.a(str, obj);
            case 7:
                return com.braze.storage.r.a(str, obj);
            case 8:
                return com.braze.storage.r.b(str, obj);
            case 9:
                return u3.d(str, obj);
            case 10:
                return u3.b(str, obj);
            default:
                return w2.a(str, obj);
        }
    }
}
