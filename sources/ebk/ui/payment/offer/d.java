package ebk.ui.payment.offer;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.core.tracking.meridian.constants.f;
import ebk.data.entities.models.InterstitialPromotion;
import ebk.data.entities.models.ad.Ad;
import ebk.data.entities.models.payment.PaymentFee;
import ebk.data.entities.models.payment.PaymentOverviewPaymentMethod;
import ebk.data.entities.models.payment.ShippingProvider;
import ebk.data.entities.models.payment.ShippingProviderIndividual;
import ebk.data.entities.models.payment.g6;
import ebk.data.entities.models.payment.i6;
import ebk.data.entities.models.payment.n2;
import ebk.data.entities.models.y1;
import ebk.ui.payment.data_objects.PaymentTrackingDataObject;
import ebk.ui.payment.offer.make_offer_success.MakeOfferSuccessDialogInitData;
import ebk.ui.payment.offer.make_offer_success.MakeOfferSuccessDialogResult;
import ebk.ui.payment.offer.shipping_provider_selection.ShippingProviderInitData;
import ebk.ui.payment.offer.shipping_provider_selection.ShippingProviderResult;
import ebk.ui.payment.offer.shipping_provider_selection.state.ShippingProviderViewModelState;
import ebk.ui.payment.offer.state.MakeOfferViewModelState;
import ebk.ui.payment.offer_flow_info.fragment.OfferFlowSellerInfoInitData;
import ebk.ui.payment.offer_flow_info.fragment.j;
import ebk.ui.payment.payment_features.PaymentItem;
import ebk.ui.payment.payment_overview.PaymentCheckoutInitData;
import ebk.ui.payment.payment_overview.payment_checkout.payment_method_selector.PaymentMethodSelectorInitData;
import ebk.ui.payment.payment_overview.payment_checkout.payment_method_selector.PaymentMethodSelectorResult;
import ebk.ui.payment.payment_overview.payment_checkout.shipping_provider.ShippingProviderSelectorResult;
import ebk.ui.payment.payment_overview.payment_checkout.shipping_provider.state.ShippingProviderModelState;
import ebk.ui.payment.pending_info.PendingInfoBottomSheetInitData;
import ebk.ui.payment.promotion.PromotionInterstitialInitData;
import ebk.ui.payment.promotion.interstitial_success.state.PromotionInterstitialSuccessModelState;
import ebk.ui.payment.promotion.interstitial_success.state.RemainingTime;
import ebk.ui.payment.promotion.model.e;
import ebk.ui.payment.promotion.payment_promotion_info.PaymentPromotionInfoBottomSheetInitData;
import ebk.ui.payment.promotion.state.PromotionInterstitialModelState;
import ebk.ui.payment.promotion.voucher_info.PromotionVoucherInfoBottomSheetInitData;
import ebk.ui.payment.pudo.PudoPickerInitData;
import ebk.ui.payment.pudo.PudoPickerResult;
import ebk.ui.payment.pudo.domain.Carrier;
import ebk.ui.payment.pudo.domain.ClosurePeriod;
import ebk.ui.payment.pudo.domain.LocationType;
import ebk.ui.payment.pudo.domain.PudoAddress;
import ebk.ui.payment.pudo.domain.PudoLocation;
import ebk.util.deeplink.path_data_object.UTMParameters;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ d(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        LinkedHashMap linkedHashMap = null;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new MakeOfferActivityInitData(MakeOfferData.CREATOR.createFromParcel(parcel));
            case 1:
                parcel.getClass();
                return new MakeOfferData(f.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), (Ad) parcel.readParcelable(MakeOfferData.class.getClassLoader()), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, i6.valueOf(parcel.readString()), parcel.readInt() != 0, PaymentTrackingDataObject.CREATOR.createFromParcel(parcel));
            case 2:
                parcel.getClass();
                return new MakeOfferResult(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), i6.valueOf(parcel.readString()));
            case 3:
                parcel.getClass();
                return new MakeOfferSuccessDialogInitData(parcel.readString(), i6.valueOf(parcel.readString()));
            case 4:
                parcel.getClass();
                return new MakeOfferSuccessDialogResult(parcel.readInt() != 0);
            case 5:
                parcel.getClass();
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                int iF = 0;
                while (iF != i) {
                    iF = androidx.room.coroutines.f.f(ShippingProvider.CREATOR, parcel, arrayList, iF, 1);
                }
                return new ShippingProviderInitData(arrayList, parcel.readString());
            case 6:
                parcel.getClass();
                return new ShippingProviderResult(parcel.readString(), parcel.readString());
            case 7:
                parcel.getClass();
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                int iF2 = 0;
                while (iF2 != i2) {
                    iF2 = androidx.room.coroutines.f.f(ShippingProvider.CREATOR, parcel, arrayList2, iF2, 1);
                }
                return new ShippingProviderViewModelState(parcel.readString(), parcel.readString(), parcel.readString(), arrayList2, parcel.readInt() != 0);
            case 8:
                parcel.getClass();
                boolean z = parcel.readInt() != 0;
                String string = parcel.readString();
                Ad ad = (Ad) parcel.readParcelable(MakeOfferViewModelState.class.getClassLoader());
                String string2 = parcel.readString();
                int i3 = parcel.readInt();
                Integer numValueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                g6 g6VarValueOf = g6.valueOf(parcel.readString());
                int i4 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i4);
                int iF3 = 0;
                while (iF3 != i4) {
                    iF3 = androidx.room.coroutines.f.f(ShippingProvider.CREATOR, parcel, arrayList3, iF3, 1);
                }
                return new MakeOfferViewModelState(z, string, ad, string2, i3, numValueOf, string3, string4, string5, string6, string7, string8, g6VarValueOf, arrayList3, PaymentFee.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt() != 0, i6.valueOf(parcel.readString()), ShippingProviderIndividual.CREATOR.createFromParcel(parcel), PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, ebk.ui.payment.d.valueOf(parcel.readString()), f.valueOf(parcel.readString()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), ebk.ui.payment.a.valueOf(parcel.readString()), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
            case 9:
                parcel.getClass();
                return new OfferFlowSellerInfoInitData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), j.valueOf(parcel.readString()), g6.valueOf(parcel.readString()), (Ad) parcel.readParcelable(OfferFlowSellerInfoInitData.class.getClassLoader()), parcel.readInt() != 0);
            case 10:
                parcel.getClass();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                if (parcel.readInt() != 0) {
                    int i5 = parcel.readInt();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(i5);
                    for (int i6 = 0; i6 != i5; i6++) {
                        linkedHashMap2.put(parcel.readString(), parcel.readString());
                    }
                    linkedHashMap = linkedHashMap2;
                }
                return new PaymentItem(string9, string10, linkedHashMap);
            case 11:
                parcel.getClass();
                return new PaymentCheckoutInitData(ebk.ui.payment.f.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), parcel.readString(), (UTMParameters) parcel.readParcelable(PaymentCheckoutInitData.class.getClassLoader()), i6.valueOf(parcel.readString()), (Ad) parcel.readParcelable(PaymentCheckoutInitData.class.getClassLoader()));
            case 12:
                parcel.getClass();
                ebk.ui.payment.f fVarValueOf = ebk.ui.payment.f.valueOf(parcel.readString());
                int i7 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i7);
                int iF4 = 0;
                while (iF4 != i7) {
                    iF4 = androidx.room.coroutines.f.f(PaymentOverviewPaymentMethod.CREATOR, parcel, arrayList4, iF4, 1);
                }
                return new PaymentMethodSelectorInitData(fVarValueOf, arrayList4, n2.valueOf(parcel.readString()), parcel.readInt() != 0, PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), parcel.readString(), (Ad) parcel.readParcelable(PaymentMethodSelectorInitData.class.getClassLoader()));
            case 13:
                parcel.getClass();
                return new PaymentMethodSelectorResult(n2.valueOf(parcel.readString()));
            case 14:
                parcel.getClass();
                int i8 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i8);
                int iF5 = 0;
                while (iF5 != i8) {
                    iF5 = androidx.room.coroutines.f.f(ShippingProvider.CREATOR, parcel, arrayList5, iF5, 1);
                }
                return new ebk.ui.payment.payment_overview.payment_checkout.shipping_provider.ShippingProviderInitData(arrayList5, ShippingProvider.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            case 15:
                parcel.getClass();
                return new ShippingProviderSelectorResult(ShippingProvider.CREATOR.createFromParcel(parcel));
            case 16:
                parcel.getClass();
                boolean z2 = parcel.readInt() != 0;
                int i9 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i9);
                int iF6 = 0;
                while (iF6 != i9) {
                    iF6 = androidx.room.coroutines.f.f(ShippingProvider.CREATOR, parcel, arrayList6, iF6, 1);
                }
                return new ShippingProviderModelState(z2, arrayList6, ShippingProvider.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readInt() != 0);
            case 17:
                parcel.getClass();
                parcel.readInt();
                return PendingInfoBottomSheetInitData.a;
            case 18:
                parcel.getClass();
                return new PromotionInterstitialInitData((InterstitialPromotion) parcel.readParcelable(PromotionInterstitialInitData.class.getClassLoader()), parcel.readString(), parcel.readString(), y1.valueOf(parcel.readString()));
            case 19:
                parcel.getClass();
                return new PromotionInterstitialSuccessModelState((InterstitialPromotion) parcel.readParcelable(PromotionInterstitialSuccessModelState.class.getClassLoader()), y1.valueOf(parcel.readString()), parcel.readString(), RemainingTime.CREATOR.createFromParcel(parcel));
            case 20:
                parcel.getClass();
                return new RemainingTime(parcel.readString(), parcel.readString(), parcel.readString());
            case 21:
                parcel.getClass();
                parcel.readInt();
                return PaymentPromotionInfoBottomSheetInitData.a;
            case 22:
                parcel.getClass();
                return new PromotionInterstitialModelState(e.valueOf(parcel.readString()), (InterstitialPromotion) parcel.readParcelable(PromotionInterstitialModelState.class.getClassLoader()), y1.valueOf(parcel.readString()), parcel.readString(), RemainingTime.CREATOR.createFromParcel(parcel), parcel.readString());
            case 23:
                parcel.getClass();
                parcel.readInt();
                return PromotionVoucherInfoBottomSheetInitData.a;
            case 24:
                parcel.getClass();
                return new PudoPickerInitData(parcel.readInt() != 0 ? Carrier.CREATOR.createFromParcel(parcel) : null, parcel.readString());
            case 25:
                parcel.getClass();
                return new PudoPickerResult(parcel.readInt() != 0 ? PudoLocation.CREATOR.createFromParcel(parcel) : null);
            case 26:
                parcel.getClass();
                return Carrier.valueOf(parcel.readString());
            case 27:
                parcel.getClass();
                return new ClosurePeriod(parcel.readString(), parcel.readString(), parcel.readString());
            case 28:
                parcel.getClass();
                return LocationType.valueOf(parcel.readString());
            default:
                parcel.getClass();
                return new PudoAddress(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new MakeOfferActivityInitData[i];
            case 1:
                return new MakeOfferData[i];
            case 2:
                return new MakeOfferResult[i];
            case 3:
                return new MakeOfferSuccessDialogInitData[i];
            case 4:
                return new MakeOfferSuccessDialogResult[i];
            case 5:
                return new ShippingProviderInitData[i];
            case 6:
                return new ShippingProviderResult[i];
            case 7:
                return new ShippingProviderViewModelState[i];
            case 8:
                return new MakeOfferViewModelState[i];
            case 9:
                return new OfferFlowSellerInfoInitData[i];
            case 10:
                return new PaymentItem[i];
            case 11:
                return new PaymentCheckoutInitData[i];
            case 12:
                return new PaymentMethodSelectorInitData[i];
            case 13:
                return new PaymentMethodSelectorResult[i];
            case 14:
                return new ebk.ui.payment.payment_overview.payment_checkout.shipping_provider.ShippingProviderInitData[i];
            case 15:
                return new ShippingProviderSelectorResult[i];
            case 16:
                return new ShippingProviderModelState[i];
            case 17:
                return new PendingInfoBottomSheetInitData[i];
            case 18:
                return new PromotionInterstitialInitData[i];
            case 19:
                return new PromotionInterstitialSuccessModelState[i];
            case 20:
                return new RemainingTime[i];
            case 21:
                return new PaymentPromotionInfoBottomSheetInitData[i];
            case 22:
                return new PromotionInterstitialModelState[i];
            case 23:
                return new PromotionVoucherInfoBottomSheetInitData[i];
            case 24:
                return new PudoPickerInitData[i];
            case 25:
                return new PudoPickerResult[i];
            case 26:
                return new Carrier[i];
            case 27:
                return new ClosurePeriod[i];
            case 28:
                return new LocationType[i];
            default:
                return new PudoAddress[i];
        }
    }
}
