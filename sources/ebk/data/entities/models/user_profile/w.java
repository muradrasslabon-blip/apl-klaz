package ebk.data.entities.models.user_profile;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.ad.Ad;
import ebk.data.entities.models.ad.k7;
import ebk.data.entities.models.virtual_staging.VirtualStyle;
import ebk.data.entities.models.virtual_staging.VirtualStyleData;
import ebk.data.entities.models.virtual_staging.VirtualStylesCollection;
import ebk.data.entities.responses.postAdSuggestion.Condition;
import ebk.design.android.custom_views.form_controls.FormInputBaseState;
import ebk.design.android.custom_views.form_controls.select_field_view.FormSelectFieldViewState;
import ebk.ui.ad_comparison.AdComparisonInitData;
import ebk.ui.ad_comparison.AdComparisonModelState;
import ebk.ui.ad_free_subscription.landing.AdFreeSubscriptionLandingInitData;
import ebk.ui.ad_free_subscription.subscription.AdFreeSubscriptionInitData;
import ebk.ui.ad_free_subscription.subscription.state.AdFreeSubscriptionViewModelState;
import ebk.ui.adp.ADPInitData;
import ebk.ui.article_page.ArticlePageInitData;
import ebk.ui.auth.authentication.AuthenticationInitData;
import ebk.ui.auth.authentication.account_selection_bottom_sheet.AccountSelectionBottomSheetInitData;
import ebk.ui.auth.authentication.state.AuthError;
import ebk.ui.contact.ContactEligibility;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ w(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayList = null;
        int iF = 0;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new InvoiceAddress(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 1:
                parcel.getClass();
                return new PostAdConstraints(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
            case 2:
                parcel.getClass();
                return new PublicUserProfile(parcel.readString(), parcel.readString(), parcel.readString(), k7.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Time.CREATOR.createFromParcel(parcel), UserProfileCounters.CREATOR.createFromParcel(parcel), GaUserAccountType.CREATOR.createFromParcel(parcel), UserProfileRatings.CREATOR.createFromParcel(parcel), UserBadgesApiModel.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : TrackingData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? BizBranding.CREATOR.createFromParcel(parcel) : null);
            case 3:
                parcel.getClass();
                return new SessionCapabilities(parcel.readInt() != 0);
            case 4:
                parcel.getClass();
                return new Time(parcel.readString());
            case 5:
                parcel.getClass();
                return new TrackingData(parcel.readString());
            case 6:
                parcel.getClass();
                return new UserAddress(parcel.readInt() != 0 ? UserLocationModel.CREATOR.createFromParcel(parcel) : null, parcel.readString());
            case 7:
                parcel.getClass();
                return new UserBadge(m0.valueOf(parcel.readString()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
            case 8:
                parcel.getClass();
                if (parcel.readInt() != 0) {
                    int i = parcel.readInt();
                    arrayList = new ArrayList(i);
                    int iF2 = 0;
                    while (iF2 != i) {
                        iF2 = androidx.room.coroutines.f.f(UserBadge.CREATOR, parcel, arrayList, iF2, 1);
                    }
                }
                return new UserBadgesApiModel(arrayList);
            case 9:
                parcel.getClass();
                return new UserLocationModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 10:
                parcel.getClass();
                return new UserPreferences(parcel.readInt() == 0 ? null : UserAddress.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), k7.valueOf(parcel.readString()), parcel.readString(), PostAdConstraints.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? InvoiceAddress.CREATOR.createFromParcel(parcel) : null);
            case 11:
                parcel.getClass();
                return new UserProfile(parcel.readString(), a.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Time.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), UserPreferences.CREATOR.createFromParcel(parcel), UserProfileCounters.CREATOR.createFromParcel(parcel), UserProfileRatings.CREATOR.createFromParcel(parcel), UserBadgesApiModel.CREATOR.createFromParcel(parcel), BizStatus.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : BizBranding.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? TrackingData.CREATOR.createFromParcel(parcel) : null, SessionCapabilities.CREATOR.createFromParcel(parcel));
            case 12:
                parcel.getClass();
                return new UserProfileCounters(parcel.readInt(), parcel.readInt(), parcel.readInt());
            case 13:
                parcel.getClass();
                return new UserProfileRatings(parcel.readDouble());
            case 14:
                parcel.getClass();
                return new VirtualStyle(parcel.readString(), parcel.readString());
            case 15:
                int iF3 = 0;
                parcel.getClass();
                String string = parcel.readString();
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                while (iF3 != i2) {
                    iF3 = androidx.room.coroutines.f.f(VirtualStyle.CREATOR, parcel, arrayList2, iF3, 1);
                }
                return new VirtualStyleData(string, kotlin.d.i(arrayList2));
            case 16:
                parcel.getClass();
                int i3 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i3);
                while (iF != i3) {
                    iF = androidx.room.coroutines.f.f(VirtualStyleData.CREATOR, parcel, arrayList3, iF, 1);
                }
                return new VirtualStylesCollection(kotlin.d.i(arrayList3));
            case 17:
                parcel.getClass();
                return new Condition(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 18:
                parcel.getClass();
                return new FormInputBaseState(parcel.readParcelable(FormInputBaseState.class.getClassLoader()), parcel.readParcelable(FormInputBaseState.class.getClassLoader()), parcel.readInt() != 0);
            case 19:
                parcel.getClass();
                return new FormSelectFieldViewState(parcel.readParcelable(FormSelectFieldViewState.class.getClassLoader()), parcel.readString());
            case 20:
                parcel.getClass();
                int i4 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i4);
                while (iF != i4) {
                    iF = androidx.room.coroutines.f.g(AdComparisonInitData.class, parcel, arrayList4, iF, 1);
                }
                return new AdComparisonInitData(arrayList4);
            case 21:
                parcel.getClass();
                int i5 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i5);
                while (iF != i5) {
                    iF = androidx.room.coroutines.f.f(Ad.CREATOR, parcel, arrayList5, iF, 1);
                }
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                int i6 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    linkedHashMap.put(parcel.readString(), ContactEligibility.CREATOR.createFromParcel(parcel));
                }
                return new AdComparisonModelState(arrayList5, string2, string3, linkedHashMap);
            case 22:
                parcel.getClass();
                parcel.readInt();
                return AdFreeSubscriptionLandingInitData.a;
            case 23:
                parcel.getClass();
                return new AdFreeSubscriptionInitData(ebk.ui.ad_free_subscription.subscription.d.valueOf(parcel.readString()));
            case 24:
                parcel.getClass();
                return new AdFreeSubscriptionViewModelState(parcel.readString(), ebk.ui.ad_free_subscription.subscription.d.valueOf(parcel.readString()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
            case 25:
                parcel.getClass();
                return new ADPInitData((de.kleinanzeigen.liberty.model.b) parcel.readValue(ADPInitData.class.getClassLoader()), parcel.readString(), parcel.readString());
            case 26:
                parcel.getClass();
                return new ArticlePageInitData(ebk.ui.article_page.e.valueOf(parcel.readString()));
            case 27:
                parcel.getClass();
                return new AuthenticationInitData(ebk.ui.auth.authentication.d.valueOf(parcel.readString()), ebk.ui.auth.authentication.c.valueOf(parcel.readString()), (Intent) parcel.readParcelable(AuthenticationInitData.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            case 28:
                parcel.getClass();
                parcel.readInt();
                return new AccountSelectionBottomSheetInitData();
            default:
                parcel.getClass();
                return new AuthError(parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new InvoiceAddress[i];
            case 1:
                return new PostAdConstraints[i];
            case 2:
                return new PublicUserProfile[i];
            case 3:
                return new SessionCapabilities[i];
            case 4:
                return new Time[i];
            case 5:
                return new TrackingData[i];
            case 6:
                return new UserAddress[i];
            case 7:
                return new UserBadge[i];
            case 8:
                return new UserBadgesApiModel[i];
            case 9:
                return new UserLocationModel[i];
            case 10:
                return new UserPreferences[i];
            case 11:
                return new UserProfile[i];
            case 12:
                return new UserProfileCounters[i];
            case 13:
                return new UserProfileRatings[i];
            case 14:
                return new VirtualStyle[i];
            case 15:
                return new VirtualStyleData[i];
            case 16:
                return new VirtualStylesCollection[i];
            case 17:
                return new Condition[i];
            case 18:
                return new FormInputBaseState[i];
            case 19:
                return new FormSelectFieldViewState[i];
            case 20:
                return new AdComparisonInitData[i];
            case 21:
                return new AdComparisonModelState[i];
            case 22:
                return new AdFreeSubscriptionLandingInitData[i];
            case 23:
                return new AdFreeSubscriptionInitData[i];
            case 24:
                return new AdFreeSubscriptionViewModelState[i];
            case 25:
                return new ADPInitData[i];
            case 26:
                return new ArticlePageInitData[i];
            case 27:
                return new AuthenticationInitData[i];
            case 28:
                return new AccountSelectionBottomSheetInitData[i];
            default:
                return new AuthError[i];
        }
    }
}
