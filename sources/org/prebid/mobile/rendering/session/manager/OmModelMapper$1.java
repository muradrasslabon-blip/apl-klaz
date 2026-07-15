package org.prebid.mobile.rendering.session.manager;

import org.prebid.mobile.rendering.models.internal.InternalFriendlyObstruction;
import org.prebid.mobile.rendering.models.internal.InternalPlayerState;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
abstract /* synthetic */ class OmModelMapper$1 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[InternalFriendlyObstruction.Purpose.values().length];
        b = iArr;
        try {
            iArr[InternalFriendlyObstruction.Purpose.CLOSE_AD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[InternalFriendlyObstruction.Purpose.VIDEO_CONTROLS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[InternalFriendlyObstruction.Purpose.OTHER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[InternalPlayerState.values().length];
        a = iArr2;
        try {
            iArr2[InternalPlayerState.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[InternalPlayerState.EXPANDED.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[InternalPlayerState.FULLSCREEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
