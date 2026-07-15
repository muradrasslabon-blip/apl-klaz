package ebk.data.entities.models.payment;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ c(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Object next;
        int iF = 0;
        switch (this.a) {
            case 0:
                parcel.getClass();
                TransactionActionType transactionActionTypeCreateFromParcel = TransactionActionType.CREATOR.createFromParcel(parcel);
                v7 v7Var = w7.Companion;
                String string = parcel.readString();
                v7Var.getClass();
                Iterator<E> it = w7.getEntries().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (kotlin.jvm.internal.n.d(((w7) next).getVariant(), string)) {
                        }
                    } else {
                        next = null;
                    }
                }
                w7 w7Var = (w7) next;
                if (w7Var == null) {
                    w7Var = w7.UNKNOWN;
                }
                return new ActionButton(transactionActionTypeCreateFromParcel, w7Var, parcel.readString(), parcel.readString());
            case 1:
                parcel.getClass();
                return new AdInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 2:
                int iF2 = 0;
                parcel.getClass();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                while (iF2 != i) {
                    iF2 = androidx.room.coroutines.f.f(Transaction.CREATOR, parcel, arrayList, iF2, 1);
                }
                return new CompletedTransaction(string2, string3, arrayList);
            case 3:
                parcel.getClass();
                return new DisputeCreationEligibility(d0.valueOf(parcel.readString()), parcel.readInt() != 0, parcel.readString());
            case 4:
                int iF3 = 0;
                parcel.getClass();
                String string4 = parcel.readString();
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                while (iF3 != i2) {
                    iF3 = androidx.room.coroutines.f.f(Transaction.CREATOR, parcel, arrayList2, iF3, 1);
                }
                return new EscrowTransaction(string4, arrayList2);
            case 5:
                parcel.getClass();
                return new PaymentAddress(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.createStringArrayList());
            case 6:
                parcel.getClass();
                return new PaymentAnalyticsData(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 7:
                parcel.getClass();
                return new PaymentFee(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString());
            case 8:
                parcel.getClass();
                return new PaymentOverviewPaymentMethod(n2.valueOf(parcel.readString()), parcel.readString());
            case 9:
                parcel.getClass();
                int i3 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i3);
                while (iF != i3) {
                    iF = androidx.room.coroutines.f.f(PaymentStatusBar.CREATOR, parcel, arrayList3, iF, 1);
                }
                PaymentProgressStatus paymentProgressStatus = new PaymentProgressStatus();
                paymentProgressStatus.a = arrayList3;
                return paymentProgressStatus;
            case 10:
                parcel.getClass();
                return new PaymentSellerInformationRequirement(g2.valueOf(parcel.readString()), x6.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            case 11:
                parcel.getClass();
                return new PaymentStateDetails(parcel.readString(), parcel.readString(), parcel.readInt());
            case 12:
                int iF4 = 0;
                parcel.getClass();
                PaymentProgressStatus paymentProgressStatusCreateFromParcel = parcel.readInt() == 0 ? null : PaymentProgressStatus.CREATOR.createFromParcel(parcel);
                TrackingStatus trackingStatusCreateFromParcel = parcel.readInt() == 0 ? null : TrackingStatus.CREATOR.createFromParcel(parcel);
                int i4 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i4);
                int iF5 = 0;
                while (iF5 != i4) {
                    iF5 = androidx.room.coroutines.f.f(PaymentStatusInformationSection.CREATOR, parcel, arrayList4, iF5, 1);
                }
                int i5 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList5.add(n2.valueOf(parcel.readString()));
                }
                PaymentStateDetails paymentStateDetailsCreateFromParcel = parcel.readInt() == 0 ? null : PaymentStateDetails.CREATOR.createFromParcel(parcel);
                AdInfo adInfoCreateFromParcel = AdInfo.CREATOR.createFromParcel(parcel);
                int i7 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i7);
                while (iF4 != i7) {
                    iF4 = androidx.room.coroutines.f.f(StatusAction.CREATOR, parcel, arrayList6, iF4, 1);
                }
                return new PaymentStatus(paymentProgressStatusCreateFromParcel, trackingStatusCreateFromParcel, arrayList4, arrayList5, paymentStateDetailsCreateFromParcel, adInfoCreateFromParcel, arrayList6, o7.valueOf(parcel.readString()), PaymentAnalyticsData.CREATOR.createFromParcel(parcel));
            case 13:
                parcel.getClass();
                return new PaymentStatusBar(t6.valueOf(parcel.readString()), r6.valueOf(parcel.readString()), parcel.readString(), parcel.readString());
            case 14:
                parcel.getClass();
                return new PaymentStatusInformationSection(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            case 15:
                parcel.getClass();
                return new SalesTransaction(EscrowTransaction.CREATOR.createFromParcel(parcel), CompletedTransaction.CREATOR.createFromParcel(parcel));
            case 16:
                parcel.getClass();
                return new ShippingProvider(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt(), parcel.readInt() != 0);
            case 17:
                parcel.getClass();
                return new ShippingProviderIndividual(parcel.readInt());
            case 18:
                parcel.getClass();
                return new StatusAction(y7.valueOf(parcel.readString()), w7.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), g6.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), n2.valueOf(parcel.readString()), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt(), o7.valueOf(parcel.readString()), parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readString(), v5.valueOf(parcel.readString()), parcel.readInt() != 0, parcel.readString());
            case 19:
                parcel.getClass();
                return new TrackingEvent(parcel.readString(), parcel.readString(), (Date) parcel.readSerializable());
            case 20:
                parcel.getClass();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                int i8 = parcel.readInt();
                ArrayList arrayList7 = new ArrayList(i8);
                while (iF != i8) {
                    iF = androidx.room.coroutines.f.f(TrackingEvent.CREATOR, parcel, arrayList7, iF, 1);
                }
                return new TrackingStatus(string5, string6, arrayList7, string7);
            case 21:
                parcel.getClass();
                return new Transaction(parcel.readString(), parcel.readString(), parcel.readString(), TransactionStatus.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
            case 22:
                parcel.getClass();
                return TransactionActionType.valueOf(parcel.readString());
            case 23:
                parcel.getClass();
                TransactionsOverviewTimeFrame transactionsOverviewTimeFrameCreateFromParcel = TransactionsOverviewTimeFrame.CREATOR.createFromParcel(parcel);
                SalesTransaction salesTransactionCreateFromParcel = SalesTransaction.CREATOR.createFromParcel(parcel);
                int i9 = parcel.readInt();
                ArrayList arrayList8 = new ArrayList(i9);
                while (iF != i9) {
                    iF = androidx.room.coroutines.f.f(ActionButton.CREATOR, parcel, arrayList8, iF, 1);
                }
                return new TransactionOverview(transactionsOverviewTimeFrameCreateFromParcel, salesTransactionCreateFromParcel, arrayList8);
            case 24:
                parcel.getClass();
                return TransactionStatus.valueOf(parcel.readString());
            default:
                parcel.getClass();
                return TransactionsOverviewTimeFrame.valueOf(parcel.readString());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ActionButton[i];
            case 1:
                return new AdInfo[i];
            case 2:
                return new CompletedTransaction[i];
            case 3:
                return new DisputeCreationEligibility[i];
            case 4:
                return new EscrowTransaction[i];
            case 5:
                return new PaymentAddress[i];
            case 6:
                return new PaymentAnalyticsData[i];
            case 7:
                return new PaymentFee[i];
            case 8:
                return new PaymentOverviewPaymentMethod[i];
            case 9:
                return new PaymentProgressStatus[i];
            case 10:
                return new PaymentSellerInformationRequirement[i];
            case 11:
                return new PaymentStateDetails[i];
            case 12:
                return new PaymentStatus[i];
            case 13:
                return new PaymentStatusBar[i];
            case 14:
                return new PaymentStatusInformationSection[i];
            case 15:
                return new SalesTransaction[i];
            case 16:
                return new ShippingProvider[i];
            case 17:
                return new ShippingProviderIndividual[i];
            case 18:
                return new StatusAction[i];
            case 19:
                return new TrackingEvent[i];
            case 20:
                return new TrackingStatus[i];
            case 21:
                return new Transaction[i];
            case 22:
                return new TransactionActionType[i];
            case 23:
                return new TransactionOverview[i];
            case 24:
                return new TransactionStatus[i];
            default:
                return new TransactionsOverviewTimeFrame[i];
        }
    }
}
