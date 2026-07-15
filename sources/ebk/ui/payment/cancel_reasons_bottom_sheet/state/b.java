package ebk.ui.payment.cancel_reasons_bottom_sheet.state;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import ebk.core.tracking.meridian.constants.f;
import ebk.data.entities.models.ad.Ad;
import ebk.data.entities.models.messagebox.g0;
import ebk.data.entities.models.payment.DisputeCreationEligibility;
import ebk.data.entities.models.payment.PaymentAddress;
import ebk.data.entities.models.payment.g2;
import ebk.data.entities.models.payment.g6;
import ebk.data.entities.models.payment.o7;
import ebk.data.entities.models.payment.v5;
import ebk.ui.payment.cancel_seller_offer.CancelSellerOfferBottomSheetInitData;
import ebk.ui.payment.cancel_seller_offer.h;
import ebk.ui.payment.cancel_seller_offer.state.CancelSellerOfferBottomSheetViewModelState;
import ebk.ui.payment.data_objects.PaymentShippingDataObject;
import ebk.ui.payment.data_objects.PaymentTrackingDataObject;
import ebk.ui.payment.data_objects.PaymentTransactionDataObject;
import ebk.ui.payment.dispute.cancel_reason_detail.DisputeCancelReasonDetailInitData;
import ebk.ui.payment.dispute.cancel_reason_detail.DisputeCancelReasonDetailResult;
import ebk.ui.payment.dispute.cancel_reason_detail.state.DisputeCancelReasonDetailViewModelState;
import ebk.ui.payment.dispute.cancel_reasons.DisputeCancelReasonsInitData;
import ebk.ui.payment.dispute.cancel_reasons.state.DisputeCancelReasonsViewModelState;
import ebk.ui.payment.dispute.common.models.DisputeImage;
import ebk.ui.payment.dispute.common.models.i;
import ebk.ui.payment.dispute.create_dispute.CreateDisputeInitData;
import ebk.ui.payment.dispute.timeline.DisputeCenterTimelineInitData;
import ebk.ui.payment.dispute.timeline.contact_customer_service.ContactCustomerServiceInitData;
import ebk.ui.payment.dispute.timeline.contact_customer_service.ContactCustomerServiceResult;
import ebk.ui.payment.dispute.timeline.contact_customer_service.state.ContactCustomerServiceStep;
import ebk.ui.payment.dispute.timeline.contact_customer_service.state.ContactCustomerServiceViewModelState;
import ebk.ui.payment.dispute.timeline.item_send.ReturnItemSendInitData;
import ebk.ui.payment.dispute.timeline.item_send.ReturnItemSendResult;
import ebk.ui.payment.e;
import ebk.ui.payment.intro.PaymentIntroInitData;
import ebk.ui.payment.invoice_address.FillAddressForInvoiceInitData;
import ebk.ui.payment.invoice_address.FillAddressForInvoiceResult;
import ebk.ui.payment.item_received.ItemReceivedInitData;
import ebk.ui.payment.item_received.ItemReceivedResult;
import ebk.ui.payment.item_send.ItemSendInitData;
import ebk.ui.payment.kyc.KYCInitData;
import ebk.ui.payment.kyc.bottom_sheet.KYCImageUploadBottomSheetInitData;
import ebk.ui.payment.kyc.bottom_sheet.KYCImageUploadBottomSheetResult;
import ebk.ui.payment.kyc.kyc_identity.KYCIdentityInitData;
import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Boolean boolValueOf = null;
        ArrayList arrayList = null;
        int iF = 0;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new CancelReasonsBottomSheetViewModelState(e.valueOf(parcel.readString()), f.valueOf(parcel.readString()), PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), (Ad) parcel.readParcelable(CancelReasonsBottomSheetViewModelState.class.getClassLoader()));
            case 1:
                parcel.getClass();
                return new CancelSellerOfferBottomSheetInitData(parcel.readString(), parcel.readString(), parcel.readString(), PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), (Ad) parcel.readParcelable(CancelSellerOfferBottomSheetInitData.class.getClassLoader()), h.valueOf(parcel.readString()));
            case 2:
                parcel.getClass();
                return new CancelSellerOfferBottomSheetViewModelState(parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), (Ad) parcel.readParcelable(CancelSellerOfferBottomSheetViewModelState.class.getClassLoader()), h.valueOf(parcel.readString()));
            case 3:
                parcel.getClass();
                return new PaymentShippingDataObject(parcel.readInt(), g6.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), o7.valueOf(parcel.readString()));
            case 4:
                boolean z = false;
                parcel.getClass();
                String string = parcel.readString();
                int i = parcel.readInt();
                int i2 = parcel.readInt();
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                int i5 = parcel.readInt();
                String string2 = parcel.readString();
                boolean z2 = parcel.readInt() != 0;
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                if (parcel.readInt() != 0) {
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
                return new PaymentTrackingDataObject(string, i, i2, i3, i4, i5, string2, z2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, boolValueOf, parcel.readString());
            case 5:
                parcel.getClass();
                return new PaymentTransactionDataObject(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 6:
                parcel.getClass();
                return new DisputeCancelReasonDetailInitData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0 ? ebk.ui.payment.dispute.common.models.b.valueOf(parcel.readString()) : null, PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), (Ad) parcel.readParcelable(DisputeCancelReasonDetailInitData.class.getClassLoader()), i.valueOf(parcel.readString()));
            case 7:
                boolean z3 = false;
                parcel.getClass();
                if (parcel.readInt() != 0) {
                    z3 = true;
                }
                return new DisputeCancelReasonDetailResult(z3);
            case 8:
                parcel.getClass();
                String string17 = parcel.readString();
                String string18 = parcel.readString();
                String string19 = parcel.readString();
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                boolean z4 = parcel.readInt() != 0;
                ebk.ui.payment.dispute.common.models.b bVarValueOf = parcel.readInt() != 0 ? ebk.ui.payment.dispute.common.models.b.valueOf(parcel.readString()) : null;
                Date date = (Date) parcel.readSerializable();
                String string22 = parcel.readString();
                boolean z5 = parcel.readInt() != 0;
                String string23 = parcel.readString();
                int i6 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i6);
                int iF2 = 0;
                while (iF2 != i6) {
                    iF2 = androidx.room.coroutines.f.f(DisputeCreationEligibility.CREATOR, parcel, arrayList2, iF2, 1);
                }
                return new DisputeCancelReasonDetailViewModelState(string17, string18, string19, string20, string21, z4, bVarValueOf, date, string22, z5, string23, arrayList2, i.valueOf(parcel.readString()), PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), (Ad) parcel.readParcelable(DisputeCancelReasonDetailViewModelState.class.getClassLoader()), parcel.readInt() != 0);
            case 9:
                parcel.getClass();
                return new DisputeCancelReasonsInitData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0 ? g0.valueOf(parcel.readString()) : null, PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), i.valueOf(parcel.readString()));
            case 10:
                parcel.getClass();
                return new DisputeCancelReasonsViewModelState(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0 ? g0.valueOf(parcel.readString()) : null, PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, i.valueOf(parcel.readString()));
            case 11:
                parcel.getClass();
                return new DisputeImage((Uri) parcel.readParcelable(DisputeImage.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0, (Uri) parcel.readParcelable(DisputeImage.class.getClassLoader()), parcel.readString());
            case 12:
                parcel.getClass();
                String string24 = parcel.readString();
                String string25 = parcel.readString();
                String string26 = parcel.readString();
                String string27 = parcel.readString();
                ebk.ui.payment.dispute.common.models.f fVarValueOf = ebk.ui.payment.dispute.common.models.f.valueOf(parcel.readString());
                int i7 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i7);
                while (iF != i7) {
                    iF = androidx.room.coroutines.f.f(DisputeCreationEligibility.CREATOR, parcel, arrayList3, iF, 1);
                }
                return new CreateDisputeInitData(string24, string25, string26, string27, fVarValueOf, arrayList3);
            case 13:
                boolean z6 = false;
                parcel.getClass();
                String string28 = parcel.readString();
                if (parcel.readInt() != 0) {
                    z6 = true;
                }
                return new DisputeCenterTimelineInitData(string28, z6);
            case 14:
                parcel.getClass();
                return new ContactCustomerServiceInitData(parcel.readString(), parcel.readString(), parcel.createStringArrayList());
            case 15:
                boolean z7 = false;
                parcel.getClass();
                if (parcel.readInt() != 0) {
                    z7 = true;
                }
                return new ContactCustomerServiceResult(z7);
            case 16:
                parcel.getClass();
                return ContactCustomerServiceStep.valueOf(parcel.readString());
            case 17:
                boolean z8 = false;
                parcel.getClass();
                String string29 = parcel.readString();
                ContactCustomerServiceStep contactCustomerServiceStepCreateFromParcel = ContactCustomerServiceStep.CREATOR.createFromParcel(parcel);
                if (parcel.readInt() != 0) {
                    z8 = true;
                }
                String string30 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                String string31 = parcel.readString();
                int i8 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i8);
                int iF3 = 0;
                while (iF3 != i8) {
                    iF3 = androidx.room.coroutines.f.f(DisputeImage.CREATOR, parcel, arrayList4, iF3, 1);
                }
                return new ContactCustomerServiceViewModelState(string29, contactCustomerServiceStepCreateFromParcel, z8, string30, arrayListCreateStringArrayList, string31, arrayList4, parcel.readInt() != 0, parcel.readInt() != 0);
            case 18:
                boolean z9 = true;
                parcel.getClass();
                String string32 = parcel.readString();
                String string33 = parcel.readString();
                String string34 = parcel.readString();
                if (parcel.readInt() == 0) {
                    z9 = false;
                }
                return new ReturnItemSendInitData(string32, string33, string34, z9);
            case 19:
                parcel.getClass();
                return new ReturnItemSendResult(parcel.readInt() != 0);
            case 20:
                parcel.getClass();
                return new PaymentIntroInitData(ebk.ui.payment.intro.c.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), (PendingIntent) parcel.readParcelable(PaymentIntroInitData.class.getClassLoader()), PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), (Ad) parcel.readParcelable(PaymentIntroInitData.class.getClassLoader()));
            case 21:
                parcel.getClass();
                return new FillAddressForInvoiceInitData((Ad) parcel.readParcelable(FillAddressForInvoiceInitData.class.getClassLoader()));
            case 22:
                parcel.getClass();
                return new FillAddressForInvoiceResult(parcel.readInt() != 0);
            case 23:
                parcel.getClass();
                return new ItemReceivedInitData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), PaymentTrackingDataObject.CREATOR.createFromParcel(parcel), (Ad) parcel.readParcelable(ItemReceivedInitData.class.getClassLoader()), parcel.readString(), parcel.readString());
            case 24:
                parcel.getClass();
                return new ItemReceivedResult(parcel.readInt() != 0);
            case 25:
                parcel.getClass();
                String string35 = parcel.readString();
                String string36 = parcel.readString();
                PaymentTrackingDataObject paymentTrackingDataObjectCreateFromParcel = PaymentTrackingDataObject.CREATOR.createFromParcel(parcel);
                String string37 = parcel.readString();
                boolean z10 = false;
                String string38 = parcel.readString();
                if (parcel.readInt() != 0) {
                    z10 = true;
                }
                return new ItemSendInitData(string35, string36, paymentTrackingDataObjectCreateFromParcel, string37, string38, z10, (Ad) parcel.readParcelable(ItemSendInitData.class.getClassLoader()));
            case 26:
                parcel.getClass();
                String string39 = parcel.readString();
                v5 v5VarValueOf = v5.valueOf(parcel.readString());
                ebk.ui.payment.kyc.state.e eVarValueOf = ebk.ui.payment.kyc.state.e.valueOf(parcel.readString());
                String string40 = parcel.readString();
                if (parcel.readInt() != 0) {
                    int i9 = parcel.readInt();
                    ArrayList arrayList5 = new ArrayList(i9);
                    int iG = 0;
                    while (iG != i9) {
                        iG = androidx.room.coroutines.f.g(KYCInitData.class, parcel, arrayList5, iG, 1);
                    }
                    arrayList = arrayList5;
                }
                return new KYCInitData(string39, v5VarValueOf, eVarValueOf, string40, arrayList, parcel.readInt() != 0, parcel.readString());
            case 27:
                parcel.getClass();
                return new KYCImageUploadBottomSheetInitData(ebk.ui.payment.kyc.bottom_sheet.composables.c.valueOf(parcel.readString()));
            case 28:
                parcel.getClass();
                return new KYCImageUploadBottomSheetResult(ebk.ui.payment.kyc.bottom_sheet.a.valueOf(parcel.readString()), parcel.readInt() != 0 ? ebk.ui.payment.kyc.bottom_sheet.composables.c.valueOf(parcel.readString()) : null);
            default:
                parcel.getClass();
                String string41 = parcel.readString();
                int i10 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i10);
                while (iF != i10) {
                    arrayList6.add(g2.valueOf(parcel.readString()));
                    iF++;
                }
                return new KYCIdentityInitData(string41, arrayList6, PaymentAddress.CREATOR.createFromParcel(parcel));
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new CancelReasonsBottomSheetViewModelState[i];
            case 1:
                return new CancelSellerOfferBottomSheetInitData[i];
            case 2:
                return new CancelSellerOfferBottomSheetViewModelState[i];
            case 3:
                return new PaymentShippingDataObject[i];
            case 4:
                return new PaymentTrackingDataObject[i];
            case 5:
                return new PaymentTransactionDataObject[i];
            case 6:
                return new DisputeCancelReasonDetailInitData[i];
            case 7:
                return new DisputeCancelReasonDetailResult[i];
            case 8:
                return new DisputeCancelReasonDetailViewModelState[i];
            case 9:
                return new DisputeCancelReasonsInitData[i];
            case 10:
                return new DisputeCancelReasonsViewModelState[i];
            case 11:
                return new DisputeImage[i];
            case 12:
                return new CreateDisputeInitData[i];
            case 13:
                return new DisputeCenterTimelineInitData[i];
            case 14:
                return new ContactCustomerServiceInitData[i];
            case 15:
                return new ContactCustomerServiceResult[i];
            case 16:
                return new ContactCustomerServiceStep[i];
            case 17:
                return new ContactCustomerServiceViewModelState[i];
            case 18:
                return new ReturnItemSendInitData[i];
            case 19:
                return new ReturnItemSendResult[i];
            case 20:
                return new PaymentIntroInitData[i];
            case 21:
                return new FillAddressForInvoiceInitData[i];
            case 22:
                return new FillAddressForInvoiceResult[i];
            case 23:
                return new ItemReceivedInitData[i];
            case 24:
                return new ItemReceivedResult[i];
            case 25:
                return new ItemSendInitData[i];
            case 26:
                return new KYCInitData[i];
            case 27:
                return new KYCImageUploadBottomSheetInitData[i];
            case 28:
                return new KYCImageUploadBottomSheetResult[i];
            default:
                return new KYCIdentityInitData[i];
        }
    }
}
