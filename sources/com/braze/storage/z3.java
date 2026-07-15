package com.braze.storage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z3 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ z3(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$5();
            case 1:
                return ServerConfigDataStoreProvider$Companion.migrateBlocklistedLists$lambda$0();
            case 2:
                return ServerConfigDataStoreProvider$Companion.migrateBlocklistedLists$lambda$2();
            case 3:
                return ServerConfigDataStoreProvider$Companion.migrateBlocklistedLists$lambda$3();
            case 4:
                return ServerConfigDataStoreProvider$Companion.migrateBlocklistedLists$lambda$1();
            case 5:
                return SessionStorageDataStoreProvider$Companion.migrateSealedSessionsMapToJson$lambda$0();
            case 6:
                return SessionStorageDataStoreProvider$Companion.migrateSealedSessionsMapToJson$lambda$5();
            case 7:
                return TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$8();
            case 8:
                return TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$7();
            case 9:
                return TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$9();
            case 10:
                return TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$13$lambda$12();
            case 11:
                return TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$14();
            case 12:
                return TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$0();
            case 13:
                return TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$1();
            case 14:
                return b.b();
            case 15:
                return b2.a();
            case 16:
                return b2.b();
            case 17:
                return b2.c();
            case 18:
                return c1.b();
            case 19:
                return c1.c();
            case 20:
                return c1.a();
            case 21:
                return g0.a();
            case 22:
                return g0.a("Failed to read all data from DataStore");
            case 23:
                return h2.a();
            case 24:
                return h2.b();
            case 25:
                return i3.S();
            case 26:
                return i3.Q();
            case 27:
                return i3.R();
            case 28:
                return i3.T();
            default:
                return i3.b();
        }
    }
}
