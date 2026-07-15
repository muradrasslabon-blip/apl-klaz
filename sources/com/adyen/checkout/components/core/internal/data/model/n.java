package com.adyen.checkout.components.core.internal.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.paymentmethod.ACHDirectDebitPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.BacsDirectDebitPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.BlikPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.CardPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.CashAppPayPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.ConvenienceStoresJPPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.DotpayPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.EPSPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.EntercashPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.GenericPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.GiftCardPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.GooglePayPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.IdealPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.MBWayPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.MolpayPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.OnlineBankingCZPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.OnlineBankingJPPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.OnlineBankingPLPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.OnlineBankingSKPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.OpenBankingPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PayByBankPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PayByBankUSPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PayEasyPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PayToPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.SepaPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.SevenElevenPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.TwintPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.UPIPaymentMethod;
import com.adyen.checkout.core.CardBrand;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new StatusResponse(parcel.readString(), parcel.readString(), parcel.readString());
            case 1:
                parcel.getClass();
                return new ACHDirectDebitPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 2:
                parcel.getClass();
                return new BacsDirectDebitPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 3:
                parcel.getClass();
                return new BlikPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 4:
                parcel.getClass();
                return new CardPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 5:
                parcel.getClass();
                return new CashAppPayPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 6:
                parcel.getClass();
                return new ConvenienceStoresJPPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 7:
                parcel.getClass();
                return new DotpayPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 8:
                parcel.getClass();
                return new EPSPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 9:
                parcel.getClass();
                return new EntercashPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 10:
                parcel.getClass();
                return new GenericPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 11:
                parcel.getClass();
                return new GiftCardPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 12:
                parcel.getClass();
                return new GooglePayPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 13:
                parcel.getClass();
                return new IdealPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 14:
                parcel.getClass();
                return new MBWayPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 15:
                parcel.getClass();
                return new MolpayPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 16:
                parcel.getClass();
                return new OnlineBankingCZPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 17:
                parcel.getClass();
                return new OnlineBankingJPPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 18:
                parcel.getClass();
                return new OnlineBankingPLPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 19:
                parcel.getClass();
                return new OnlineBankingSKPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 20:
                parcel.getClass();
                return new OpenBankingPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 21:
                parcel.getClass();
                return new PayByBankPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 22:
                parcel.getClass();
                return new PayByBankUSPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 23:
                parcel.getClass();
                return new PayEasyPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 24:
                parcel.getClass();
                return new PayToPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 25:
                parcel.getClass();
                return new SepaPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 26:
                parcel.getClass();
                return new SevenElevenPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 27:
                parcel.getClass();
                return new TwintPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 28:
                parcel.getClass();
                return new UPIPaymentMethod(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            default:
                parcel.getClass();
                return new CardBrand(parcel.readString());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new StatusResponse[i];
            case 1:
                return new ACHDirectDebitPaymentMethod[i];
            case 2:
                return new BacsDirectDebitPaymentMethod[i];
            case 3:
                return new BlikPaymentMethod[i];
            case 4:
                return new CardPaymentMethod[i];
            case 5:
                return new CashAppPayPaymentMethod[i];
            case 6:
                return new ConvenienceStoresJPPaymentMethod[i];
            case 7:
                return new DotpayPaymentMethod[i];
            case 8:
                return new EPSPaymentMethod[i];
            case 9:
                return new EntercashPaymentMethod[i];
            case 10:
                return new GenericPaymentMethod[i];
            case 11:
                return new GiftCardPaymentMethod[i];
            case 12:
                return new GooglePayPaymentMethod[i];
            case 13:
                return new IdealPaymentMethod[i];
            case 14:
                return new MBWayPaymentMethod[i];
            case 15:
                return new MolpayPaymentMethod[i];
            case 16:
                return new OnlineBankingCZPaymentMethod[i];
            case 17:
                return new OnlineBankingJPPaymentMethod[i];
            case 18:
                return new OnlineBankingPLPaymentMethod[i];
            case 19:
                return new OnlineBankingSKPaymentMethod[i];
            case 20:
                return new OpenBankingPaymentMethod[i];
            case 21:
                return new PayByBankPaymentMethod[i];
            case 22:
                return new PayByBankUSPaymentMethod[i];
            case 23:
                return new PayEasyPaymentMethod[i];
            case 24:
                return new PayToPaymentMethod[i];
            case 25:
                return new SepaPaymentMethod[i];
            case 26:
                return new SevenElevenPaymentMethod[i];
            case 27:
                return new TwintPaymentMethod[i];
            case 28:
                return new UPIPaymentMethod[i];
            default:
                return new CardBrand[i];
        }
    }
}
