package com.braze.managers;

import com.braze.models.inappmessage.InAppMessageHtmlBase;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.storage.BannersDataStoreProvider$Companion;
import com.braze.storage.ContentCardsDataStoreProvider$Companion;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.FeatureFlagsDataStoreProvider$Companion;
import com.braze.storage.SessionStorageDataStoreProvider$Companion;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ x1(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.a;
        String str = this.b;
        switch (i) {
            case 0:
                return l0.d(str);
            case 1:
                return n.c(str);
            case 2:
                return n.d(str);
            case 3:
                return n.b(str);
            case 4:
                return r.b(str);
            case 5:
                return v0.b(str);
            case 6:
                return w.b(str);
            case 7:
                return w.d(str);
            case 8:
                return x.a(str);
            case 9:
                return y0.b(str);
            case 10:
                return InAppMessageHtmlBase.logButtonClick$lambda$0(str);
            case 11:
                return com.braze.models.inappmessage.b.a(str);
            case 12:
                return BrazeProperties.addProperty$lambda$0(str);
            case 13:
                return com.braze.models.outgoing.event.a.j(str);
            case 14:
                return com.braze.models.outgoing.event.a.b(str);
            case 15:
                return com.braze.models.outgoing.event.a.d(str);
            case 16:
                return com.braze.models.outgoing.event.a.f(str);
            case 17:
                return com.braze.models.outgoing.event.a.l(str);
            case 18:
                return com.braze.models.outgoing.event.a.h(str);
            case 19:
                return com.braze.requests.b.a(str);
            case 20:
                return com.braze.requests.e.a(str);
            case 21:
                return com.braze.requests.m.b(str);
            case 22:
                return BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$3$lambda$1(str);
            case 23:
                return ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$3$lambda$1(str);
            case 24:
                return DataStoreProvider.readData$lambda$1(str);
            case 25:
                return DataStoreProvider.createOrGetDataStore$lambda$10$lambda$9$lambda$8(str);
            case 26:
                return DataStoreProvider.writeData$lambda$0(str);
            case 27:
                return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$2$lambda$1(str);
            case 28:
                return FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$6$lambda$5(str);
            default:
                return SessionStorageDataStoreProvider$Companion.migrateSealedSessionsMapToJson$lambda$2$lambda$1(str);
        }
    }
}
