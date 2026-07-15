package com.google.firebase.heartbeatinfo;

import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.utils.r;
import androidx.compose.animation.core.a0;
import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.adyen.checkout.adyen3ds2.internal.data.model.ChallengeToken;
import com.adyen.checkout.card.internal.data.model.Brand;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.BalanceResult;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.action.Threeds2Action;
import com.adyen.checkout.components.core.internal.data.model.AnalyticsTrackError;
import com.adyen.checkout.components.core.internal.data.model.AnalyticsTrackInfo;
import com.adyen.checkout.components.core.internal.data.model.AnalyticsTrackLog;
import com.adyen.checkout.components.core.internal.data.model.AnalyticsTrackRequest;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.checkout.components.core.paymentmethod.ConvenienceStoresJPPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.GooglePayPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.IssuerListPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.OnlineBankingPLPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PayToPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.internal.data.model.EmptyResponse;
import com.adyen.checkout.core.internal.data.model.ModelObject;
import com.adyen.checkout.googlepay.SoftwareInfo;
import com.adyen.checkout.googlepay.internal.data.model.TokenizationParameters;
import com.adyen.checkout.sessions.core.SessionSetupConfiguration;
import com.adyen.checkout.sessions.core.SessionSetupInstallmentOptions;
import com.amazon.device.ads.DtbConstants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements androidx.camera.core.featuregroup.impl.b, androidx.arch.core.util.a, a0, androidx.lifecycle.viewmodel.b, com.adyen.checkout.core.internal.data.model.c {
    public final /* synthetic */ int a;

    public /* synthetic */ e(int i) {
        this.a = i;
    }

    @Override // androidx.compose.animation.core.a0
    public float c(float f, float f2, long j) {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // com.adyen.checkout.core.internal.data.model.c
    public JSONObject d(ModelObject modelObject) {
        JSONObject jSONObject;
        switch (this.a) {
            case 13:
                ChallengeToken challengeToken = (ChallengeToken) modelObject;
                challengeToken.getClass();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("acsReferenceNumber", challengeToken.getAcsReferenceNumber());
                    jSONObject2.putOpt("acsSignedContent", challengeToken.getAcsSignedContent());
                    jSONObject2.putOpt("acsTransID", challengeToken.getAcsTransID());
                    jSONObject2.putOpt("acsURL", challengeToken.getAcsURL());
                    jSONObject2.putOpt("messageVersion", challengeToken.getMessageVersion());
                    jSONObject2.putOpt("threeDSServerTransID", challengeToken.getThreeDSServerTransID());
                } catch (JSONException e) {
                    l0.g(ChallengeToken.class, e);
                    return null;
                }
                break;
            case 14:
                Brand brand = (Brand) modelObject;
                brand.getClass();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.putOpt(AdjustSociomantic.SCMBrand, brand.getBrand());
                    jSONObject3.putOpt("enableLuhnCheck", brand.getEnableLuhnCheck());
                    jSONObject3.putOpt("supported", brand.getSupported());
                    jSONObject3.putOpt("cvcPolicy", brand.getCvcPolicy());
                    jSONObject3.putOpt("expiryDatePolicy", brand.getExpiryDatePolicy());
                    jSONObject3.putOpt("expiryDatePolicy", brand.getExpiryDatePolicy());
                    jSONObject3.putOpt("panLength", brand.getPanLength());
                    jSONObject3.putOpt("paymentMethodVariant", brand.getPaymentMethodVariant());
                    jSONObject3.putOpt("localeBrand", brand.getLocalizedBrand());
                } catch (JSONException e2) {
                    l0.g(Brand.class, e2);
                    return null;
                }
                break;
            case 15:
                BalanceResult balanceResult = (BalanceResult) modelObject;
                balanceResult.getClass();
                JSONObject jSONObject4 = new JSONObject();
                try {
                    Amount balance = balanceResult.getBalance();
                    com.adyen.checkout.core.internal.data.model.c cVar = Amount.SERIALIZER;
                    jSONObject4.putOpt("balance", androidx.constraintlayout.compose.a.L(balance, cVar));
                    Amount transactionLimit = balanceResult.getTransactionLimit();
                    jSONObject4.putOpt("transactionLimit", transactionLimit == null ? null : cVar.d(transactionLimit));
                } catch (JSONException e3) {
                    l0.g(BalanceResult.class, e3);
                    return null;
                }
                break;
            case 16:
                OrderRequest orderRequest = (OrderRequest) modelObject;
                orderRequest.getClass();
                JSONObject jSONObject5 = new JSONObject();
                try {
                    jSONObject5.putOpt("pspReference", orderRequest.getPspReference());
                    jSONObject5.putOpt("orderData", orderRequest.getOrderData());
                } catch (JSONException e4) {
                    l0.g(OrderRequest.class, e4);
                    return null;
                }
                break;
            case 17:
                StoredPaymentMethod storedPaymentMethod = (StoredPaymentMethod) modelObject;
                storedPaymentMethod.getClass();
                try {
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.putOpt("type", storedPaymentMethod.getType());
                    jSONObject6.putOpt(AppMeasurementSdk.ConditionalUserProperty.NAME, storedPaymentMethod.getName());
                    jSONObject6.putOpt(AdjustSociomantic.SCMBrand, storedPaymentMethod.getBrand());
                    jSONObject6.putOpt("expiryMonth", storedPaymentMethod.getExpiryMonth());
                    jSONObject6.putOpt("expiryYear", storedPaymentMethod.getExpiryYear());
                    jSONObject6.putOpt("holderName", storedPaymentMethod.getHolderName());
                    jSONObject6.putOpt("id", storedPaymentMethod.getId());
                    jSONObject6.putOpt("lastFour", storedPaymentMethod.getLastFour());
                    jSONObject6.putOpt(EContextPaymentMethod.SHOPPER_EMAIL, storedPaymentMethod.getShopperEmail());
                    jSONObject6.putOpt("supportedShopperInteractions", new JSONArray((Collection) storedPaymentMethod.getSupportedShopperInteractions()));
                    jSONObject6.putOpt("bankAccountNumber", storedPaymentMethod.getBankAccountNumber());
                    jSONObject6.putOpt("cashtag", storedPaymentMethod.getCashtag());
                    jSONObject6.putOpt("label", storedPaymentMethod.getLabel());
                } catch (JSONException e5) {
                    l0.g(StoredPaymentMethod.class, e5);
                    return null;
                }
                break;
            case 18:
                Threeds2Action threeds2Action = (Threeds2Action) modelObject;
                threeds2Action.getClass();
                try {
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.putOpt("type", threeds2Action.getType());
                    jSONObject7.putOpt("paymentData", threeds2Action.getPaymentData());
                    jSONObject7.putOpt(Action.PAYMENT_METHOD_TYPE, threeds2Action.getPaymentMethodType());
                    jSONObject7.putOpt(DtbConstants.AMZN_BIDDER_TOKEN_KEY, threeds2Action.getToken());
                    jSONObject7.putOpt("subtype", threeds2Action.getSubtype());
                    jSONObject7.putOpt("authorisationToken", threeds2Action.getAuthorisationToken());
                } catch (JSONException e6) {
                    l0.g(Threeds2Action.class, e6);
                    return null;
                }
                break;
            case 19:
            default:
                SessionSetupConfiguration sessionSetupConfiguration = (SessionSetupConfiguration) modelObject;
                sessionSetupConfiguration.getClass();
                try {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.putOpt("enableStoreDetails", sessionSetupConfiguration.getEnableStoreDetails());
                    jSONObject8.putOpt("showInstallmentAmount", Boolean.valueOf(sessionSetupConfiguration.getShowInstallmentAmount()));
                    Map<String, SessionSetupInstallmentOptions> installmentOptions = sessionSetupConfiguration.getInstallmentOptions();
                    com.adyen.checkout.core.internal.data.model.c cVar2 = SessionSetupInstallmentOptions.SERIALIZER;
                    cVar2.getClass();
                    if (installmentOptions == null || installmentOptions.isEmpty()) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject();
                        Iterator<T> it = installmentOptions.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            String str = (String) entry.getKey();
                            ModelObject modelObject2 = (ModelObject) entry.getValue();
                            if (modelObject2 != null) {
                                jSONObject.put(str, cVar2.d(modelObject2));
                            }
                        }
                    }
                    jSONObject8.putOpt("installmentOptions", jSONObject);
                    jSONObject8.putOpt("showRemovePaymentMethodButton", sessionSetupConfiguration.getShowRemovePaymentMethodButton());
                } catch (JSONException e7) {
                    l0.g(SessionSetupConfiguration.class, e7);
                    return null;
                }
                break;
            case 20:
                AnalyticsTrackRequest analyticsTrackRequest = (AnalyticsTrackRequest) modelObject;
                analyticsTrackRequest.getClass();
                try {
                    JSONObject jSONObject9 = new JSONObject();
                    jSONObject9.putOpt("channel", analyticsTrackRequest.getChannel());
                    jSONObject9.putOpt("platform", analyticsTrackRequest.getPlatform());
                    jSONObject9.putOpt("info", androidx.constraintlayout.compose.a.M(analyticsTrackRequest.getInfo(), AnalyticsTrackInfo.SERIALIZER));
                    jSONObject9.putOpt("logs", androidx.constraintlayout.compose.a.M(analyticsTrackRequest.getLogs(), AnalyticsTrackLog.SERIALIZER));
                    jSONObject9.putOpt("errors", androidx.constraintlayout.compose.a.M(analyticsTrackRequest.getErrors(), AnalyticsTrackError.SERIALIZER));
                } catch (JSONException e8) {
                    l0.g(AnalyticsTrackRequest.class, e8);
                    return null;
                }
                break;
            case 21:
                StatusResponse statusResponse = (StatusResponse) modelObject;
                statusResponse.getClass();
                try {
                    JSONObject jSONObject10 = new JSONObject();
                    jSONObject10.putOpt("type", statusResponse.getType());
                    jSONObject10.putOpt(StatusResponse.PAYLOAD, statusResponse.getPayload());
                    jSONObject10.putOpt(StatusResponse.RESULT_CODE, statusResponse.getResultCode());
                } catch (JSONException e9) {
                    l0.g(StatusResponse.class, e9);
                    return null;
                }
                break;
            case 22:
                ConvenienceStoresJPPaymentMethod convenienceStoresJPPaymentMethod = (ConvenienceStoresJPPaymentMethod) modelObject;
                convenienceStoresJPPaymentMethod.getClass();
                try {
                    JSONObject jSONObject11 = new JSONObject();
                    jSONObject11.putOpt("type", convenienceStoresJPPaymentMethod.getType());
                    jSONObject11.putOpt(PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, convenienceStoresJPPaymentMethod.getCheckoutAttemptId());
                    jSONObject11.putOpt(PaymentMethodDetails.SDK_DATA, convenienceStoresJPPaymentMethod.getSdkData());
                    jSONObject11.putOpt(EContextPaymentMethod.FIRST_NAME, convenienceStoresJPPaymentMethod.getFirstName());
                    jSONObject11.putOpt(EContextPaymentMethod.LAST_NAME, convenienceStoresJPPaymentMethod.getLastName());
                    jSONObject11.putOpt(EContextPaymentMethod.TELEPHONE_NUMBER, convenienceStoresJPPaymentMethod.getTelephoneNumber());
                    jSONObject11.putOpt(EContextPaymentMethod.SHOPPER_EMAIL, convenienceStoresJPPaymentMethod.getShopperEmail());
                } catch (JSONException e10) {
                    l0.g(ConvenienceStoresJPPaymentMethod.class, e10);
                    return null;
                }
                break;
            case 23:
                GooglePayPaymentMethod googlePayPaymentMethod = (GooglePayPaymentMethod) modelObject;
                googlePayPaymentMethod.getClass();
                try {
                    JSONObject jSONObject12 = new JSONObject();
                    jSONObject12.putOpt("type", googlePayPaymentMethod.getType());
                    jSONObject12.putOpt(PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, googlePayPaymentMethod.getCheckoutAttemptId());
                    jSONObject12.putOpt(PaymentMethodDetails.SDK_DATA, googlePayPaymentMethod.getSdkData());
                    jSONObject12.putOpt("googlePayToken", googlePayPaymentMethod.getGooglePayToken());
                    jSONObject12.putOpt("googlePayCardNetwork", googlePayPaymentMethod.getGooglePayCardNetwork());
                    jSONObject12.putOpt("threeDS2SdkVersion", googlePayPaymentMethod.getThreeDS2SdkVersion());
                } catch (JSONException e11) {
                    l0.g(GooglePayPaymentMethod.class, e11);
                    return null;
                }
                break;
            case 24:
                OnlineBankingPLPaymentMethod onlineBankingPLPaymentMethod = (OnlineBankingPLPaymentMethod) modelObject;
                onlineBankingPLPaymentMethod.getClass();
                try {
                    JSONObject jSONObject13 = new JSONObject();
                    jSONObject13.putOpt("type", onlineBankingPLPaymentMethod.getType());
                    jSONObject13.putOpt(PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, onlineBankingPLPaymentMethod.getCheckoutAttemptId());
                    jSONObject13.putOpt(PaymentMethodDetails.SDK_DATA, onlineBankingPLPaymentMethod.getSdkData());
                    jSONObject13.putOpt(IssuerListPaymentMethod.ISSUER, onlineBankingPLPaymentMethod.getIssuer());
                } catch (JSONException e12) {
                    l0.g(OnlineBankingPLPaymentMethod.class, e12);
                    return null;
                }
                break;
            case 25:
                PayToPaymentMethod payToPaymentMethod = (PayToPaymentMethod) modelObject;
                payToPaymentMethod.getClass();
                try {
                    JSONObject jSONObject14 = new JSONObject();
                    jSONObject14.putOpt("type", payToPaymentMethod.getType());
                    jSONObject14.putOpt(PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, payToPaymentMethod.getCheckoutAttemptId());
                    jSONObject14.putOpt(PaymentMethodDetails.SDK_DATA, payToPaymentMethod.getSdkData());
                    jSONObject14.putOpt("shopperAccountIdentifier", payToPaymentMethod.getShopperAccountIdentifier());
                    jSONObject14.putOpt("storedPaymentMethodId", payToPaymentMethod.getStoredPaymentMethodId());
                } catch (JSONException e13) {
                    l0.g(PayToPaymentMethod.class, e13);
                    return null;
                }
                break;
            case 26:
                ((EmptyResponse) modelObject).getClass();
                break;
            case 27:
                SoftwareInfo softwareInfo = (SoftwareInfo) modelObject;
                softwareInfo.getClass();
                try {
                    JSONObject jSONObject15 = new JSONObject();
                    jSONObject15.put("id", softwareInfo.getId());
                    jSONObject15.put("version", softwareInfo.getVersion());
                } catch (JSONException e14) {
                    l0.g(SoftwareInfo.class, e14);
                    return null;
                }
                break;
            case 28:
                TokenizationParameters tokenizationParameters = (TokenizationParameters) modelObject;
                tokenizationParameters.getClass();
                try {
                    JSONObject jSONObject16 = new JSONObject();
                    jSONObject16.putOpt("gateway", tokenizationParameters.getGateway());
                    jSONObject16.putOpt("gatewayMerchantId", tokenizationParameters.getGatewayMerchantId());
                } catch (JSONException e15) {
                    l0.g(TokenizationParameters.class, e15);
                    return null;
                }
                break;
        }
        return null;
    }

    @Override // androidx.camera.core.featuregroup.impl.b
    public boolean e(j2 j2Var) {
        return false;
    }

    @Override // androidx.compose.animation.core.a0
    public float f() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // com.adyen.checkout.core.internal.data.model.c
    public ModelObject g(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap;
        switch (this.a) {
            case 13:
                jSONObject.getClass();
                try {
                    return new ChallengeToken(androidx.camera.core.impl.utils.executor.g.R("acsReferenceNumber", jSONObject), androidx.camera.core.impl.utils.executor.g.R("acsSignedContent", jSONObject), androidx.camera.core.impl.utils.executor.g.R("acsTransID", jSONObject), androidx.camera.core.impl.utils.executor.g.R("acsURL", jSONObject), androidx.camera.core.impl.utils.executor.g.R("messageVersion", jSONObject), androidx.camera.core.impl.utils.executor.g.R("threeDSServerTransID", jSONObject));
                } catch (JSONException e) {
                    l0.g(ChallengeToken.class, e);
                    return null;
                }
            case 14:
                jSONObject.getClass();
                try {
                    return new Brand(androidx.camera.core.impl.utils.executor.g.R(AdjustSociomantic.SCMBrand, jSONObject), androidx.camera.core.impl.utils.executor.g.A("enableLuhnCheck", jSONObject), androidx.camera.core.impl.utils.executor.g.A("supported", jSONObject), androidx.camera.core.impl.utils.executor.g.R("cvcPolicy", jSONObject), androidx.camera.core.impl.utils.executor.g.R("expiryDatePolicy", jSONObject), androidx.camera.core.impl.utils.executor.g.I("panLength", jSONObject), androidx.camera.core.impl.utils.executor.g.R("paymentMethodVariant", jSONObject), androidx.camera.core.impl.utils.executor.g.R("localeBrand", jSONObject));
                } catch (JSONException e2) {
                    l0.g(Brand.class, e2);
                    return null;
                }
            case 15:
                jSONObject.getClass();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("balance");
                com.adyen.checkout.core.internal.data.model.c cVar = Amount.SERIALIZER;
                Amount amount = (Amount) androidx.constraintlayout.compose.a.s(jSONObjectOptJSONObject, cVar);
                if (amount == null) {
                    throw new CheckoutException("Balance not found", null);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transactionLimit");
                return new BalanceResult(amount, (Amount) (jSONObjectOptJSONObject2 != null ? cVar.g(jSONObjectOptJSONObject2) : null));
            case 16:
                jSONObject.getClass();
                String strR = androidx.camera.core.impl.utils.executor.g.R("pspReference", jSONObject);
                if (strR == null) {
                    strR = "";
                }
                String strR2 = androidx.camera.core.impl.utils.executor.g.R("orderData", jSONObject);
                return new OrderRequest(strR, strR2 != null ? strR2 : "");
            case 17:
                jSONObject.getClass();
                return new StoredPaymentMethod(androidx.camera.core.impl.utils.executor.g.R("type", jSONObject), androidx.camera.core.impl.utils.executor.g.R(AppMeasurementSdk.ConditionalUserProperty.NAME, jSONObject), androidx.camera.core.impl.utils.executor.g.R(AdjustSociomantic.SCMBrand, jSONObject), androidx.camera.core.impl.utils.executor.g.R("expiryMonth", jSONObject), androidx.camera.core.impl.utils.executor.g.R("expiryYear", jSONObject), androidx.camera.core.impl.utils.executor.g.R("holderName", jSONObject), androidx.camera.core.impl.utils.executor.g.R("id", jSONObject), androidx.camera.core.impl.utils.executor.g.R("lastFour", jSONObject), androidx.camera.core.impl.utils.executor.g.R(EContextPaymentMethod.SHOPPER_EMAIL, jSONObject), r.d0(jSONObject.optJSONArray("supportedShopperInteractions")), androidx.camera.core.impl.utils.executor.g.R("bankAccountNumber", jSONObject), androidx.camera.core.impl.utils.executor.g.R("cashtag", jSONObject), androidx.camera.core.impl.utils.executor.g.R("label", jSONObject));
            case 18:
                jSONObject.getClass();
                try {
                    return new Threeds2Action(androidx.camera.core.impl.utils.executor.g.R("type", jSONObject), androidx.camera.core.impl.utils.executor.g.R("paymentData", jSONObject), androidx.camera.core.impl.utils.executor.g.R(Action.PAYMENT_METHOD_TYPE, jSONObject), androidx.camera.core.impl.utils.executor.g.R(DtbConstants.AMZN_BIDDER_TOKEN_KEY, jSONObject), androidx.camera.core.impl.utils.executor.g.R("subtype", jSONObject), androidx.camera.core.impl.utils.executor.g.R("authorisationToken", jSONObject));
                } catch (JSONException e3) {
                    l0.g(Threeds2Action.class, e3);
                    return null;
                }
            case 19:
            default:
                jSONObject.getClass();
                try {
                    Boolean boolA = androidx.camera.core.impl.utils.executor.g.A("enableStoreDetails", jSONObject);
                    Boolean boolA2 = androidx.camera.core.impl.utils.executor.g.A("showInstallmentAmount", jSONObject);
                    boolean zBooleanValue = boolA2 != null ? boolA2.booleanValue() : false;
                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("installmentOptions");
                    if (jSONObjectOptJSONObject3 != null) {
                        com.adyen.checkout.core.internal.data.model.c cVar2 = SessionSetupInstallmentOptions.SERIALIZER;
                        linkedHashMap = new LinkedHashMap();
                        if (jSONObjectOptJSONObject3 != JSONObject.NULL) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Object obj = jSONObjectOptJSONObject3.get(next);
                                if (obj instanceof JSONObject) {
                                    next.getClass();
                                    linkedHashMap.put(next, androidx.constraintlayout.compose.a.s((JSONObject) obj, cVar2));
                                }
                            }
                        }
                    } else {
                        linkedHashMap = null;
                    }
                    return new SessionSetupConfiguration(boolA, zBooleanValue, linkedHashMap, androidx.camera.core.impl.utils.executor.g.A("showRemovePaymentMethodButton", jSONObject));
                } catch (JSONException e4) {
                    l0.g(SessionSetupConfiguration.class, e4);
                    return null;
                }
            case 20:
                jSONObject.getClass();
                try {
                    return new AnalyticsTrackRequest(androidx.camera.core.impl.utils.executor.g.R("channel", jSONObject), androidx.camera.core.impl.utils.executor.g.R("platform", jSONObject), androidx.constraintlayout.compose.a.t(jSONObject.getJSONArray("info"), AnalyticsTrackInfo.SERIALIZER), androidx.constraintlayout.compose.a.t(jSONObject.getJSONArray("logs"), AnalyticsTrackLog.SERIALIZER), androidx.constraintlayout.compose.a.t(jSONObject.getJSONArray("errors"), AnalyticsTrackError.SERIALIZER));
                } catch (JSONException e5) {
                    l0.g(AnalyticsTrackRequest.class, e5);
                    return null;
                }
            case 21:
                jSONObject.getClass();
                return new StatusResponse(androidx.camera.core.impl.utils.executor.g.R("type", jSONObject), androidx.camera.core.impl.utils.executor.g.R(StatusResponse.PAYLOAD, jSONObject), androidx.camera.core.impl.utils.executor.g.R(StatusResponse.RESULT_CODE, jSONObject));
            case 22:
                jSONObject.getClass();
                return new ConvenienceStoresJPPaymentMethod(androidx.camera.core.impl.utils.executor.g.R("type", jSONObject), androidx.camera.core.impl.utils.executor.g.R(PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, jSONObject), androidx.camera.core.impl.utils.executor.g.R(PaymentMethodDetails.SDK_DATA, jSONObject), androidx.camera.core.impl.utils.executor.g.R(EContextPaymentMethod.FIRST_NAME, jSONObject), androidx.camera.core.impl.utils.executor.g.R(EContextPaymentMethod.LAST_NAME, jSONObject), androidx.camera.core.impl.utils.executor.g.R(EContextPaymentMethod.TELEPHONE_NUMBER, jSONObject), androidx.camera.core.impl.utils.executor.g.R(EContextPaymentMethod.SHOPPER_EMAIL, jSONObject));
            case 23:
                jSONObject.getClass();
                return new GooglePayPaymentMethod(androidx.camera.core.impl.utils.executor.g.R("type", jSONObject), androidx.camera.core.impl.utils.executor.g.R(PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, jSONObject), androidx.camera.core.impl.utils.executor.g.R(PaymentMethodDetails.SDK_DATA, jSONObject), androidx.camera.core.impl.utils.executor.g.R("googlePayToken", jSONObject), androidx.camera.core.impl.utils.executor.g.R("googlePayCardNetwork", jSONObject), androidx.camera.core.impl.utils.executor.g.R("threeDS2SdkVersion", jSONObject));
            case 24:
                jSONObject.getClass();
                return new OnlineBankingPLPaymentMethod(androidx.camera.core.impl.utils.executor.g.R("type", jSONObject), androidx.camera.core.impl.utils.executor.g.R(PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, jSONObject), androidx.camera.core.impl.utils.executor.g.R(PaymentMethodDetails.SDK_DATA, jSONObject), androidx.camera.core.impl.utils.executor.g.R(IssuerListPaymentMethod.ISSUER, jSONObject));
            case 25:
                jSONObject.getClass();
                return new PayToPaymentMethod(androidx.camera.core.impl.utils.executor.g.R("type", jSONObject), androidx.camera.core.impl.utils.executor.g.R(PaymentMethodDetails.CHECKOUT_ATTEMPT_ID, jSONObject), androidx.camera.core.impl.utils.executor.g.R(PaymentMethodDetails.SDK_DATA, jSONObject), androidx.camera.core.impl.utils.executor.g.R("shopperAccountIdentifier", jSONObject), androidx.camera.core.impl.utils.executor.g.R("storedPaymentMethodId", jSONObject));
            case 26:
                jSONObject.getClass();
                return new EmptyResponse();
            case 27:
                jSONObject.getClass();
                try {
                    String string = jSONObject.getString("id");
                    string.getClass();
                    String string2 = jSONObject.getString("version");
                    string2.getClass();
                    return new SoftwareInfo(string, string2);
                } catch (JSONException e6) {
                    l0.g(SoftwareInfo.class, e6);
                    return null;
                }
            case 28:
                jSONObject.getClass();
                return new TokenizationParameters(androidx.camera.core.impl.utils.executor.g.R("gateway", jSONObject), androidx.camera.core.impl.utils.executor.g.R("gatewayMerchantId", jSONObject));
        }
    }

    @Override // androidx.compose.animation.core.a0
    public long h(float f) {
        return 0L;
    }

    @Override // androidx.compose.animation.core.a0
    public float i(float f, float f2) {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // androidx.compose.animation.core.a0
    public float j(long j, float f) {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // androidx.arch.core.util.a
    public Object apply(Object obj) {
        return obj;
    }
}
