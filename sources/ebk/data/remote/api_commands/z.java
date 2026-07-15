package ebk.data.remote.api_commands;

import ebk.data.entities.models.ad.h6;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public interface z {
    @retrofit2.http.f
    Object a(@retrofit2.http.y String str, @retrofit2.http.t("_in") String str2, Continuation<? super h6> continuation);

    @retrofit2.http.f
    Object b(@retrofit2.http.y String str, Continuation<? super h6> continuation);

    @retrofit2.http.k({"Cache-Control: no-cache"})
    @retrofit2.http.f("api/users/{userId}/ads.json?_in=id,title,description,displayoptions,start-date-time,category.id,category.localized_name,ad-address.state,ad-address.zip-code,ad-address.availability-radius-in-km,price,pictures,link,features-active,search-distance,negotiation-enabled,attributes,medias,medias.media,medias.media.title,medias.media.media-link,buy-now,placeholder-image-present,labels,price-reduction,company,embedded,poster-type,ad-status,ad-address.latitude,ad-address.longitude,locations,user-id,repost-url,ad-type")
    Object c(@retrofit2.http.s("userId") String str, @retrofit2.http.t("sortType") String str2, @retrofit2.http.t("page") int i, @retrofit2.http.t("size") int i2, Continuation<? super h6> continuation);

    @retrofit2.http.f("api/ads.json?_in=id,title,description,displayoptions,start-date-time,category.id,category.localized_name,ad-address.state,ad-address.zip-code,ad-address.availability-radius-in-km,price,pictures,link,features-active,search-distance,negotiation-enabled,attributes,medias,medias.media,medias.media.title,medias.media.media-link,buy-now,placeholder-image-present,labels,price-reduction,company,embedded,poster-type,store-id,store-title")
    Object d(@retrofit2.http.u Map<String, String> map, Continuation<? super h6> continuation);

    @retrofit2.http.f("api/ads/hp-gallery.json")
    Object e(@retrofit2.http.t("locationId") String str, @retrofit2.http.t("distance") String str2, @retrofit2.http.t("size") int i, Continuation<? super h6> continuation);

    @retrofit2.http.f("api/ads/seller-other-ads/{adId}.json")
    Object f(@retrofit2.http.s("adId") String str, Continuation<? super h6> continuation);

    @retrofit2.http.k({"X-EBAYK-USECASE: vip"})
    @retrofit2.http.f("api/ads/{adId}.json")
    Object g(@retrofit2.http.s("adId") String str, @retrofit2.http.t("dmh_source") String str2, @retrofit2.http.t("coming_from") String str3, Continuation<? super ebk.data.entities.models.ad.n0> continuation);

    @retrofit2.http.k({"X-EBAYK-USECASE: vip"})
    @retrofit2.http.f("api/users/{userId}/ads/{adId}.json")
    Object h(@retrofit2.http.s("userId") String str, @retrofit2.http.s("adId") String str2, @retrofit2.http.t("dmh_source") String str3, @retrofit2.http.t("coming_from") String str4, @retrofit2.http.t("edit") boolean z, Continuation<? super ebk.data.entities.models.ad.n0> continuation);

    @retrofit2.http.k({"Cache-Control: no-cache"})
    @retrofit2.http.f
    Object i(@retrofit2.http.y String str, @retrofit2.http.t("_in") String str2, Continuation<? super h6> continuation);

    @retrofit2.http.f("api/users/{userId}/watchlist.json?_in=id,title,description,displayoptions,start-date-time,category.id,category.localized_name,ad-address.state,ad-address.zip-code,ad-address.availability-radius-in-km,price,pictures,link,features-active,search-distance,negotiation-enabled,attributes,medias,medias.media,medias.media.title,medias.media.media-link,buy-now,placeholder-image-present,labels,price-reduction,company,embedded,poster-type,ad-status,ad-source-id,ad-external-reference-id,seller-account-type,phone,ad-address.street,ad-address.longitude,ad-address.latitude,contact-name,contact-name-initials,user-id,financing-eligible,seller-account-type,store-id,poster-type,locations,financing-details")
    Object j(@retrofit2.http.s("userId") String str, @retrofit2.http.t("page") int i, @retrofit2.http.t("size") int i2, Continuation<? super h6> continuation);

    @retrofit2.http.f("api/ads.json?_in=id,title,description,displayoptions,start-date-time,category.id,category.localized_name,ad-address.state,ad-address.zip-code,ad-address.availability-radius-in-km,price,pictures,link,features-active,search-distance,negotiation-enabled,attributes,medias,medias.media,medias.media.title,medias.media.media-link,buy-now,placeholder-image-present,labels,price-reduction,company,embedded,poster-type,store-id,store-title")
    Object k(@retrofit2.http.u Map<String, String> map, @retrofit2.http.i("X-EBAYK-USECASE") String str, Continuation<? super h6> continuation);

    @retrofit2.http.k({"Cache-Control: no-cache"})
    @retrofit2.http.f("api/users/{userId}/ads.json?_in=id,title,description,displayoptions,start-date-time,category.id,category.localized_name,ad-address.state,ad-address.zip-code,ad-address.availability-radius-in-km,price,pictures,link,features-active,search-distance,negotiation-enabled,attributes,medias,medias.media,medias.media.title,medias.media.media-link,buy-now,placeholder-image-present,labels,price-reduction,company,embedded,poster-type,ad-status,ad-address.latitude,ad-address.longitude,locations,user-id,repost-url,ad-type")
    Object l(@retrofit2.http.s("userId") String str, @retrofit2.http.t("q") String str2, @retrofit2.http.t("sortType") String str3, @retrofit2.http.t("page") int i, @retrofit2.http.t("size") int i2, Continuation<? super h6> continuation);

    @retrofit2.http.f("api/ads/similar/{adId}.json?_in=id,title,description,displayoptions,start-date-time,category.id,category.localized_name,ad-address.state,ad-address.zip-code,ad-address.availability-radius-in-km,price,pictures,link,features-active,search-distance,negotiation-enabled,attributes,medias,medias.media,medias.media.title,medias.media.media-link,buy-now,placeholder-image-present,labels,price-reduction,company,embedded,poster-type,store-id,store-title")
    Object m(@retrofit2.http.s("adId") String str, @retrofit2.http.t("size") Integer num, Continuation<? super h6> continuation);
}
