package ebk.ui.post_ad;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.Article;
import ebk.data.entities.models.AttributeMetadata;
import ebk.data.entities.models.CapiError;
import ebk.data.entities.models.Category;
import ebk.data.entities.models.JsonBasedCategoryMetadata;
import ebk.data.entities.models.ad.Ad;
import ebk.data.entities.models.ad.a8;
import ebk.data.entities.models.ad.shipping.ShippingOptionSizeGroup;
import ebk.data.entities.models.ad.u0;
import ebk.data.entities.models.bundle.BundleDomain;
import ebk.data.entities.models.user_profile.UserProfile;
import ebk.data.entities.responses.postAdSuggestion.Condition;
import ebk.ui.post_ad.ad_capping_dialog.AdCappingDialogInitData;
import ebk.ui.post_ad.bundle.BundleSelectionInitData;
import ebk.ui.post_ad.category_alerts.CategoryAlertInitialData;
import ebk.ui.post_ad.custom_views.bumpup_bottom_sheet.BumpUpBottomSheetInitData;
import ebk.ui.post_ad.custom_views.category_picker.CategoryPickerInitData;
import ebk.ui.post_ad.custom_views.category_picker.CategoryPickerResult;
import ebk.ui.post_ad.custom_views.date_picker.PostAdDatePickerOptionsInitData;
import ebk.ui.post_ad.custom_views.date_picker.PostAdDatePickerResult;
import ebk.ui.post_ad.custom_views.hint_bottom_sheet.HintBottomSheetInitData;
import ebk.ui.post_ad.custom_views.options_picker.OptionsPickerInitData;
import ebk.ui.post_ad.custom_views.options_picker.OptionsPickerResult;
import ebk.ui.post_ad.custom_views.shipping_option_picker.ShippingOptionsPickerInitData;
import ebk.ui.post_ad.custom_views.shipping_option_picker.ShippingOptionsResult;
import ebk.ui.post_ad.drafts.DraftImage;
import ebk.ui.post_ad.drafts.DraftShippingOption;
import ebk.ui.post_ad.drafts.FallbackDisplayInfo;
import ebk.ui.post_ad.drafts.PostAdDraft;
import ebk.ui.post_ad.entities.CategoryPath;
import ebk.ui.post_ad.entities.SelectedAttribute;
import ebk.ui.post_ad.entities.SelectedShippingOption;
import ebk.ui.post_ad.post_ad_fill_user_profile.PostAdFillUserProfileInitData;
import ebk.ui.post_ad.post_ad_fill_user_profile.PostAdFillUserProfileResultData;
import ebk.ui.post_ad.user_profile.PostAdUserProfileActivityInitData;
import ebk.ui.post_ad.user_profile.PostAdUserProfileResultData;
import ebk.ui.preferences.settings.SettingsAndHelpInitData;
import ebk.ui.preferences.settings.ad_free_subscription_settings.AdFreeSubscriptionSettingsInitData;
import ebk.ui.preferences.settings.change_phone.SmsVerificationChangePhoneInitData;
import ebk.ui.preferences.settings.change_phone.state.SmsVerificationChangePhoneModelState;
import ebk.ui.preferences.settings.delete_account.DeleteAccountInitData;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ a(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayList = null;
        int iF = 0;
        int iF2 = 0;
        int iF3 = 0;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new EditDraftResult$Success(PostAdDraft.CREATOR.createFromParcel(parcel));
            case 1:
                int iG = 0;
                parcel.getClass();
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                ebk.core.tracking.meridian.constants.f fVarValueOf = ebk.core.tracking.meridian.constants.f.valueOf(parcel.readString());
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                while (iG != i) {
                    iG = androidx.room.coroutines.f.g(PostAdInitData.class, parcel, arrayList2, iG, 1);
                }
                return new PostAdInitData(string, string2, string3, fVarValueOf, arrayList2);
            case 2:
                parcel.getClass();
                parcel.readInt();
                return new AdCappingDialogInitData();
            case 3:
                parcel.getClass();
                int i2 = parcel.readInt();
                int i3 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i3);
                while (iF != i3) {
                    iF = androidx.room.coroutines.f.f(BundleDomain.CREATOR, parcel, arrayList3, iF, 1);
                }
                return new BundleSelectionInitData(i2, arrayList3, (Ad) parcel.readParcelable(BundleSelectionInitData.class.getClassLoader()), parcel.readString(), parcel.readInt());
            case 4:
                parcel.getClass();
                return new CategoryAlertInitialData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 5:
                parcel.getClass();
                return new BumpUpBottomSheetInitData((Article) parcel.readParcelable(BumpUpBottomSheetInitData.class.getClassLoader()));
            case 6:
                parcel.getClass();
                return new CategoryPickerInitData(parcel.readString(), (CategoryPath) parcel.readParcelable(CategoryPickerInitData.class.getClassLoader()));
            case 7:
                int iG2 = 0;
                parcel.getClass();
                CategoryPath categoryPath = (CategoryPath) parcel.readParcelable(CategoryPickerResult.class.getClassLoader());
                int i4 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i4);
                int iG3 = 0;
                while (iG3 != i4) {
                    iG3 = androidx.room.coroutines.f.g(CategoryPickerResult.class, parcel, arrayList4, iG3, 1);
                }
                int i5 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i5);
                while (iG2 != i5) {
                    iG2 = androidx.room.coroutines.f.g(CategoryPickerResult.class, parcel, arrayList5, iG2, 1);
                }
                return new CategoryPickerResult(categoryPath, arrayList4, arrayList5, (JsonBasedCategoryMetadata) parcel.readParcelable(CategoryPickerResult.class.getClassLoader()), parcel.readInt());
            case 8:
                parcel.getClass();
                return new PostAdDatePickerOptionsInitData((SelectedAttribute) parcel.readParcelable(PostAdDatePickerOptionsInitData.class.getClassLoader()));
            case 9:
                parcel.getClass();
                return new PostAdDatePickerResult(parcel.readInt(), parcel.readInt());
            case 10:
                parcel.getClass();
                return new HintBottomSheetInitData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 11:
                parcel.getClass();
                String string4 = parcel.readString();
                boolean z = parcel.readInt() != 0;
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                boolean z2 = z;
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                String string5 = parcel.readString();
                if (parcel.readInt() != 0) {
                    int i6 = parcel.readInt();
                    ArrayList arrayList6 = new ArrayList(i6);
                    int iF4 = 0;
                    while (iF4 != i6) {
                        iF4 = androidx.room.coroutines.f.f(Condition.CREATOR, parcel, arrayList6, iF4, 1);
                    }
                    arrayList = arrayList6;
                }
                return new OptionsPickerInitData(string4, z2, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, string5, arrayList, parcel.readInt() != 0);
            case 12:
                parcel.getClass();
                return new OptionsPickerResult(parcel.readString());
            case 13:
                parcel.getClass();
                int iF5 = 0;
                String string6 = parcel.readString();
                int i7 = parcel.readInt();
                ArrayList arrayList7 = new ArrayList(i7);
                int iG4 = 0;
                while (iG4 != i7) {
                    iG4 = androidx.room.coroutines.f.g(ShippingOptionsPickerInitData.class, parcel, arrayList7, iG4, 1);
                }
                int i8 = parcel.readInt();
                ArrayList arrayList8 = new ArrayList(i8);
                while (iF5 != i8) {
                    iF5 = androidx.room.coroutines.f.f(ShippingOptionSizeGroup.CREATOR, parcel, arrayList8, iF5, 1);
                }
                return new ShippingOptionsPickerInitData(string6, arrayList7, arrayList8, parcel.readString(), (SelectedShippingOption) parcel.readParcelable(ShippingOptionsPickerInitData.class.getClassLoader()), (Ad) parcel.readParcelable(ShippingOptionsPickerInitData.class.getClassLoader()));
            case 14:
                parcel.getClass();
                return new ShippingOptionsResult((SelectedShippingOption) parcel.readParcelable(ShippingOptionsResult.class.getClassLoader()));
            case 15:
                parcel.getClass();
                return new DraftImage(parcel.readString(), parcel.readString());
            case 16:
                parcel.getClass();
                return new DraftShippingOption(parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
            case 17:
                parcel.getClass();
                return new FallbackDisplayInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 18:
                parcel.getClass();
                String string7 = parcel.readString();
                u0 u0VarValueOf = parcel.readInt() == 0 ? null : u0.valueOf(parcel.readString());
                String string8 = parcel.readString();
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                int i9 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i9);
                for (int i10 = 0; i10 != i9; i10++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                String string9 = parcel.readString();
                int i11 = parcel.readInt();
                ArrayList arrayList9 = new ArrayList(i11);
                int iF6 = 0;
                while (iF6 != i11) {
                    iF6 = androidx.room.coroutines.f.f(DraftShippingOption.CREATOR, parcel, arrayList9, iF6, 1);
                }
                String string10 = parcel.readString();
                a8 a8VarValueOf = parcel.readInt() == 0 ? null : a8.valueOf(parcel.readString());
                Boolean boolValueOf = parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null;
                int i12 = parcel.readInt();
                ArrayList arrayList10 = new ArrayList(i12);
                while (iF3 != i12) {
                    iF3 = androidx.room.coroutines.f.f(DraftImage.CREATOR, parcel, arrayList10, iF3, 1);
                }
                return new PostAdDraft(string7, u0VarValueOf, string8, numValueOf, linkedHashMap, string9, arrayList9, string10, a8VarValueOf, boolValueOf, arrayList10, parcel.readString(), (Date) parcel.readSerializable());
            case 19:
                parcel.getClass();
                Category categoryCreateFromParcel = parcel.readInt() == 0 ? null : Category.CREATOR.createFromParcel(parcel);
                Category categoryCreateFromParcel2 = parcel.readInt() != 0 ? Category.CREATOR.createFromParcel(parcel) : null;
                int i13 = parcel.readInt();
                ArrayList arrayList11 = new ArrayList(i13);
                while (iF2 != i13) {
                    iF2 = androidx.room.coroutines.f.f(SelectedAttribute.CREATOR, parcel, arrayList11, iF2, 1);
                }
                return new CategoryPath(categoryCreateFromParcel, categoryCreateFromParcel2, arrayList11);
            case 20:
                parcel.getClass();
                return new SelectedAttribute(AttributeMetadata.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
            case 21:
                parcel.getClass();
                int i14 = parcel.readInt();
                ArrayList arrayList12 = new ArrayList(i14);
                int iF7 = 0;
                while (iF7 != i14) {
                    iF7 = androidx.room.coroutines.f.f(CapiError.CREATOR, parcel, arrayList12, iF7, 1);
                }
                return new PostAdFillUserProfileInitData(arrayList12, (Ad) parcel.readParcelable(PostAdFillUserProfileInitData.class.getClassLoader()), (UserProfile) parcel.readParcelable(PostAdFillUserProfileInitData.class.getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0);
            case 22:
                parcel.getClass();
                int i15 = parcel.readInt();
                ArrayList arrayList13 = new ArrayList(i15);
                int iF8 = 0;
                while (iF8 != i15) {
                    iF8 = androidx.room.coroutines.f.f(CapiError.CREATOR, parcel, arrayList13, iF8, 1);
                }
                return new PostAdFillUserProfileResultData(arrayList13, (UserProfile) parcel.readParcelable(PostAdFillUserProfileResultData.class.getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0);
            case 23:
                parcel.getClass();
                int i16 = parcel.readInt();
                ArrayList arrayList14 = new ArrayList(i16);
                int iF9 = 0;
                while (iF9 != i16) {
                    iF9 = androidx.room.coroutines.f.f(CapiError.CREATOR, parcel, arrayList14, iF9, 1);
                }
                return new PostAdUserProfileActivityInitData(arrayList14, (UserProfile) parcel.readParcelable(PostAdUserProfileActivityInitData.class.getClassLoader()), parcel.readInt() != 0, (Ad) parcel.readParcelable(PostAdUserProfileActivityInitData.class.getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
            case 24:
                parcel.getClass();
                int i17 = parcel.readInt();
                ArrayList arrayList15 = new ArrayList(i17);
                int iF10 = 0;
                while (iF10 != i17) {
                    iF10 = androidx.room.coroutines.f.f(CapiError.CREATOR, parcel, arrayList15, iF10, 1);
                }
                return new PostAdUserProfileResultData(arrayList15, (UserProfile) parcel.readParcelable(PostAdUserProfileResultData.class.getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
            case 25:
                parcel.getClass();
                parcel.readInt();
                return SettingsAndHelpInitData.a;
            case 26:
                parcel.getClass();
                parcel.readInt();
                return new AdFreeSubscriptionSettingsInitData();
            case 27:
                parcel.getClass();
                return new SmsVerificationChangePhoneInitData(ebk.ui.verification.entities.d.valueOf(parcel.readString()), parcel.readString());
            case 28:
                parcel.getClass();
                return new SmsVerificationChangePhoneModelState(ebk.ui.verification.entities.d.valueOf(parcel.readString()), parcel.readString());
            default:
                parcel.getClass();
                parcel.readInt();
                return new DeleteAccountInitData();
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new EditDraftResult$Success[i];
            case 1:
                return new PostAdInitData[i];
            case 2:
                return new AdCappingDialogInitData[i];
            case 3:
                return new BundleSelectionInitData[i];
            case 4:
                return new CategoryAlertInitialData[i];
            case 5:
                return new BumpUpBottomSheetInitData[i];
            case 6:
                return new CategoryPickerInitData[i];
            case 7:
                return new CategoryPickerResult[i];
            case 8:
                return new PostAdDatePickerOptionsInitData[i];
            case 9:
                return new PostAdDatePickerResult[i];
            case 10:
                return new HintBottomSheetInitData[i];
            case 11:
                return new OptionsPickerInitData[i];
            case 12:
                return new OptionsPickerResult[i];
            case 13:
                return new ShippingOptionsPickerInitData[i];
            case 14:
                return new ShippingOptionsResult[i];
            case 15:
                return new DraftImage[i];
            case 16:
                return new DraftShippingOption[i];
            case 17:
                return new FallbackDisplayInfo[i];
            case 18:
                return new PostAdDraft[i];
            case 19:
                return new CategoryPath[i];
            case 20:
                return new SelectedAttribute[i];
            case 21:
                return new PostAdFillUserProfileInitData[i];
            case 22:
                return new PostAdFillUserProfileResultData[i];
            case 23:
                return new PostAdUserProfileActivityInitData[i];
            case 24:
                return new PostAdUserProfileResultData[i];
            case 25:
                return new SettingsAndHelpInitData[i];
            case 26:
                return new AdFreeSubscriptionSettingsInitData[i];
            case 27:
                return new SmsVerificationChangePhoneInitData[i];
            case 28:
                return new SmsVerificationChangePhoneModelState[i];
            default:
                return new DeleteAccountInitData[i];
        }
    }
}
