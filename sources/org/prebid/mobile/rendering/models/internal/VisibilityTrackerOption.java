package org.prebid.mobile.rendering.models.internal;

import org.prebid.mobile.rendering.models.ntv.NativeEventTracker$EventType;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class VisibilityTrackerOption {
    public final NativeEventTracker$EventType a;
    public final int b;
    public final int c;
    public boolean d;
    public long e = Long.MIN_VALUE;

    /* JADX INFO: renamed from: org.prebid.mobile.rendering.models.internal.VisibilityTrackerOption$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[NativeEventTracker$EventType.values().length];
            a = iArr;
            try {
                iArr[NativeEventTracker$EventType.IMPRESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[NativeEventTracker$EventType.OMID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[NativeEventTracker$EventType.VIEWABLE_MRC50.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[NativeEventTracker$EventType.VIEWABLE_MRC100.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[NativeEventTracker$EventType.VIEWABLE_VIDEO50.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public VisibilityTrackerOption(org.prebid.mobile.rendering.models.ntv.NativeEventTracker$EventType r7) {
        /*
            r6 = this;
            r6.<init>()
            r0 = -9223372036854775808
            r6.e = r0
            r6.a = r7
            int[] r0 = org.prebid.mobile.rendering.models.internal.VisibilityTrackerOption.AnonymousClass1.a
            int r1 = r7.ordinal()
            r1 = r0[r1]
            r2 = 0
            r3 = 5
            r4 = 4
            r5 = 3
            if (r1 == r5) goto L20
            if (r1 == r4) goto L20
            if (r1 == r3) goto L1d
            r1 = r2
            goto L22
        L1d:
            r1 = 2000(0x7d0, float:2.803E-42)
            goto L22
        L20:
            r1 = 1000(0x3e8, float:1.401E-42)
        L22:
            r6.b = r1
            int r7 = r7.ordinal()
            r7 = r0[r7]
            r0 = 1
            if (r7 == r0) goto L3d
            r1 = 2
            if (r7 == r1) goto L3d
            if (r7 == r5) goto L3a
            if (r7 == r4) goto L37
            if (r7 == r3) goto L3a
            goto L3e
        L37:
            r2 = 100
            goto L3e
        L3a:
            r2 = 50
            goto L3e
        L3d:
            r2 = r0
        L3e:
            r6.c = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.prebid.mobile.rendering.models.internal.VisibilityTrackerOption.<init>(org.prebid.mobile.rendering.models.ntv.NativeEventTracker$EventType):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VisibilityTrackerOption visibilityTrackerOption = (VisibilityTrackerOption) obj;
        return this.b == visibilityTrackerOption.b && this.c == visibilityTrackerOption.c && this.d == visibilityTrackerOption.d && this.e == visibilityTrackerOption.e && this.a == visibilityTrackerOption.a;
    }

    public final int hashCode() {
        NativeEventTracker$EventType nativeEventTracker$EventType = this.a;
        int iHashCode = (((((((nativeEventTracker$EventType != null ? nativeEventTracker$EventType.hashCode() : 0) * 31) + this.b) * 31) + this.c) * 31) + (this.d ? 1 : 0)) * 31;
        long j = this.e;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }
}
