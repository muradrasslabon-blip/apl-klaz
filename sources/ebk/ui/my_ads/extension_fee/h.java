package ebk.ui.my_ads.extension_fee;

import android.os.Parcelable;
import ebk.ui.my_ads.private_profile_badge_info.PrivateProfileNewUserBadgeInfoInitData;
import ebk.ui.my_ads.private_profile_badge_info.PrivateProfileUserBadgeInfo;
import ebk.ui.my_ads.showcase.ManageShowcaseInitData;
import ebk.ui.my_ads.sold_celebration.state.SoldCelebrationModelState;
import ebk.ui.my_ads.sort_ads.SortMyAdsInitData;
import ebk.ui.my_ads.user_targeting_intro_bottom_sheet.UserTargetingIntroBottomSheetInitData;
import ebk.ui.notification_center.NotificationCenterInitData;
import ebk.ui.payment.accept_buyer_offer.AcceptBuyerOfferBottomSheetInitData;
import ebk.ui.payment.accept_buyer_offer.AcceptBuyerOfferBottomSheetResult;
import ebk.ui.payment.accept_buyer_offer.state.AcceptBuyerOfferBottomSheetModelState;
import ebk.ui.payment.accept_seller_offer.AcceptSellerOfferBottomSheetInitData;
import ebk.ui.payment.accept_seller_offer.AcceptSellerOfferBottomSheetResult;
import ebk.ui.payment.accept_seller_offer.state.AcceptSellerOfferBottomSheetViewModelState;
import ebk.ui.payment.address_picker.adapter.PaymentAddressAdapterItem;
import ebk.ui.payment.address_picker.add_address.PaymentAddAddressInitData;
import ebk.ui.payment.address_picker.add_address.state.PaymentAddAddressModelState;
import ebk.ui.payment.address_picker.address_picker.AddressPickerBottomSheetInitData;
import ebk.ui.payment.address_picker.address_picker.AddressPickerBottomSheetResult;
import ebk.ui.payment.address_picker.address_picker.state.AddressPickerModelState;
import ebk.ui.payment.bank_transfer_confirmation.BankTransferConfirmationInitData;
import ebk.ui.payment.bank_transfer_confirmation.state.BankTransferConfirmationModelState;
import ebk.ui.payment.bank_transfer_details.BankTransferDetailsInitData;
import ebk.ui.payment.buy_now.BuyNowConfirmationInitData;
import ebk.ui.payment.buy_now.reject_buy_now.RejectBuyNowBottomSheetInitData;
import ebk.ui.payment.buy_now.reject_buy_now.state.RejectBuyNowBottomSheetViewModelState;
import ebk.ui.payment.buy_now.reject_reasons_bottom_sheet.RejectBuyNowReasonsBottomSheetInitData;
import ebk.ui.payment.buy_now.reject_reasons_bottom_sheet.state.RejectBuyNowReasonsBottomSheetViewState;
import ebk.ui.payment.buy_now.state.BuyNowConfirmationViewModelState;
import ebk.ui.payment.cancel_reasons_bottom_sheet.CancelReasonsBottomSheetInitData;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ h(int i) {
        this.a = i;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r29v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ExtensionFeePaymentResult[i];
            case 1:
                return new PrivateProfileNewUserBadgeInfoInitData[i];
            case 2:
                return new PrivateProfileUserBadgeInfo[i];
            case 3:
                return new ManageShowcaseInitData[i];
            case 4:
                return new SoldCelebrationModelState[i];
            case 5:
                return new SortMyAdsInitData[i];
            case 6:
                return new UserTargetingIntroBottomSheetInitData[i];
            case 7:
                return new NotificationCenterInitData[i];
            case 8:
                return new AcceptBuyerOfferBottomSheetInitData[i];
            case 9:
                return new AcceptBuyerOfferBottomSheetResult[i];
            case 10:
                return new AcceptBuyerOfferBottomSheetModelState[i];
            case 11:
                return new AcceptSellerOfferBottomSheetInitData[i];
            case 12:
                return new AcceptSellerOfferBottomSheetResult[i];
            case 13:
                return new AcceptSellerOfferBottomSheetViewModelState[i];
            case 14:
                return new PaymentAddressAdapterItem[i];
            case 15:
                return new PaymentAddAddressInitData[i];
            case 16:
                return new PaymentAddAddressModelState[i];
            case 17:
                return new AddressPickerBottomSheetInitData[i];
            case 18:
                return new AddressPickerBottomSheetResult[i];
            case 19:
                return new AddressPickerModelState[i];
            case 20:
                return new BankTransferConfirmationInitData[i];
            case 21:
                return new BankTransferConfirmationModelState[i];
            case 22:
                return new BankTransferDetailsInitData[i];
            case 23:
                return new BuyNowConfirmationInitData[i];
            case 24:
                return new RejectBuyNowBottomSheetInitData[i];
            case 25:
                return new RejectBuyNowBottomSheetViewModelState[i];
            case 26:
                return new RejectBuyNowReasonsBottomSheetInitData[i];
            case 27:
                return new RejectBuyNowReasonsBottomSheetViewState[i];
            case 28:
                return new BuyNowConfirmationViewModelState[i];
            default:
                return new CancelReasonsBottomSheetInitData[i];
        }
    }
}
