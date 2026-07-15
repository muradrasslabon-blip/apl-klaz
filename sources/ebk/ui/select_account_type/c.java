package ebk.ui.select_account_type;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.coroutines.f;
import ebk.data.entities.models.ad.Ad;
import ebk.data.entities.models.ad.search_histogram.AdsSearchHistogram;
import ebk.data.entities.models.store.Store;
import ebk.data.entities.models.user_profile.PublicUserProfile;
import ebk.data.entities.models.user_profile.UserProfile;
import ebk.i;
import ebk.ui.payment.offer.MakeOfferData;
import ebk.ui.shopping_cart.ShoppingCartInitData;
import ebk.ui.shopping_cart.ShoppingCartResult;
import ebk.ui.shopping_cart.state.ShoppingCartProduct;
import ebk.ui.shopping_cart.state.ShoppingCartProductItem;
import ebk.ui.similar_ads.SimilarAdsStartSource;
import ebk.ui.user_profile.ads.filter.UserAdsFilterBottomSheetStartResult;
import ebk.ui.user_profile.ads.filter.UserAdsFilterInitData;
import ebk.ui.user_profile.ads.filter.UserAdsFilterInitDataNew;
import ebk.ui.user_profile.ads.filter.state.UserAdsFilterViewItem;
import ebk.ui.user_profile.dac7_data_form_redirection.Dac7DataFormRedirectionInitData;
import ebk.ui.user_profile.profile_information_dialog.ProfileInformationBottomSheetInitData;
import ebk.ui.user_profile.public_profile.OldPublicProfileInitData;
import ebk.ui.user_profile.public_profile.PublicProfileInitData;
import ebk.ui.user_profile.public_profile.state.PublicProfileModelState;
import ebk.ui.user_targeting.UserTargetingInitData;
import ebk.ui.user_targeting.ui.bottom_sheet.UserTargetingBottomSheetInitData;
import ebk.ui.verification.SmsVerificationInitData;
import ebk.ui.verification.entities.SmsVerificationTrackingDataObject;
import ebk.ui.verification.entities.d;
import ebk.ui.vip.VIPInitData;
import ebk.ui.vip.VIPPreviewResult;
import ebk.ui.vip.VIPStartSource;
import ebk.ui.vip.construction_unit_list.ConstructionUnitListInitData;
import ebk.ui.vip.send_message.SendMessageToSellerInitData;
import ebk.ui.vip.send_message.legal_disclaimer.LegalDisclaimerViewState;
import ebk.ui.vip.send_message.real_estate_reply_dialog.ReplyReSellerSuccessDialogInitData;
import ebk.ui.watchlist.WatchlistInitData;
import ebk.ui.watchlist.compose.WatchlistCompareInfoInitData;
import ebk.ui.webview.WebViewInitData;
import ebk.ui.youtube.YouTubePlayerInitData;
import ebk.util.deeplink.path_data_object.InternalCampaign;
import ebk.util.deeplink.path_data_object.UTMParameters;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ c(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int iF = 0;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new SelectAccountTypeInitData((Ad) parcel.readParcelable(SelectAccountTypeInitData.class.getClassLoader()));
            case 1:
                parcel.getClass();
                return new SelectAccountTypeResult(parcel.readInt() != 0);
            case 2:
                parcel.getClass();
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                int i2 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i2);
                while (iF != i2) {
                    iF = f.f(ShoppingCartProductItem.CREATOR, parcel, arrayList, iF, 1);
                }
                return new ShoppingCartInitData(string, string2, string3, parcel.readString(), arrayList);
            case 3:
                parcel.getClass();
                return new ShoppingCartResult(parcel.readInt() != 0);
            case 4:
                parcel.getClass();
                return new ShoppingCartProductItem((ShoppingCartProduct) parcel.readParcelable(ShoppingCartProductItem.class.getClassLoader()), parcel.readDouble(), (Date) parcel.readSerializable(), parcel.readLong());
            case 5:
                parcel.getClass();
                return SimilarAdsStartSource.valueOf(parcel.readString());
            case 6:
                int iG = 0;
                parcel.getClass();
                boolean z5 = parcel.readInt() != 0;
                int i3 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i3);
                while (iG != i3) {
                    iG = f.g(UserAdsFilterBottomSheetStartResult.class, parcel, arrayList2, iG, 1);
                }
                return new UserAdsFilterBottomSheetStartResult(z5, arrayList2);
            case 7:
                int iG2 = 0;
                parcel.getClass();
                int i4 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i4);
                while (iG2 != i4) {
                    iG2 = f.g(UserAdsFilterInitData.class, parcel, arrayList3, iG2, 1);
                }
                return new UserAdsFilterInitData(arrayList3, (UserAdsFilterViewItem) parcel.readParcelable(UserAdsFilterInitData.class.getClassLoader()), (AdsSearchHistogram) parcel.readParcelable(UserAdsFilterInitData.class.getClassLoader()));
            case 8:
                int iG3 = 0;
                parcel.getClass();
                int i5 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i5);
                while (iG3 != i5) {
                    iG3 = f.g(UserAdsFilterInitDataNew.class, parcel, arrayList4, iG3, 1);
                }
                return new UserAdsFilterInitDataNew(arrayList4, (UserAdsFilterViewItem) parcel.readParcelable(UserAdsFilterInitDataNew.class.getClassLoader()), (AdsSearchHistogram) parcel.readParcelable(UserAdsFilterInitDataNew.class.getClassLoader()));
            case 9:
                parcel.getClass();
                return new Dac7DataFormRedirectionInitData(parcel.readString());
            case 10:
                parcel.getClass();
                return new ProfileInformationBottomSheetInitData((UserProfile) parcel.readParcelable(ProfileInformationBottomSheetInitData.class.getClassLoader()));
            case 11:
                parcel.getClass();
                return new OldPublicProfileInitData(parcel.readString(), parcel.readString(), parcel.readString(), (Store) parcel.readParcelable(OldPublicProfileInitData.class.getClassLoader()));
            case 12:
                parcel.getClass();
                return new PublicProfileInitData(parcel.readString(), parcel.readString(), parcel.readString(), (Store) parcel.readParcelable(PublicProfileInitData.class.getClassLoader()));
            case 13:
                parcel.getClass();
                return new PublicProfileModelState(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, (Store) parcel.readParcelable(PublicProfileModelState.class.getClassLoader()), (PublicUserProfile) parcel.readParcelable(PublicProfileModelState.class.getClassLoader()), parcel.readInt() != 0, parcel.readLong(), parcel.readInt() != 0, parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
            case 14:
                parcel.getClass();
                return new UserTargetingInitData(parcel.readString(), parcel.readString(), parcel.readString());
            case 15:
                parcel.getClass();
                return new UserTargetingBottomSheetInitData(parcel.readInt() != 0 ? ebk.ui.user_targeting.state.a.valueOf(parcel.readString()) : null);
            case 16:
                parcel.getClass();
                return new SmsVerificationInitData(SmsVerificationTrackingDataObject.CREATOR.createFromParcel(parcel), parcel.readString());
            case 17:
                parcel.getClass();
                return new SmsVerificationTrackingDataObject(d.valueOf(parcel.readString()), parcel.readString());
            case 18:
                parcel.getClass();
                return new VIPInitData((Ad) parcel.readParcelable(VIPInitData.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, (VIPStartSource) parcel.readParcelable(VIPInitData.class.getClassLoader()), parcel.readString(), parcel.readString(), (UTMParameters) parcel.readParcelable(VIPInitData.class.getClassLoader()));
            case 19:
                parcel.getClass();
                return new VIPPreviewResult(parcel.readInt() != 0);
            case 20:
                parcel.getClass();
                return VIPStartSource.valueOf(parcel.readString());
            case 21:
                int iG4 = 0;
                parcel.getClass();
                int i6 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i6);
                while (iG4 != i6) {
                    iG4 = f.g(ConstructionUnitListInitData.class, parcel, arrayList5, iG4, 1);
                }
                return new ConstructionUnitListInitData(arrayList5);
            case 22:
                boolean z6 = false;
                parcel.getClass();
                Ad ad = (Ad) parcel.readParcelable(SendMessageToSellerInitData.class.getClassLoader());
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                if (parcel.readInt() != 0) {
                    z = false;
                    z6 = true;
                } else {
                    z = false;
                }
                return new SendMessageToSellerInitData(ad, string4, string5, z6, parcel.readInt() != 0 ? true : z, MakeOfferData.CREATOR.createFromParcel(parcel), ebk.ui.payment.d.valueOf(parcel.readString()));
            case 23:
                parcel.getClass();
                int i7 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i7);
                while (iF != i7) {
                    iF = f.g(LegalDisclaimerViewState.class, parcel, arrayList6, iF, 1);
                }
                int i8 = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i8);
                for (int i9 = 0; i9 != i8; i9++) {
                    linkedHashSet.add(Integer.valueOf(parcel.readInt()));
                }
                return new LegalDisclaimerViewState(arrayList6, linkedHashSet);
            case 24:
                parcel.getClass();
                return new ReplyReSellerSuccessDialogInitData(parcel.readString());
            case 25:
                parcel.getClass();
                parcel.readInt();
                return new WatchlistInitData();
            case 26:
                parcel.getClass();
                parcel.readInt();
                return new WatchlistCompareInfoInitData();
            case 27:
                parcel.getClass();
                i iVarValueOf = i.valueOf(parcel.readString());
                boolean z7 = false;
                String string6 = parcel.readString();
                if (parcel.readInt() != 0) {
                    z2 = false;
                    z7 = true;
                } else {
                    z2 = false;
                }
                int i10 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    z3 = z2;
                    i = i10;
                    z4 = true;
                } else {
                    z3 = z2;
                    i = i10;
                    z4 = z3;
                }
                if (parcel.readInt() != 0) {
                    z3 = true;
                }
                return new WebViewInitData(iVarValueOf, string6, z7, i, z4, z3);
            case 28:
                parcel.getClass();
                return new YouTubePlayerInitData(parcel.readString());
            default:
                parcel.getClass();
                return new InternalCampaign(parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new SelectAccountTypeInitData[i];
            case 1:
                return new SelectAccountTypeResult[i];
            case 2:
                return new ShoppingCartInitData[i];
            case 3:
                return new ShoppingCartResult[i];
            case 4:
                return new ShoppingCartProductItem[i];
            case 5:
                return new SimilarAdsStartSource[i];
            case 6:
                return new UserAdsFilterBottomSheetStartResult[i];
            case 7:
                return new UserAdsFilterInitData[i];
            case 8:
                return new UserAdsFilterInitDataNew[i];
            case 9:
                return new Dac7DataFormRedirectionInitData[i];
            case 10:
                return new ProfileInformationBottomSheetInitData[i];
            case 11:
                return new OldPublicProfileInitData[i];
            case 12:
                return new PublicProfileInitData[i];
            case 13:
                return new PublicProfileModelState[i];
            case 14:
                return new UserTargetingInitData[i];
            case 15:
                return new UserTargetingBottomSheetInitData[i];
            case 16:
                return new SmsVerificationInitData[i];
            case 17:
                return new SmsVerificationTrackingDataObject[i];
            case 18:
                return new VIPInitData[i];
            case 19:
                return new VIPPreviewResult[i];
            case 20:
                return new VIPStartSource[i];
            case 21:
                return new ConstructionUnitListInitData[i];
            case 22:
                return new SendMessageToSellerInitData[i];
            case 23:
                return new LegalDisclaimerViewState[i];
            case 24:
                return new ReplyReSellerSuccessDialogInitData[i];
            case 25:
                return new WatchlistInitData[i];
            case 26:
                return new WatchlistCompareInfoInitData[i];
            case 27:
                return new WebViewInitData[i];
            case 28:
                return new YouTubePlayerInitData[i];
            default:
                return new InternalCampaign[i];
        }
    }
}
