package com.confiant.android.sdk;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Error extends Exception {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final String b;
    public final e2 c;
    public final Set d;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ConfiantAlreadyInitialized extends Error {
        public static final ConfiantAlreadyInitialized f = new ConfiantAlreadyInitialized("Confiant SDK: SDK is already initialized", "confiantAlreadyInitialized", a2.a, kotlin.collections.w0.b(m1.ActivationDeactivation), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ConfiantDisabled extends Error {
        public static final ConfiantDisabled f = new ConfiantDisabled("Confiant SDK: SDK is disabled", "confiantDisabled", a2.a, kotlin.collections.w0.b(m1.Disabled), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ConfiantNotInitialized extends Error {
        static {
            new ConfiantNotInitialized("Confiant SDK: SDK is not initialized", "confiantNotInitialized", a2.a, kotlin.collections.w0.b(m1.ActivationDeactivation), null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ConfiantRepeatedInitialization extends Error {
        public static final ConfiantRepeatedInitialization f = new ConfiantRepeatedInitialization("Confiant SDK: repeated attempt of initialization", "confiantRepeatedInitialization", a2.a, kotlin.collections.w0.b(m1.ActivationDeactivation), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ConfigCDNResolutionMissingAdditionalConfig1 extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ConfigCDNResolutionMissingAdditionalConfig2 extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes.dex */
    public static final class ConfigCDNRetrieval extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ConfigInWebViewGeneratingFailed extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class DetectionObservingGetAdType extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class DetectionObservingGetAdTypeMultipleNonEmptyValues extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class DetectionObservingGetAdTypeNoNonEmptyValues extends Error {
        public static final DetectionObservingGetAdTypeNoNonEmptyValues f = new DetectionObservingGetAdTypeNoNonEmptyValues("Detection Observing: failed to get ad type, no non-empty values", "detectionObservingGetAdTypeNoNonEmptyValues", a2.a, kotlin.collections.w0.b(m1.DetectionObserving), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class DetectionReportSubmissionFailedWithError extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class DetectionReportSubmissionFailedWrongId extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes.dex */
    public static final class DownloadConnectionIsNull extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes.dex */
    public static final class DownloadFailed extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes.dex */
    public static final class DownloadHTTPResponseNotOK extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes.dex */
    public static final class DownloadInputStreamIsNull extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes.dex */
    public static final class DownloadNoData extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class HTTPCacheApplicationContextMissing extends Error {
        public static final HTTPCacheApplicationContextMissing f = new HTTPCacheApplicationContextMissing("HTTP Cache: Application context missing", "httpCacheApplicationContextMissing", a2.a, kotlin.collections.w0.b(m1.Download), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class HTTPCacheDirectoryCannotBeFoundInApplicationContext extends Error {
        public static final HTTPCacheDirectoryCannotBeFoundInApplicationContext f = new HTTPCacheDirectoryCannotBeFoundInApplicationContext("HTTP Cache: directory cannot be found in the Application context", "httpCacheDirectoryCannotBeFoundInApplicationContext", a2.a, kotlin.collections.w0.b(m1.Download), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Hook0 extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Hook1 extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Hook4 extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Hook5 extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Hook6 extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class HookLMissingInstance extends Error {
        public static final HookLMissingInstance f = new HookLMissingInstance("Hook: L missing instance", "hookMissingInstance", a2.a, kotlin.collections.t.M(new m1[]{m1.Critical, m1.Hook}), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class HookMissingStash extends Error {
        public static final HookMissingStash f = new HookMissingStash("Hook: missing stash", "hookMissingStash", a2.a, kotlin.collections.t.M(new m1[]{m1.Critical, m1.Hook}), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class HookUsingIncompleteInstance extends Error {
        public static final HookUsingIncompleteInstance f = new HookUsingIncompleteInstance("Hook: using incomplete instance", "hookUsingIncompleteInstance", a2.a, kotlin.collections.t.M(new m1[]{m1.Critical, m1.Hook}), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class HookW1 extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class HookW2 extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class IntegrationDisabled extends Error {
        public static final IntegrationDisabled f = new IntegrationDisabled("Integration: integration is disabled", "integrationDisabled", a2.a, kotlin.collections.w0.b(m1.Disabled), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class MarkersCreation extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class NativeAdDataFormWebViewContentString extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class NativeAdFormNativeAdData extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class NativeAdFormNativeAdDataItemOfUnexpectedType2 extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class OneOffScanResultSubmissionFailed extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class OneOffScanResultSubmissionFailedWrongId extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class OneOffScanResultWebViewRenderProcessGone extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserBase64StringToDataFailed extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDataToBase64DataFailed extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDataToBase64StringFailed extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDataToUTF8StringFailed extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDecoding extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDecodingException extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDecodingFieldMissingAtLocation extends Error {
        public static final ParserDecodingFieldMissingAtLocation f = new ParserDecodingFieldMissingAtLocation("Decoding: required field missing", "parserDecodingFieldMissingAtLocation", a2.a, kotlin.collections.w0.b(m1.Parsing), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDecodingJSONData extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDecodingJSONTypeUnexpected extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDecodingNullOrDoubleFromORGJSONException extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDecodingNullOrDoubleFromORGJSONIncorrectLength extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDecodingNullOrDoubleFromORGJSONUnexpectedType extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDecodingPlainJSONStringException extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDecodingStringToEnumException extends Error {
        public static final ParserDecodingStringToEnumException f = new ParserDecodingStringToEnumException("Decoding: no enum item corresponds to provided value", "parserDecodingStringToEnumException", a2.a, kotlin.collections.w0.b(m1.Parsing), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserDecodingTimeIntervalDecodingFailed extends Error {
        public static final ParserDecodingTimeIntervalDecodingFailed f = new ParserDecodingTimeIntervalDecodingFailed("Decoding: value provided for time interval is unexpected", "parserDecodingTimeIntervalDecodingFailed", a2.a, kotlin.collections.w0.b(m1.Parsing), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserEncodingJSONData extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserEncodingJSONException extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserRegexCreationFailedException extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ParserStringToUTF8DataFailed extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PostMessageInstanceMissing extends Error {
        public static final PostMessageInstanceMissing f = new PostMessageInstanceMissing("Post Message: instance missing", "postMessageInstanceMissing", a2.a, kotlin.collections.w0.b(m1.Critical), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PostMessageUnknownMessage extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PostMessageWebViewMissing extends Error {
        public static final PostMessageWebViewMissing f = new PostMessageWebViewMissing("Post Message: WebView missing", "postMessageWebViewMissing", a2.a, kotlin.collections.w0.b(m1.Critical), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PropertyIdCheckFailed extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PropertyIdCreationFromStringFailed extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PropertyIdInvalidFormat extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class QASettingsDecodingInputValueFailed extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdAlreadyReporting extends Error {
        static {
            new ReportAdAlreadyReporting("Ad Reporter: is already reporting this ad", "reportAdAlreadyReporting", a2.a, kotlin.collections.w0.b(m1.AdReporter), null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdDedicatedScriptError extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdDedicatedScriptNoResult extends Error {
        static {
            new ReportAdDedicatedScriptNoResult("Ad Report: dedicated script returned no result", "reportAdDedicatedScriptNoResult", a2.a, kotlin.collections.w0.b(m1.AdReporter), null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdDedicatedScriptNoResultKey extends Error {
        static {
            new ReportAdDedicatedScriptNoResultKey("Ad Report: dedicated script result has non-expected value", "reportAdDedicatedScriptNoResultKey", a2.a, kotlin.collections.t.M(new m1[]{m1.Critical, m1.AdReporter}), null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdDedicatedScriptResultDecodeError extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdDedicatedScriptUnexpectedResultKeyType extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdDedicatedScriptUnexpectedResultType extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdDisabled extends Error {
        static {
            new ReportAdDisabled("Ad Reporter: disabled", "reportAdDisabled", a2.a, kotlin.collections.w0.b(m1.Client), null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdFailedWithError extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdIntegratedScriptError extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdIntegratedScriptNoResult extends Error {
        static {
            new ReportAdIntegratedScriptNoResult("Ad Report: integrated script returned no result", "reportAdIntegratedScriptNoResult", a2.a, kotlin.collections.w0.b(m1.AdReporter), null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdIntegratedScriptResultDecodeError extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdIntegratedScriptUnexpectedResultType extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdInternalGeneration extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdNoCorrespondingWebViewFound extends Error {
        static {
            new ReportAdNoCorrespondingWebViewFound("Ad Reporter: no corresponding WebView found", "reportAdNoCorrespondingWebViewFound", a2.a, kotlin.collections.w0.b(m1.Disabled), null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdTimedOut extends Error {
        static {
            new ReportAdTimedOut("Ad Reporter: timed out", "reportAdTimedOut", a2.a, kotlin.collections.w0.b(m1.AdReporter), null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ReportAdWebViewJavaScriptDisabled extends Error {
        static {
            new ReportAdWebViewJavaScriptDisabled("Ad Reporter: reported WebView has JavaScript execution disabled", "reportAdWebViewJavaScriptDisabled", a2.a, kotlin.collections.w0.b(m1.Client), null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeAlreadyInitialized extends Error {
        public static final RuntimeAlreadyInitialized f = new RuntimeAlreadyInitialized("Runtime: runtime already initialized", "runtimeAlreadyInitialized", a2.a, kotlin.collections.w0.b(m1.ActivationDeactivation), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassFieldFromGetFieldException extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassFieldName extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassFieldNameFieldNotFound extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassFieldNameSetAccessibleException extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassFields extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassFieldsException extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassFromException extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassFromName extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassFromNameClassNotFound extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassFromPlatformClassClassIsPrimitive extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassMethodNameGetMethodException extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassMethodNameMethodNotFound extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassMethodNameMethodNull extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassMethodNameReturnClass extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassMethodNameSetAccessibleException extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassMethodNameWrongNumberOfArguments extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeClassPropertyNameGetMethod extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeFieldGetException extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeFieldGetInstanceBelongsToUnexpectedClass extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeFieldGetNonNullable extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeFieldGetNonNullableValueIsNull extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeFieldGetValueHasUnexpectedType extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeInitializationFailedUnspecified extends Error {
        public static final RuntimeInitializationFailedUnspecified f = new RuntimeInitializationFailedUnspecified("Runtime: integration failed without error specified", "runtimeInitializationFailedUnspecified", a2.a, kotlin.collections.t.M(new m1[]{m1.ActivationDeactivation, m1.Critical}), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeInitializationFailedWithErrorMessage extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeInitializationLoadFailed extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeInstanceAssertIsKindOfClass extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeInstanceFrom extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeMethodGetExpectedReturnClassIsInvalid extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeMethodGetInstanceBelongsToUnexpectedClass extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeMethodGetNonNullable extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeMethodGetNonNullableValueIsMissing extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeMethodGetValueException extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeMethodGetValueValueHasUnexpectedClass extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeMethodGetValueWrongArgumentCount extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class RuntimeMethodGetValueWrongArgumentType extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ScanningDisabled extends Error {
        public static final ScanningDisabled f = new ScanningDisabled("Scanning: scanning is disabled", "scanningDisabled", a2.a, kotlin.collections.w0.b(m1.Disabled), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ScanningDisabledDueToMemoryThreshold extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ScanningNotAvailableUponAdReport extends Error {
        static {
            new ScanningNotAvailableUponAdReport("Scanning: scanning is not available upon ad report", "scanningNotAvailableUponAdReport", a2.a, kotlin.collections.w0.b(m1.Disabled), null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ScanningNotAvailableUponIntegration extends Error {
        public static final ScanningNotAvailableUponIntegration f = new ScanningNotAvailableUponIntegration("Scanning: scanning is not available upon integration", "scanningNotAvailableUponIntegration", a2.a, kotlin.collections.w0.b(m1.Disabled), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes.dex */
    public static final class ScanningScriptDownload extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ScanningScriptIntegration extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ScanningScriptTemplateFillCRMPRCSRC extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ScanningScriptTemplateFillIndexes extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ScanningScriptTemplateFillNoIN extends Error {
        public static final ScanningScriptTemplateFillNoIN f = new ScanningScriptTemplateFillNoIN("Scanning Script: template missing IN", "scanningScriptTemplateFillNoIN", a2.a, kotlin.collections.w0.b(m1.Critical), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ScanningScriptTemplateFillNoSW extends Error {
        public static final ScanningScriptTemplateFillNoSW f = new ScanningScriptTemplateFillNoSW("Scanning Script: template missing SW", "scanningScriptTemplateFillNoSW", a2.a, kotlin.collections.w0.b(m1.Critical), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ScanningScriptTemplateMissingUponCompilation extends Error {
        public static final ScanningScriptTemplateMissingUponCompilation f = new ScanningScriptTemplateMissingUponCompilation("Scanning Script: template missing upon compilation", "scanningScriptTemplateMissingUponCompilation", a2.a, kotlin.collections.t.M(new m1[]{m1.Critical, m1.Script}), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class ScanningTargetExcluded extends Error {
        public static final ScanningTargetExcluded f = new ScanningTargetExcluded("Scanning: scanning target is excluded from scanning", "scanningTargetExcluded", a2.a, kotlin.collections.w0.b(m1.Disabled), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class SlotMatchingDisabled extends Error {
        public static final SlotMatchingDisabled f = new SlotMatchingDisabled("Slot Matching: slot matching is disabled", "slotMatchingDisabled", a2.a, kotlin.collections.w0.b(m1.Client), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class SlotMatchingDisabledForAdReporter extends Error {
        static {
            new SlotMatchingDisabledForAdReporter("Ad Reporter: Slot Matching is disabled for Ad Reporter", "slotMatchingDisabledForAdReporter", a2.a, kotlin.collections.w0.b(m1.Client), null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class SlotNotMatchesGivenPlacementId extends Error {
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class SubmitNativeAdData extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class SubmitNativeAdDataApplicationContextNotAvailable extends Error {
        public static final SubmitNativeAdDataApplicationContextNotAvailable f = new SubmitNativeAdDataApplicationContextNotAvailable("Native Ad Data: Application Context not available", "submitNativeAdDataApplicationContextNotAvailable", a2.a, kotlin.collections.w0.b(m1.Critical), null);
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class TimedUpdate extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Unexpected extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    /* JADX INFO: loaded from: classes.dex */
    public static final class Update extends Error {
        public static final /* synthetic */ int g = 0;
        public final List f;

        public Update(List list, String str, c2 c2Var, Set set, Error error) {
            super(str, "update", c2Var, set, error);
            this.f = list;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class UpdateScanningScriptURI extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class UploadConnectionIsNull extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class UploadConnectionUnexpectedType extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class UploadFailed extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class UploadInputStreamIsNull extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class UploadOutputStreamIsNull extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class WerrorSubmissionFailed extends Error {
        public static final /* synthetic */ int f = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class WerrorSubmissionFailedWrongId extends Error {
    }

    public Error(String str, String str2, e2 e2Var, Set set, Error error) {
        super(str, error);
        this.a = str;
        this.b = str2;
        this.c = e2Var;
        this.d = set;
    }
}
