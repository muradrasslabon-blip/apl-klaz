package ebk.ui.preferences.settings.settings_and_help.about_us;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import ebk.core.tracking.meridian.tracking_models.MeridianSrpTrackingData;
import ebk.data.entities.models.location.SelectedLocation;
import ebk.data.entities.models.pro_package_details.ProPackageDetails;
import ebk.data.entities.models.product_safety.SafetyWarning;
import ebk.data.entities.models.product_safety.p;
import ebk.data.entities.models.tab_content.SearchEntry;
import ebk.ui.preferences.settings.settings_and_help.account_setting.AccountSettingInitData;
import ebk.ui.preferences.settings.settings_and_help.data_protection.DataProtectionInitData;
import ebk.ui.preferences.settings.settings_and_help.design.DesignSettingsInitData;
import ebk.ui.preferences.settings.settings_and_help.help_and_feedback.HelpAndFeedbackInitData;
import ebk.ui.preferences.settings.settings_and_help.notifications.NotificationsInitData;
import ebk.ui.preferences.settings.settings_and_help.payment_settings.PaymentSettingsInitData;
import ebk.ui.preferences.settings.settings_and_help.payment_settings.change_iban.model.ChangeIbanBottomSheetInitData;
import ebk.ui.preferences.settings.settings_and_help.profile_information.ProfileInformationInitData;
import ebk.ui.preferences.settings.settings_and_help.returns_warranty.returns.ReturnsSettingsInitData;
import ebk.ui.preferences.settings.settings_and_help.returns_warranty.returns.return_condition.ReturnConditionInitData;
import ebk.ui.preferences.settings.settings_and_help.returns_warranty.returns.return_condition.ReturnConditionPayload;
import ebk.ui.preferences.settings.settings_and_help.returns_warranty.returns.return_condition.state.f;
import ebk.ui.pro_features.ProFeaturesBottomSheetInitData;
import ebk.ui.pro_features.state.ProFeaturesModelState;
import ebk.ui.product_safety.ProductSafetyInitData;
import ebk.ui.product_safety.ProductSafetyPayload;
import ebk.ui.product_safety.ProductSafetyReturnData;
import ebk.ui.product_safety.search_manufacturer.SearchManufacturerInitData;
import ebk.ui.product_safety.search_manufacturer.SearchManufacturerReturnData;
import ebk.ui.product_safety.state.AttachmentInfo;
import ebk.ui.product_safety.state.ManufacturerInfo;
import ebk.ui.product_safety.warnings.ProductWarningsInitData;
import ebk.ui.product_safety.warnings.ProductWarningsReturnData;
import ebk.ui.rate_app.state.RateAppModelState;
import ebk.ui.search2.re_search_entry.RealEstateSearchEntryInitData;
import ebk.ui.search2.re_search_entry.state.RealEstateSearchEntryModelState;
import ebk.ui.search2.srp.custom_views.refine.SRPRefineBottomSheetInitData;
import ebk.ui.search2.srp.custom_views.sort_hint.SRPSortInfoInitData;
import ebk.ui.search2.srp.entities.OverridableDatum;
import ebk.ui.search2.srp.entities.SRPQueryData;
import ebk.ui.search2.srp.entities.b0;
import ebk.ui.search2.srp.entities.g;
import ebk.ui.search2.srp.entities.v0;
import ebk.ui.search2.suggestions.SearchSuggestionsInitData;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ e(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Boolean bool;
        f fVar;
        boolean z;
        ebk.ui.preferences.settings.settings_and_help.returns_warranty.returns.return_condition.state.c cVar;
        Boolean boolValueOf;
        Integer num;
        SearchEntry searchEntry;
        boolean z2;
        int iF = 0;
        int iF2 = 0;
        int iF3 = 0;
        switch (this.a) {
            case 0:
                parcel.getClass();
                parcel.readInt();
                return new AboutUsInitData();
            case 1:
                parcel.getClass();
                parcel.readInt();
                return new AccountSettingInitData();
            case 2:
                parcel.getClass();
                parcel.readInt();
                return new DataProtectionInitData();
            case 3:
                parcel.getClass();
                parcel.readInt();
                return new DesignSettingsInitData();
            case 4:
                parcel.getClass();
                return new HelpAndFeedbackInitData(ebk.core.tracking.meridian.constants.f.valueOf(parcel.readString()));
            case 5:
                parcel.getClass();
                parcel.readInt();
                return new NotificationsInitData();
            case 6:
                parcel.getClass();
                parcel.readInt();
                return new PaymentSettingsInitData();
            case 7:
                parcel.getClass();
                parcel.readInt();
                return ChangeIbanBottomSheetInitData.a;
            case 8:
                parcel.getClass();
                parcel.readInt();
                return new ProfileInformationInitData();
            case 9:
                parcel.getClass();
                parcel.readInt();
                return ReturnsSettingsInitData.a;
            case 10:
                parcel.getClass();
                return new ReturnConditionInitData(parcel.readInt() == 0 ? null : ReturnConditionPayload.CREATOR.createFromParcel(parcel));
            case 11:
                parcel.getClass();
                f fVarValueOf = parcel.readInt() == 0 ? null : f.valueOf(parcel.readString());
                ebk.ui.preferences.settings.settings_and_help.returns_warranty.returns.return_condition.state.c cVarValueOf = parcel.readInt() == 0 ? null : ebk.ui.preferences.settings.settings_and_help.returns_warranty.returns.return_condition.state.c.valueOf(parcel.readString());
                String string = parcel.readString();
                if (parcel.readInt() != 0) {
                    bool = null;
                    fVar = fVarValueOf;
                    z = true;
                } else {
                    bool = null;
                    fVar = fVarValueOf;
                    z = false;
                }
                if (parcel.readInt() == 0) {
                    cVar = cVarValueOf;
                    boolValueOf = bool;
                } else {
                    cVar = cVarValueOf;
                    boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                }
                return new ReturnConditionPayload(fVar, cVar, string, z, boolValueOf);
            case 12:
                parcel.getClass();
                parcel.readInt();
                return new ProFeaturesBottomSheetInitData();
            case 13:
                parcel.getClass();
                return new ProFeaturesModelState(parcel.readInt() != 0, parcel.readInt() != 0 ? ProPackageDetails.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readInt() != 0);
            case 14:
                parcel.getClass();
                return new ProductSafetyInitData(parcel.readString(), parcel.readInt() != 0 ? ProductSafetyPayload.CREATOR.createFromParcel(parcel) : null);
            case 15:
                parcel.getClass();
                String string2 = parcel.readString();
                ManufacturerInfo manufacturerInfoCreateFromParcel = parcel.readInt() != 0 ? ManufacturerInfo.CREATOR.createFromParcel(parcel) : null;
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                int iF4 = 0;
                while (iF4 != i) {
                    iF4 = androidx.room.coroutines.f.f(SafetyWarning.CREATOR, parcel, arrayList, iF4, 1);
                }
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                while (iF3 != i2) {
                    iF3 = androidx.room.coroutines.f.f(AttachmentInfo.CREATOR, parcel, arrayList2, iF3, 1);
                }
                return new ProductSafetyPayload(string2, manufacturerInfoCreateFromParcel, arrayList, arrayList2);
            case 16:
                parcel.getClass();
                return new ProductSafetyReturnData(parcel.readInt() != 0 ? ProductSafetyPayload.CREATOR.createFromParcel(parcel) : null);
            case 17:
                parcel.getClass();
                return new SearchManufacturerInitData(parcel.readString());
            case 18:
                parcel.getClass();
                return new SearchManufacturerReturnData(ManufacturerInfo.CREATOR.createFromParcel(parcel));
            case 19:
                parcel.getClass();
                return new AttachmentInfo(p.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), (Uri) parcel.readParcelable(AttachmentInfo.class.getClassLoader()), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
            case 20:
                parcel.getClass();
                return new ManufacturerInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
            case 21:
                parcel.getClass();
                String string3 = parcel.readString();
                int i3 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i3);
                while (iF2 != i3) {
                    iF2 = androidx.room.coroutines.f.f(SafetyWarning.CREATOR, parcel, arrayList3, iF2, 1);
                }
                return new ProductWarningsInitData(string3, arrayList3);
            case 22:
                parcel.getClass();
                int i4 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i4);
                while (iF != i4) {
                    iF = androidx.room.coroutines.f.f(SafetyWarning.CREATOR, parcel, arrayList4, iF, 1);
                }
                return new ProductWarningsReturnData(arrayList4);
            case 23:
                parcel.getClass();
                return new RateAppModelState(parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
            case 24:
                parcel.getClass();
                return new RealEstateSearchEntryInitData(parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
            case 25:
                parcel.getClass();
                SearchEntry searchEntry2 = (SearchEntry) parcel.readParcelable(RealEstateSearchEntryModelState.class.getClassLoader());
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                Integer numValueOf2 = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                SelectedLocation selectedLocation = (SelectedLocation) parcel.readParcelable(RealEstateSearchEntryModelState.class.getClassLoader());
                if (parcel.readInt() != 0) {
                    num = numValueOf2;
                    searchEntry = searchEntry2;
                    z2 = true;
                } else {
                    num = numValueOf2;
                    searchEntry = searchEntry2;
                    z2 = false;
                }
                return new RealEstateSearchEntryModelState(searchEntry, numValueOf, num, selectedLocation, z2);
            case 26:
                parcel.getClass();
                parcel.readInt();
                return new SRPRefineBottomSheetInitData();
            case 27:
                parcel.getClass();
                return new SRPSortInfoInitData(parcel.readInt() != 0, parcel.readInt() != 0);
            case 28:
                parcel.getClass();
                Parcelable.Creator<OverridableDatum<?>> creator = OverridableDatum.CREATOR;
                OverridableDatum<?> overridableDatumCreateFromParcel = creator.createFromParcel(parcel);
                OverridableDatum<?> overridableDatumCreateFromParcel2 = creator.createFromParcel(parcel);
                OverridableDatum<?> overridableDatumCreateFromParcel3 = creator.createFromParcel(parcel);
                String string4 = parcel.readString();
                int i5 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                int i7 = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readString());
                }
                return new SRPQueryData(overridableDatumCreateFromParcel, overridableDatumCreateFromParcel2, overridableDatumCreateFromParcel3, string4, linkedHashMap, linkedHashMap2, OverridableDatum.CREATOR.createFromParcel(parcel), b0.valueOf(parcel.readString()), SelectedLocation.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, g.valueOf(parcel.readString()), v0.valueOf(parcel.readString()));
            default:
                parcel.getClass();
                return new SearchSuggestionsInitData(parcel.readInt() != 0 ? ebk.core.tracking.meridian.constants.f.valueOf(parcel.readString()) : null, (MeridianSrpTrackingData) parcel.readParcelable(SearchSuggestionsInitData.class.getClassLoader()), (SRPQueryData) parcel.readParcelable(SearchSuggestionsInitData.class.getClassLoader()));
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new AboutUsInitData[i];
            case 1:
                return new AccountSettingInitData[i];
            case 2:
                return new DataProtectionInitData[i];
            case 3:
                return new DesignSettingsInitData[i];
            case 4:
                return new HelpAndFeedbackInitData[i];
            case 5:
                return new NotificationsInitData[i];
            case 6:
                return new PaymentSettingsInitData[i];
            case 7:
                return new ChangeIbanBottomSheetInitData[i];
            case 8:
                return new ProfileInformationInitData[i];
            case 9:
                return new ReturnsSettingsInitData[i];
            case 10:
                return new ReturnConditionInitData[i];
            case 11:
                return new ReturnConditionPayload[i];
            case 12:
                return new ProFeaturesBottomSheetInitData[i];
            case 13:
                return new ProFeaturesModelState[i];
            case 14:
                return new ProductSafetyInitData[i];
            case 15:
                return new ProductSafetyPayload[i];
            case 16:
                return new ProductSafetyReturnData[i];
            case 17:
                return new SearchManufacturerInitData[i];
            case 18:
                return new SearchManufacturerReturnData[i];
            case 19:
                return new AttachmentInfo[i];
            case 20:
                return new ManufacturerInfo[i];
            case 21:
                return new ProductWarningsInitData[i];
            case 22:
                return new ProductWarningsReturnData[i];
            case 23:
                return new RateAppModelState[i];
            case 24:
                return new RealEstateSearchEntryInitData[i];
            case 25:
                return new RealEstateSearchEntryModelState[i];
            case 26:
                return new SRPRefineBottomSheetInitData[i];
            case 27:
                return new SRPSortInfoInitData[i];
            case 28:
                return new SRPQueryData[i];
            default:
                return new SearchSuggestionsInitData[i];
        }
    }
}
