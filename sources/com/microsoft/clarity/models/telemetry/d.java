package com.microsoft.clarity.models.telemetry;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private static final /* synthetic */ d[] $VALUES;
    public static final d ActivityLifecycle;
    public static final d CalculatingKeyboardHeight;
    public static final d CapturingTouchEvent;
    public static final d ClarityJsInjection;
    public static final d ClarityJsRestart;
    public static final d Cleanup;
    public static final d ComposeViewCapture;
    public static final d EventProcessing;
    public static final d EventProcessingTaskExecution;
    public static final d FlowControlJob;
    public static final d FramePictureCapture;
    public static final d Initialization;
    public static final d JobScheduling;
    public static final d LiveModeEventProcessing;
    public static final d LiveModeUploadAssets;
    public static final d Masking;
    public static final d Parsing;
    public static final d PausingClarity;
    public static final d PictureProcessing;
    public static final d ReportMetrics;
    public static final d ResumingClarity;
    public static final d RetrievingAppInstallReferrer;
    public static final d RevertingWebViewProvider;
    public static final d SendingCustomEvent;
    public static final d SettingConsent;
    public static final d SettingCustomSessionId;
    public static final d SettingCustomTag;
    public static final d SettingCustomUserId;
    public static final d SettingOnSessionStartedOrResumedCallback;
    public static final d SettingReactNativeScreenName;
    public static final d SettingUserProvidedScreenName;
    public static final d SettingWindowCallback;
    public static final d StartNewClaritySession;
    public static final d Unknown;
    public static final d UpdateClarityCachedConfigs;
    public static final d UploadSession;
    public static final d UploadSessionPayloadLive;
    public static final d UserInteractionProcessing;
    public static final d ViewHierarchyClickCorrelation;
    public static final d WebViewAnalyticsProcessing;
    public static final d WebViewChannelMessageProcessing;
    public static final d WebViewMutationProcessing;
    public static final d WebViewTracking;

    static {
        d dVar = new d("Unknown", 0);
        Unknown = dVar;
        d dVar2 = new d("Initialization", 1);
        Initialization = dVar2;
        d dVar3 = new d("Masking", 2);
        Masking = dVar3;
        d dVar4 = new d("Parsing", 3);
        Parsing = dVar4;
        d dVar5 = new d("PictureProcessing", 4);
        PictureProcessing = dVar5;
        d dVar6 = new d("EventProcessing", 5);
        EventProcessing = dVar6;
        d dVar7 = new d("UserInteractionProcessing", 6);
        UserInteractionProcessing = dVar7;
        d dVar8 = new d("FramePictureCapture", 7);
        FramePictureCapture = dVar8;
        d dVar9 = new d("CapturingTouchEvent", 8);
        CapturingTouchEvent = dVar9;
        d dVar10 = new d("ActivityLifecycle", 9);
        ActivityLifecycle = dVar10;
        d dVar11 = new d("Cleanup", 10);
        Cleanup = dVar11;
        d dVar12 = new d("UpdateClarityCachedConfigs", 11);
        UpdateClarityCachedConfigs = dVar12;
        d dVar13 = new d("UploadSession", 12);
        UploadSession = dVar13;
        d dVar14 = new d("ReportMetrics", 13);
        ReportMetrics = dVar14;
        d dVar15 = new d("UploadSessionPayloadLive", 14);
        UploadSessionPayloadLive = dVar15;
        d dVar16 = new d("LiveModeUploadAssets", 15);
        LiveModeUploadAssets = dVar16;
        d dVar17 = new d("LiveModeEventProcessing", 16);
        LiveModeEventProcessing = dVar17;
        d dVar18 = new d("ViewHierarchyClickCorrelation", 17);
        ViewHierarchyClickCorrelation = dVar18;
        d dVar19 = new d("SettingWindowCallback", 18);
        SettingWindowCallback = dVar19;
        d dVar20 = new d("SettingCustomUserId", 19);
        SettingCustomUserId = dVar20;
        d dVar21 = new d("WebViewTracking", 20);
        WebViewTracking = dVar21;
        d dVar22 = new d("ClarityJsInjection", 21);
        ClarityJsInjection = dVar22;
        d dVar23 = new d("WebViewMutationProcessing", 22);
        WebViewMutationProcessing = dVar23;
        d dVar24 = new d("WebViewAnalyticsProcessing", 23);
        WebViewAnalyticsProcessing = dVar24;
        d dVar25 = new d("ClarityJsRestart", 24);
        ClarityJsRestart = dVar25;
        d dVar26 = new d("WebViewChannelMessageProcessing", 25);
        WebViewChannelMessageProcessing = dVar26;
        d dVar27 = new d("RevertingWebViewProvider", 26);
        RevertingWebViewProvider = dVar27;
        d dVar28 = new d("EventProcessingTaskExecution", 27);
        EventProcessingTaskExecution = dVar28;
        d dVar29 = new d("FlowControlJob", 28);
        FlowControlJob = dVar29;
        d dVar30 = new d("SettingReactNativeScreenName", 29);
        SettingReactNativeScreenName = dVar30;
        d dVar31 = new d("SettingCustomSessionId", 30);
        SettingCustomSessionId = dVar31;
        d dVar32 = new d("SettingCustomTag", 31);
        SettingCustomTag = dVar32;
        d dVar33 = new d("SettingUserProvidedScreenName", 32);
        SettingUserProvidedScreenName = dVar33;
        d dVar34 = new d("SettingOnSessionStartedOrResumedCallback", 33);
        SettingOnSessionStartedOrResumedCallback = dVar34;
        d dVar35 = new d("PausingClarity", 34);
        PausingClarity = dVar35;
        d dVar36 = new d("ResumingClarity", 35);
        ResumingClarity = dVar36;
        d dVar37 = new d("CalculatingKeyboardHeight", 36);
        CalculatingKeyboardHeight = dVar37;
        d dVar38 = new d("ComposeViewCapture", 37);
        ComposeViewCapture = dVar38;
        d dVar39 = new d("StartNewClaritySession", 38);
        StartNewClaritySession = dVar39;
        d dVar40 = new d("SendingCustomEvent", 39);
        SendingCustomEvent = dVar40;
        d dVar41 = new d("RetrievingAppInstallReferrer", 40);
        RetrievingAppInstallReferrer = dVar41;
        d dVar42 = new d("JobScheduling", 41);
        JobScheduling = dVar42;
        d dVar43 = new d("SettingConsent", 42);
        SettingConsent = dVar43;
        $VALUES = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12, dVar13, dVar14, dVar15, dVar16, dVar17, dVar18, dVar19, dVar20, dVar21, dVar22, dVar23, dVar24, dVar25, dVar26, dVar27, dVar28, dVar29, dVar30, dVar31, dVar32, dVar33, dVar34, dVar35, dVar36, dVar37, dVar38, dVar39, dVar40, dVar41, dVar42, dVar43};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
