package ebk.ui.common.text_input;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import ebk.core.tracking.meridian.constants.f;
import ebk.data.entities.models.ad.Ad;
import ebk.data.entities.models.ad.ExtendAdStatus;
import ebk.data.entities.models.location.SelectedLocation;
import ebk.data.entities.models.user_profile.GaUserAccountType;
import ebk.ui.cont_features.ContinuousFeatureType;
import ebk.ui.contact.ContactEligibility;
import ebk.ui.contact_form.CFInitData;
import ebk.ui.custom_views.datepicker2.DatePickerDialogInitData;
import ebk.ui.custom_views.datepicker2.DatePickerDialogResult;
import ebk.ui.developer_options.main.DeveloperOptionsMainInitData;
import ebk.ui.dialogs.app_update.AppUpdateInitData;
import ebk.ui.dialogs.fraud_protection.FraudProtectionDialogInitData;
import ebk.ui.dialogs.permissions.PermissionsInitData;
import ebk.ui.fill_invoice_address.FillInvoiceAddressInitData;
import ebk.ui.fill_invoice_address.FillInvoiceAddressResult;
import ebk.ui.flag.done.FlagDoneInitData;
import ebk.ui.flag.info.FlagInfoInitData;
import ebk.ui.flag.k;
import ebk.ui.flag.state.FlagModelState;
import ebk.ui.followers.FollowersInitData;
import ebk.ui.fullscreen_maps.FullscreenMapInitData;
import ebk.ui.fullscreen_maps.MapMarkerInformation;
import ebk.ui.help.customer_support.CustomerSupportActivityInitData;
import ebk.ui.help.customer_support.category_bottom_sheet.CustomerSupportBottomSheetAction;
import ebk.ui.help.customer_support.category_bottom_sheet.CustomerSupportBottomSheetInitData;
import ebk.ui.help.customer_support.document_rename.CustomerSupportDocumentRenameInitData;
import ebk.ui.help.gdpr.data_declaration_details.Gdpr2ConsentDataDeclarationDetailsInitData;
import ebk.ui.image_gallery.AdImageGalleryInitData;
import ebk.ui.image_gallery.state.AdImageGalleryModelState;
import ebk.ui.location2.select_location.SelectLocationInitData;
import ebk.ui.msgbox.messages.MessagesInitData;
import ebk.ui.msgbox.user_rating.block_user.BlockUserInitData;
import ebk.ui.my_ads.ad_actions_bottom_sheet.MyAdsAction;
import ebk.ui.my_ads.ad_actions_bottom_sheet.MyAdsActionsBottomSheetInitData;
import ebk.ui.my_ads.ad_actions_bottom_sheet.g;
import ebk.ui.my_ads.extension_fee.ExtensionFeeInitData;
import ebk.ui.payment.offer.MakeOfferData;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ d(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        ebk.ui.custom_views.datepicker2.a aVar;
        int iG = 0;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new GetTextInputResult(parcel.readString());
            case 1:
                parcel.getClass();
                return ContinuousFeatureType.valueOf(parcel.readString());
            case 2:
                boolean z3 = false;
                parcel.getClass();
                boolean z4 = parcel.readInt() != 0;
                if (parcel.readInt() != 0) {
                    z3 = true;
                }
                return new ContactEligibility(z4, z3);
            case 3:
                boolean z5 = false;
                parcel.getClass();
                Ad ad = (Ad) parcel.readParcelable(CFInitData.class.getClassLoader());
                String string = parcel.readString();
                String string2 = parcel.readString();
                if (parcel.readInt() != 0) {
                    z = false;
                    z5 = true;
                } else {
                    z = false;
                }
                return new CFInitData(ad, string, string2, z5, parcel.readInt() != 0 ? true : z, MakeOfferData.CREATOR.createFromParcel(parcel), ebk.ui.payment.d.valueOf(parcel.readString()));
            case 4:
                parcel.getClass();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                ebk.ui.custom_views.datepicker2.a aVarValueOf = ebk.ui.custom_views.datepicker2.a.valueOf(parcel.readString());
                if (parcel.readInt() != 0) {
                    aVar = aVarValueOf;
                    z2 = true;
                } else {
                    z2 = false;
                    aVar = aVarValueOf;
                }
                return new DatePickerDialogInitData(string3, string4, string5, string6, aVar, z2);
            case 5:
                parcel.getClass();
                return new DatePickerDialogResult(parcel.readString());
            case 6:
                parcel.getClass();
                return new DeveloperOptionsMainInitData(parcel.readInt() != 0);
            case 7:
                parcel.getClass();
                return new AppUpdateInitData(parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            case 8:
                parcel.getClass();
                return new FraudProtectionDialogInitData((Ad) parcel.readParcelable(FraudProtectionDialogInitData.class.getClassLoader()), ebk.data.entities.models.messagebox.fraud_protection.c.valueOf(parcel.readString()));
            case 9:
                parcel.getClass();
                return new PermissionsInitData(parcel.readInt(), parcel.readInt());
            case 10:
                parcel.getClass();
                return new FillInvoiceAddressInitData((Ad) parcel.readParcelable(FillInvoiceAddressInitData.class.getClassLoader()));
            case 11:
                parcel.getClass();
                return new FillInvoiceAddressResult(parcel.readInt() != 0);
            case 12:
                parcel.getClass();
                return new FlagDoneInitData(k.valueOf(parcel.readString()), f.valueOf(parcel.readString()));
            case 13:
                parcel.getClass();
                return new FlagInfoInitData(k.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), f.valueOf(parcel.readString()));
            case 14:
                parcel.getClass();
                return new FlagModelState(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, ebk.ui.flag.state.d.valueOf(parcel.readString()));
            case 15:
                parcel.getClass();
                return new FollowersInitData(parcel.readString(), parcel.readInt() != 0);
            case 16:
                parcel.getClass();
                return new FullscreenMapInitData(MapMarkerInformation.CREATOR.createFromParcel(parcel), (Ad) parcel.readParcelable(FullscreenMapInitData.class.getClassLoader()), parcel.readInt() != 0);
            case 17:
                parcel.getClass();
                return new MapMarkerInformation(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readString(), parcel.readInt() != 0);
            case 18:
                parcel.getClass();
                return new CustomerSupportActivityInitData((GaUserAccountType) parcel.readParcelable(CustomerSupportActivityInitData.class.getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString());
            case 19:
                parcel.getClass();
                return new CustomerSupportBottomSheetInitData((CustomerSupportBottomSheetAction) parcel.readParcelable(CustomerSupportBottomSheetInitData.class.getClassLoader()));
            case 20:
                parcel.getClass();
                return new CustomerSupportDocumentRenameInitData(parcel.readString());
            case 21:
                parcel.getClass();
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                while (iG != i) {
                    iG = androidx.room.coroutines.f.g(Gdpr2ConsentDataDeclarationDetailsInitData.class, parcel, arrayList, iG, 1);
                }
                return new Gdpr2ConsentDataDeclarationDetailsInitData(arrayList);
            case 22:
                parcel.getClass();
                return new AdImageGalleryInitData(parcel.readInt(), (Ad) parcel.readParcelable(AdImageGalleryInitData.class.getClassLoader()));
            case 23:
                parcel.getClass();
                return new AdImageGalleryModelState((Ad) parcel.readParcelable(AdImageGalleryModelState.class.getClassLoader()), parcel.readInt(), parcel.readInt() != 0);
            case 24:
                parcel.getClass();
                return new SelectLocationInitData(ebk.ui.location2.picker.entities.c.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt() != 0, (SelectedLocation) parcel.readParcelable(SelectLocationInitData.class.getClassLoader()));
            case 25:
                parcel.getClass();
                return new MessagesInitData(parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString());
            case 26:
                parcel.getClass();
                return new BlockUserInitData(parcel.readString(), parcel.readString());
            case 27:
                parcel.getClass();
                return new MyAdsAction((CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readInt() != 0, g.valueOf(parcel.readString()), parcel.readInt() != 0);
            case 28:
                parcel.getClass();
                String string7 = parcel.readString();
                ExtendAdStatus extendAdStatusCreateFromParcel = ExtendAdStatus.CREATOR.createFromParcel(parcel);
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                while (iG != i2) {
                    iG = androidx.room.coroutines.f.f(MyAdsAction.CREATOR, parcel, arrayList2, iG, 1);
                }
                return new MyAdsActionsBottomSheetInitData(string7, extendAdStatusCreateFromParcel, arrayList2);
            default:
                parcel.getClass();
                return new ExtensionFeeInitData(parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new GetTextInputResult[i];
            case 1:
                return new ContinuousFeatureType[i];
            case 2:
                return new ContactEligibility[i];
            case 3:
                return new CFInitData[i];
            case 4:
                return new DatePickerDialogInitData[i];
            case 5:
                return new DatePickerDialogResult[i];
            case 6:
                return new DeveloperOptionsMainInitData[i];
            case 7:
                return new AppUpdateInitData[i];
            case 8:
                return new FraudProtectionDialogInitData[i];
            case 9:
                return new PermissionsInitData[i];
            case 10:
                return new FillInvoiceAddressInitData[i];
            case 11:
                return new FillInvoiceAddressResult[i];
            case 12:
                return new FlagDoneInitData[i];
            case 13:
                return new FlagInfoInitData[i];
            case 14:
                return new FlagModelState[i];
            case 15:
                return new FollowersInitData[i];
            case 16:
                return new FullscreenMapInitData[i];
            case 17:
                return new MapMarkerInformation[i];
            case 18:
                return new CustomerSupportActivityInitData[i];
            case 19:
                return new CustomerSupportBottomSheetInitData[i];
            case 20:
                return new CustomerSupportDocumentRenameInitData[i];
            case 21:
                return new Gdpr2ConsentDataDeclarationDetailsInitData[i];
            case 22:
                return new AdImageGalleryInitData[i];
            case 23:
                return new AdImageGalleryModelState[i];
            case 24:
                return new SelectLocationInitData[i];
            case 25:
                return new MessagesInitData[i];
            case 26:
                return new BlockUserInitData[i];
            case 27:
                return new MyAdsAction[i];
            case 28:
                return new MyAdsActionsBottomSheetInitData[i];
            default:
                return new ExtensionFeeInitData[i];
        }
    }
}
