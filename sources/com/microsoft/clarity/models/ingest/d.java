package com.microsoft.clarity.models.ingest;

import com.google.ads.mediation.facebook.FacebookMediationAdapter;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public enum d {
    Metric(0),
    Dimension(1),
    Upload(2),
    Upgrade(3),
    Baseline(4),
    Discover(5),
    Mutation(6),
    Region(7),
    Document(8),
    Click(9),
    Scroll(10),
    Resize(11),
    MouseMove(12),
    MouseDown(13),
    MouseUp(14),
    MouseWheel(15),
    DoubleClick(16),
    TouchStart(17),
    TouchEnd(18),
    TouchMove(19),
    TouchCancel(20),
    Selection(21),
    Timeline(22),
    Page(23),
    Custom(24),
    Ping(25),
    Unload(26),
    Input(27),
    Visibility(28),
    Navigation(29),
    Connection(30),
    ScriptError(31),
    ImageError(32),
    Log(33),
    Variable(34),
    Limit(35),
    Summary(36),
    Box(37),
    Clipboard(38),
    Submit(39),
    Extract(40),
    Fraud(41),
    Change(42),
    Snapshot(43),
    Animation(44),
    StyleSheetAdoption(45),
    StyleSheetUpdate(46),
    Consent(47),
    ContextMenu(48),
    Focus(50),
    CustomElement(51),
    Chat(52),
    WebViewDiscover(100),
    WebViewMutation(FacebookMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS),
    MutationError(102),
    FragmentVisibility(FacebookMediationAdapter.ERROR_REQUIRES_ACTIVITY_CONTEXT),
    Keystrokes(104),
    BackGesture(105),
    WebViewStatus(FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE),
    AppInstallReferrer(FacebookMediationAdapter.ERROR_NULL_CONTEXT),
    GAID(FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS),
    GAIDOptOut(FacebookMediationAdapter.ERROR_CREATE_NATIVE_AD_FROM_BID_PAYLOAD);

    private final int customOrdinal;

    d(int i) {
        this.customOrdinal = i;
    }

    public final int a() {
        return this.customOrdinal;
    }
}
