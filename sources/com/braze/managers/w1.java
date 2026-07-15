package com.braze.managers;

import com.braze.storage.BannersDataStoreProvider$Companion;
import com.braze.storage.ContentCardsDataStoreProvider$Companion;
import com.braze.storage.PushMaxDataStoreProvider$Companion;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return l0.a(obj);
            case 1:
                return com.braze.requests.d.a(obj);
            case 2:
                return BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$3$lambda$2(obj);
            case 3:
                return ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$3$lambda$2(obj);
            case 4:
                return PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$3$lambda$2(obj);
            case 5:
                return com.braze.storage.m1.a(obj);
            case 6:
                return com.braze.support.d.c(obj);
            case 7:
                return com.braze.support.d.d(obj);
            case 8:
                return com.braze.support.d.a(obj);
            case 9:
                return com.braze.support.d.b(obj);
            default:
                return obj;
        }
    }
}
