package ebk.data.remote.api_commands;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface o0 {
    @retrofit2.http.k({"Track-Tag: LocationTree"})
    @retrofit2.http.f("api/tracking/meridian/location/{locationId}")
    Object a(@retrofit2.http.s("locationId") String str, Continuation<? super ebk.data.entities.models.location.n> continuation);

    @retrofit2.http.f("api/locations.json?depth=1")
    Object b(@retrofit2.http.t("latitude") double d, @retrofit2.http.t("longitude") double d2, Continuation<? super ebk.data.entities.models.location.w> continuation);

    @retrofit2.http.f("api/locations/{locationId}.json?depth=0")
    Object c(@retrofit2.http.s("locationId") String str, Continuation<? super ebk.data.entities.models.location.k> continuation);

    @retrofit2.http.k({"X-ECG-IN: id,localized-name,longitude,latitude,radius,regions"})
    @retrofit2.http.f("api/locations.json?depth=1")
    Object d(@retrofit2.http.t("q") String str, Continuation<? super ebk.data.entities.models.location.w> continuation);
}
