package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class GeofenceDataStoreProvider extends DataStoreProvider {
    public static final b2 Companion = new b2();
    private final String apiKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeofenceDataStoreProvider(Context context, String str) {
        super(context);
        context.getClass();
        str.getClass();
        this.apiKey = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getDataStore$migrateGeofencesListToJson(b2 b2Var, androidx.datastore.migrations.e eVar, androidx.datastore.preferences.core.f fVar, Continuation continuation) {
        b2Var.getClass();
        eVar.getClass();
        fVar.getClass();
        return b2Var.a(eVar, fVar, DataStoreKey.GEOFENCES.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object getDataStore$migrateIndividualReeligibilityMapToJson(b2 b2Var, androidx.datastore.migrations.e eVar, androidx.datastore.preferences.core.f fVar, Continuation continuation) {
        return b2Var.a(eVar, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getDataStore$migrateRegisteredGeofencesListToJson(b2 b2Var, androidx.datastore.migrations.e eVar, androidx.datastore.preferences.core.f fVar, Continuation continuation) {
        b2Var.getClass();
        eVar.getClass();
        fVar.getClass();
        return b2Var.a(eVar, fVar, DataStoreKey.REGISTERED_GEOFENCES.getKey());
    }

    @Override // com.braze.storage.DataStoreProvider
    public androidx.datastore.core.e getDataStore() {
        androidx.datastore.migrations.c cVarA = androidx.datastore.preferences.k.a(getContext(), androidx.appcompat.app.s.r("com.appboy.managers.geofences.eligibility.global.", this.apiKey), kotlin.collections.t.M(new String[]{DataStoreKey.GLOBAL_LAST_REPORT.getKey(), DataStoreKey.GLOBAL_LAST_REQUEST.getKey()}));
        Context context = getContext();
        String strR = androidx.appcompat.app.s.r("com.appboy.managers.geofences.eligibility.individual.", this.apiKey);
        b2 b2Var = Companion;
        return createOrGetDataStore(kotlin.collections.w.h(cVarA, new androidx.datastore.migrations.c(context, strR, (androidx.camera.camera2.adapter.n0) null, new c2(b2Var), 12), new androidx.datastore.migrations.c(getContext(), androidx.appcompat.app.s.r("com.appboy.managers.geofences.storage.", this.apiKey), (androidx.camera.camera2.adapter.n0) null, new d2(b2Var), 12), new androidx.datastore.migrations.c(getContext(), "com.appboy.support.geofences", (androidx.camera.camera2.adapter.n0) null, new e2(b2Var), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public String getDataStoreFileName() {
        return androidx.appcompat.app.s.r("com.braze.geofences.", this.apiKey);
    }
}
