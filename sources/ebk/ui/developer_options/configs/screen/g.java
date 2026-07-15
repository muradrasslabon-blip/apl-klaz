package ebk.ui.developer_options.configs.screen;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class g {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;

    static {
        int[] iArr = new int[ebk.ui.developer_options.configs.state.b.values().length];
        try {
            iArr[ebk.ui.developer_options.configs.state.b.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ebk.ui.developer_options.configs.state.b.AB_TESTS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ebk.ui.developer_options.configs.state.b.FEATURE_FLAGS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ebk.ui.developer_options.configs.state.b.REMOTE_CONFIGS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
        int[] iArr2 = new int[ebk.ui.developer_options.configs.state.h.values().length];
        try {
            iArr2[ebk.ui.developer_options.configs.state.h.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[ebk.ui.developer_options.configs.state.h.KAMELEOON.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[ebk.ui.developer_options.configs.state.h.MINILABS.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
        int[] iArr3 = new int[ebk.ui.developer_options.configs.state.a.values().length];
        try {
            iArr3[ebk.ui.developer_options.configs.state.a.AB_TEST.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[ebk.ui.developer_options.configs.state.a.FEATURE_FLAG.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[ebk.ui.developer_options.configs.state.a.REMOTE_CONFIG.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        c = iArr3;
        int[] iArr4 = new int[ebk.ui.developer_options.configs.state.d.values().length];
        try {
            iArr4[ebk.ui.developer_options.configs.state.d.KAMELEOON.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr4[ebk.ui.developer_options.configs.state.d.MINILABS.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr4[ebk.ui.developer_options.configs.state.d.REMOTE_FEATURE_FLAG.ordinal()] = 3;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr4[ebk.ui.developer_options.configs.state.d.LEGACY_REMOTE_CONFIG.ordinal()] = 4;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr4[ebk.ui.developer_options.configs.state.d.LEGACY_LIBERTY_REMOTE_CONFIG.ordinal()] = 5;
        } catch (NoSuchFieldError unused15) {
        }
        d = iArr4;
    }
}
