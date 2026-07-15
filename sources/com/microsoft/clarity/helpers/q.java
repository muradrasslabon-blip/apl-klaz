package com.microsoft.clarity.helpers;

import android.R;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.confiant.android.sdk.x3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public final Context a;
    public final x3 b;
    public final ebk.usecases.y c;
    public final com.microsoft.clarity.models.h d;
    public final androidx.camera.camera2.pipe.graph.u e;
    public final DisplayMetrics f;
    public final LinkedHashSet g;
    public final LinkedHashSet h;
    public final f i;
    public final Integer j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public int m;
    public LinkedHashMap n;
    public final Class o;
    public final int p;

    public q(Context context, x3 x3Var, ebk.usecases.y yVar, com.microsoft.clarity.models.h hVar, androidx.camera.camera2.pipe.graph.u uVar) {
        Integer numValueOf;
        int color;
        context.getClass();
        this.a = context;
        this.b = x3Var;
        this.c = yVar;
        this.d = hVar;
        this.e = uVar;
        this.f = context.getResources().getDisplayMetrics();
        this.g = new LinkedHashSet();
        this.h = new LinkedHashSet();
        this.i = new f(uVar);
        Class clsA = null;
        try {
            numValueOf = Integer.valueOf(context.getResources().getIdentifier("fragment_container_view_tag", "id", context.getPackageName()));
        } catch (Exception unused) {
            numValueOf = null;
        }
        this.j = numValueOf;
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.n = new LinkedHashMap();
        try {
            HashMap map = com.microsoft.clarity.utils.h.a;
            clsA = coil3.svg.internal.a.A("com.facebook.react.views.view.ReactViewGroup");
        } catch (Exception unused2) {
        }
        this.o = clsA;
        Context context2 = this.a;
        boolean z = (context2.getResources().getConfiguration().uiMode & 48) == 32;
        try {
            color = context2.getResources().getColor(Build.VERSION.SDK_INT >= 34 ? z ? R.color.system_background_dark : R.color.system_background_light : z ? R.color.background_dark : R.color.background_light, context2.getTheme());
        } catch (Exception unused3) {
            color = z ? -16777216 : -1;
        }
        this.p = color;
    }

    public static ArrayList c(ViewGroup viewGroup) {
        try {
            ArrayList arrayList = new ArrayList();
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(viewGroup.getChildDrawingOrder(i));
                int i2 = i;
                while (i2 > 0 && ((View) arrayList.get(i2 - 1)).getZ() > childAt.getZ()) {
                    i2--;
                }
                childAt.getClass();
                arrayList.add(i2, childAt);
            }
            return arrayList;
        } catch (Exception unused) {
            int childCount2 = viewGroup.getChildCount();
            ArrayList arrayList2 = new ArrayList(childCount2);
            for (int i3 = 0; i3 < childCount2; i3++) {
                View childAt2 = viewGroup.getChildAt(i3);
                childAt2.getClass();
                arrayList2.add(childAt2);
            }
            if (arrayList2.size() > 1) {
                kotlin.collections.a0.r(arrayList2, new c(3));
            }
            return arrayList2;
        }
    }

    public static boolean d(View view, com.microsoft.clarity.models.viewhierarchy.b bVar, String str) {
        return kotlin.jvm.internal.n.d(str, bVar.b) || kotlin.jvm.internal.n.d(str, view.getClass().getName()) || kotlin.jvm.internal.n.d(str, view.getTag(com.ebay.kleinanzeigen.R.id.clarity_tag));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c6  */
    /* JADX WARN: Type inference failed for: r0v10, types: [kotlin.collections.g0] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v60, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.microsoft.clarity.models.observers.b a(android.app.Activity r26, com.microsoft.clarity.models.observers.f r27, boolean r28, boolean r29, kotlin.jvm.functions.Function1 r30, boolean r31) throws java.lang.IllegalAccessException, com.confiant.android.sdk.Error.ParserDecoding {
        /*
            Method dump skipped, instruction units count: 1470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.helpers.q.a(android.app.Activity, com.microsoft.clarity.models.observers.f, boolean, boolean, kotlin.jvm.functions.Function1, boolean):com.microsoft.clarity.models.observers.b");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x052a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x065d A[Catch: all -> 0x068e, TryCatch #5 {all -> 0x068e, blocks: (B:334:0x0659, B:336:0x065d, B:338:0x0661, B:340:0x066a, B:348:0x0698, B:350:0x06ee, B:352:0x0704, B:354:0x070d, B:355:0x0718, B:357:0x071e), top: B:418:0x0659 }] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x074b A[Catch: all -> 0x073e, TryCatch #4 {all -> 0x073e, blocks: (B:363:0x0743, B:366:0x074b, B:369:0x0751, B:371:0x0765, B:372:0x0784, B:373:0x07ab, B:375:0x07af, B:376:0x07b4, B:378:0x07b8, B:383:0x07cf, B:384:0x07e2, B:387:0x07fe, B:391:0x0821, B:396:0x0832, B:399:0x083f, B:394:0x082e, B:390:0x081e, B:401:0x0843, B:402:0x0846, B:381:0x07c7, B:359:0x072c, B:385:0x07fa), top: B:417:0x072c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017f  */
    /* JADX WARN: Type inference failed for: r11v77, types: [android.view.ViewTreeObserver$OnDrawListener, com.microsoft.clarity.helpers.g] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r30v11 */
    /* JADX WARN: Type inference failed for: r30v12 */
    /* JADX WARN: Type inference failed for: r30v13 */
    /* JADX WARN: Type inference failed for: r30v14 */
    /* JADX WARN: Type inference failed for: r30v15 */
    /* JADX WARN: Type inference failed for: r30v16 */
    /* JADX WARN: Type inference failed for: r30v17 */
    /* JADX WARN: Type inference failed for: r30v18 */
    /* JADX WARN: Type inference failed for: r30v6 */
    /* JADX WARN: Type inference failed for: r30v7 */
    /* JADX WARN: Type inference failed for: r30v8 */
    /* JADX WARN: Type inference failed for: r3v41, types: [android.view.ViewTreeObserver] */
    /* JADX WARN: Type inference failed for: r44v0, types: [android.view.View, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.microsoft.clarity.models.viewhierarchy.b b(android.view.View r44, android.view.ViewGroup r45, boolean r46, boolean r47, com.microsoft.clarity.helpers.i r48) {
        /*
            Method dump skipped, instruction units count: 2167
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.helpers.q.b(android.view.View, android.view.ViewGroup, boolean, boolean, com.microsoft.clarity.helpers.i):com.microsoft.clarity.models.viewhierarchy.b");
    }

    public final void e(long j) {
        ViewTreeObserver viewTreeObserver;
        Long lValueOf = Long.valueOf(j);
        LinkedHashMap linkedHashMap = this.k;
        k kVar = (k) linkedHashMap.get(lValueOf);
        if (kVar == null) {
            return;
        }
        View view = (View) kVar.a.get();
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnDrawListener(kVar.e);
        }
        linkedHashMap.remove(Long.valueOf(j));
    }
}
