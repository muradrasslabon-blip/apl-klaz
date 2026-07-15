package com.adyen.checkout.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.action.core.GenericActionConfiguration;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.AnalyticsConfiguration;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.OrderResponse;
import com.adyen.checkout.components.core.PaymentMethodsApiResponse;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.checkout.core.internal.data.model.EmptyResponse;
import com.adyen.checkout.core.internal.data.model.ErrorResponseBody;
import com.adyen.checkout.cse.EncryptedCard;
import com.adyen.checkout.googlepay.BillingAddressParameters;
import com.adyen.checkout.googlepay.GooglePayButtonStyling;
import com.adyen.checkout.googlepay.GooglePayConfiguration;
import com.adyen.checkout.googlepay.MerchantInfo;
import com.adyen.checkout.googlepay.ShippingAddressParameters;
import com.adyen.checkout.googlepay.SoftwareInfo;
import com.adyen.checkout.googlepay.internal.data.model.CardParameters;
import com.adyen.checkout.googlepay.internal.data.model.GooglePayPaymentMethodModel;
import com.adyen.checkout.googlepay.internal.data.model.IsReadyToPayRequestModel;
import com.adyen.checkout.googlepay.internal.data.model.PaymentDataRequestModel;
import com.adyen.checkout.googlepay.internal.data.model.PaymentMethodTokenizationSpecification;
import com.adyen.checkout.googlepay.internal.data.model.TokenizationParameters;
import com.adyen.checkout.googlepay.internal.data.model.TransactionInfoModel;
import com.adyen.checkout.instant.InstantPaymentConfiguration;
import com.adyen.checkout.qrcode.QRCodeConfiguration;
import com.adyen.checkout.redirect.RedirectConfiguration;
import com.adyen.checkout.redirect.internal.data.model.NativeRedirectRequest;
import com.adyen.checkout.redirect.internal.data.model.NativeRedirectResponse;
import com.adyen.checkout.sessions.core.SessionModel;
import com.adyen.checkout.sessions.core.SessionPaymentResult;
import com.adyen.checkout.sessions.core.SessionSetupConfiguration;
import com.adyen.checkout.sessions.core.SessionSetupInstallmentOptions;
import com.adyen.checkout.sessions.core.SessionSetupResponse;
import com.adyen.checkout.sessions.core.internal.data.model.SessionBalanceRequest;
import com.adyen.checkout.sessions.core.internal.data.model.SessionBalanceResponse;
import com.adyen.checkout.sessions.core.internal.data.model.SessionCancelOrderRequest;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ f(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new Environment((URL) parcel.readSerializable(), (URL) parcel.readSerializable());
            case 1:
                parcel.getClass();
                parcel.readInt();
                return new EmptyResponse();
            case 2:
                parcel.getClass();
                return new ErrorResponseBody(parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 3:
                parcel.getClass();
                return new EncryptedCard(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 4:
                parcel.getClass();
                return new BillingAddressParameters(parcel.readString(), parcel.readInt() != 0);
            case 5:
                parcel.getClass();
                return new GooglePayButtonStyling(parcel.readInt() == 0 ? null : com.adyen.checkout.googlepay.d.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : com.adyen.checkout.googlepay.e.valueOf(parcel.readString()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
            case 6:
                parcel.getClass();
                return new GooglePayConfiguration((Locale) parcel.readSerializable(), (Environment) parcel.readParcelable(GooglePayConfiguration.class.getClassLoader()), parcel.readString(), (AnalyticsConfiguration) parcel.readParcelable(GooglePayConfiguration.class.getClassLoader()), (Amount) parcel.readParcelable(GooglePayConfiguration.class.getClassLoader()), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : MerchantInfo.CREATOR.createFromParcel(parcel), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : ShippingAddressParameters.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : BillingAddressParameters.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0 ? GooglePayButtonStyling.CREATOR.createFromParcel(parcel) : null, (GenericActionConfiguration) parcel.readParcelable(GooglePayConfiguration.class.getClassLoader()));
            case 7:
                parcel.getClass();
                return new MerchantInfo(parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? SoftwareInfo.CREATOR.createFromParcel(parcel) : null);
            case 8:
                parcel.getClass();
                return new ShippingAddressParameters(parcel.createStringArrayList(), parcel.readInt() != 0);
            case 9:
                parcel.getClass();
                return new SoftwareInfo(parcel.readString(), parcel.readString());
            case 10:
                parcel.getClass();
                return new CardParameters(parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readInt() != 0, parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() != 0, parcel.readInt() != 0 ? BillingAddressParameters.CREATOR.createFromParcel(parcel) : null);
            case 11:
                parcel.getClass();
                return new GooglePayPaymentMethodModel(parcel.readString(), parcel.readInt() == 0 ? null : CardParameters.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? PaymentMethodTokenizationSpecification.CREATOR.createFromParcel(parcel) : null);
            case 12:
                parcel.getClass();
                int i = parcel.readInt();
                int i2 = parcel.readInt();
                if (parcel.readInt() != 0) {
                    int i3 = parcel.readInt();
                    ArrayList arrayList4 = new ArrayList(i3);
                    int iF = 0;
                    while (iF != i3) {
                        iF = androidx.room.coroutines.f.f(GooglePayPaymentMethodModel.CREATOR, parcel, arrayList4, iF, 1);
                    }
                    arrayList3 = arrayList4;
                }
                return new IsReadyToPayRequestModel(i, i2, arrayList3, parcel.readInt() != 0);
            case 13:
                parcel.getClass();
                int i4 = parcel.readInt();
                int i5 = parcel.readInt();
                MerchantInfo merchantInfoCreateFromParcel = parcel.readInt() == 0 ? null : MerchantInfo.CREATOR.createFromParcel(parcel);
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i6 = parcel.readInt();
                    ArrayList arrayList5 = new ArrayList(i6);
                    int iF2 = 0;
                    while (iF2 != i6) {
                        iF2 = androidx.room.coroutines.f.f(GooglePayPaymentMethodModel.CREATOR, parcel, arrayList5, iF2, 1);
                    }
                    arrayList = arrayList5;
                }
                return new PaymentDataRequestModel(i4, i5, merchantInfoCreateFromParcel, arrayList, parcel.readInt() == 0 ? null : TransactionInfoModel.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0 ? ShippingAddressParameters.CREATOR.createFromParcel(parcel) : null);
            case 14:
                parcel.getClass();
                return new PaymentMethodTokenizationSpecification(parcel.readString(), parcel.readInt() != 0 ? TokenizationParameters.CREATOR.createFromParcel(parcel) : null);
            case 15:
                parcel.getClass();
                return new TokenizationParameters(parcel.readString(), parcel.readString());
            case 16:
                parcel.getClass();
                return new TransactionInfoModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 17:
                parcel.getClass();
                return new InstantPaymentConfiguration((Locale) parcel.readSerializable(), (Environment) parcel.readParcelable(InstantPaymentConfiguration.class.getClassLoader()), parcel.readString(), (AnalyticsConfiguration) parcel.readParcelable(InstantPaymentConfiguration.class.getClassLoader()), (Amount) parcel.readParcelable(InstantPaymentConfiguration.class.getClassLoader()), parcel.readInt() != 0 ? com.adyen.checkout.components.core.b.valueOf(parcel.readString()) : null, (GenericActionConfiguration) parcel.readParcelable(InstantPaymentConfiguration.class.getClassLoader()));
            case 18:
                parcel.getClass();
                return new QRCodeConfiguration((Locale) parcel.readSerializable(), (Environment) parcel.readParcelable(QRCodeConfiguration.class.getClassLoader()), parcel.readString(), (AnalyticsConfiguration) parcel.readParcelable(QRCodeConfiguration.class.getClassLoader()), (Amount) parcel.readParcelable(QRCodeConfiguration.class.getClassLoader()));
            case 19:
                parcel.getClass();
                return new RedirectConfiguration((Locale) parcel.readSerializable(), (Environment) parcel.readParcelable(RedirectConfiguration.class.getClassLoader()), parcel.readString(), (AnalyticsConfiguration) parcel.readParcelable(RedirectConfiguration.class.getClassLoader()), (Amount) parcel.readParcelable(RedirectConfiguration.class.getClassLoader()));
            case 20:
                parcel.getClass();
                return new NativeRedirectRequest(parcel.readString(), parcel.readString());
            case 21:
                parcel.getClass();
                return new NativeRedirectResponse(parcel.readString());
            case 22:
                parcel.getClass();
                return new SessionModel(parcel.readString(), parcel.readString());
            case 23:
                parcel.getClass();
                return new SessionPaymentResult(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (OrderResponse) parcel.readParcelable(SessionPaymentResult.class.getClassLoader()));
            case 24:
                parcel.getClass();
                Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
                boolean z = parcel.readInt() != 0;
                if (parcel.readInt() == 0) {
                    linkedHashMap = null;
                } else {
                    int i7 = parcel.readInt();
                    linkedHashMap = new LinkedHashMap(i7);
                    for (int i8 = 0; i8 != i7; i8++) {
                        linkedHashMap.put(parcel.readString(), parcel.readInt() == 0 ? null : SessionSetupInstallmentOptions.CREATOR.createFromParcel(parcel));
                    }
                }
                return new SessionSetupConfiguration(boolValueOf, z, linkedHashMap, parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
            case 25:
                parcel.getClass();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                if (parcel.readInt() != 0) {
                    int i9 = parcel.readInt();
                    ArrayList arrayList6 = new ArrayList(i9);
                    for (int i10 = 0; i10 != i9; i10++) {
                        arrayList6.add(Integer.valueOf(parcel.readInt()));
                    }
                    arrayList2 = arrayList6;
                }
                return new SessionSetupInstallmentOptions(arrayListCreateStringArrayList, numValueOf, arrayList2);
            case 26:
                parcel.getClass();
                return new SessionSetupResponse(parcel.readString(), parcel.readString(), (Amount) parcel.readParcelable(SessionSetupResponse.class.getClassLoader()), parcel.readString(), (PaymentMethodsApiResponse) parcel.readParcelable(SessionSetupResponse.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0 ? SessionSetupConfiguration.CREATOR.createFromParcel(parcel) : null, parcel.readString());
            case 27:
                parcel.getClass();
                return new SessionBalanceRequest(parcel.readString(), (PaymentMethodDetails) parcel.readParcelable(SessionBalanceRequest.class.getClassLoader()), (Amount) parcel.readParcelable(SessionBalanceRequest.class.getClassLoader()));
            case 28:
                parcel.getClass();
                return new SessionBalanceResponse(parcel.readString(), (Amount) parcel.readParcelable(SessionBalanceResponse.class.getClassLoader()), (Amount) parcel.readParcelable(SessionBalanceResponse.class.getClassLoader()));
            default:
                parcel.getClass();
                return new SessionCancelOrderRequest(parcel.readString(), (OrderRequest) parcel.readParcelable(SessionCancelOrderRequest.class.getClassLoader()));
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new Environment[i];
            case 1:
                return new EmptyResponse[i];
            case 2:
                return new ErrorResponseBody[i];
            case 3:
                return new EncryptedCard[i];
            case 4:
                return new BillingAddressParameters[i];
            case 5:
                return new GooglePayButtonStyling[i];
            case 6:
                return new GooglePayConfiguration[i];
            case 7:
                return new MerchantInfo[i];
            case 8:
                return new ShippingAddressParameters[i];
            case 9:
                return new SoftwareInfo[i];
            case 10:
                return new CardParameters[i];
            case 11:
                return new GooglePayPaymentMethodModel[i];
            case 12:
                return new IsReadyToPayRequestModel[i];
            case 13:
                return new PaymentDataRequestModel[i];
            case 14:
                return new PaymentMethodTokenizationSpecification[i];
            case 15:
                return new TokenizationParameters[i];
            case 16:
                return new TransactionInfoModel[i];
            case 17:
                return new InstantPaymentConfiguration[i];
            case 18:
                return new QRCodeConfiguration[i];
            case 19:
                return new RedirectConfiguration[i];
            case 20:
                return new NativeRedirectRequest[i];
            case 21:
                return new NativeRedirectResponse[i];
            case 22:
                return new SessionModel[i];
            case 23:
                return new SessionPaymentResult[i];
            case 24:
                return new SessionSetupConfiguration[i];
            case 25:
                return new SessionSetupInstallmentOptions[i];
            case 26:
                return new SessionSetupResponse[i];
            case 27:
                return new SessionBalanceRequest[i];
            case 28:
                return new SessionBalanceResponse[i];
            default:
                return new SessionCancelOrderRequest[i];
        }
    }
}
