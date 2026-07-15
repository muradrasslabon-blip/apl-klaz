package com.microsoft.clarity;

import kotlin.c0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p implements Function1 {
    public static final b c;
    public static final b d;
    public static final b e;
    public static final b f;
    public final /* synthetic */ int b;

    static {
        int i = 1;
        c = new b(i, 0);
        d = new b(i, 1);
        e = new b(i, 2);
        f = new b(i, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i, int i2) {
        super(i);
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.b;
        c0 c0Var = c0.a;
        switch (i) {
            case 0:
                Exception exc = (Exception) obj;
                exc.getClass();
                com.microsoft.clarity.managers.g gVar = c.a;
                c.a(exc, com.microsoft.clarity.models.telemetry.d.Initialization);
                break;
            case 1:
                Exception exc2 = (Exception) obj;
                exc2.getClass();
                com.microsoft.clarity.managers.g gVar2 = c.a;
                c.a(exc2, com.microsoft.clarity.models.telemetry.d.Initialization);
                break;
            case 2:
                Exception exc3 = (Exception) obj;
                exc3.getClass();
                com.microsoft.clarity.managers.g gVar3 = c.a;
                c.a(exc3, com.microsoft.clarity.models.telemetry.d.SettingCustomTag);
                break;
            default:
                Exception exc4 = (Exception) obj;
                exc4.getClass();
                com.microsoft.clarity.managers.g gVar4 = c.a;
                c.a(exc4, com.microsoft.clarity.models.telemetry.d.StartNewClaritySession);
                break;
        }
        return c0Var;
    }
}
