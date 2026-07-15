package com.caverock.androidsvg;

import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c3 {
    private static final /* synthetic */ c3[] $VALUES;
    public static final c3 SWITCH;
    public static final c3 UNSUPPORTED;
    public static final c3 a;
    private static final Map<String, c3> cache;
    public static final c3 circle;
    public static final c3 clipPath;
    public static final c3 defs;
    public static final c3 desc;
    public static final c3 ellipse;
    public static final c3 g;
    public static final c3 image;
    public static final c3 line;
    public static final c3 linearGradient;
    public static final c3 marker;
    public static final c3 mask;
    public static final c3 path;
    public static final c3 pattern;
    public static final c3 polygon;
    public static final c3 polyline;
    public static final c3 radialGradient;
    public static final c3 rect;
    public static final c3 solidColor;
    public static final c3 stop;
    public static final c3 style;
    public static final c3 svg;
    public static final c3 symbol;
    public static final c3 text;
    public static final c3 textPath;
    public static final c3 title;
    public static final c3 tref;
    public static final c3 tspan;
    public static final c3 use;
    public static final c3 view;

    static {
        c3 c3Var = new c3("svg", 0);
        svg = c3Var;
        c3 c3Var2 = new c3("a", 1);
        a = c3Var2;
        c3 c3Var3 = new c3("circle", 2);
        circle = c3Var3;
        c3 c3Var4 = new c3("clipPath", 3);
        clipPath = c3Var4;
        c3 c3Var5 = new c3("defs", 4);
        defs = c3Var5;
        c3 c3Var6 = new c3("desc", 5);
        desc = c3Var6;
        c3 c3Var7 = new c3("ellipse", 6);
        ellipse = c3Var7;
        c3 c3Var8 = new c3("g", 7);
        g = c3Var8;
        c3 c3Var9 = new c3("image", 8);
        image = c3Var9;
        c3 c3Var10 = new c3("line", 9);
        line = c3Var10;
        c3 c3Var11 = new c3("linearGradient", 10);
        linearGradient = c3Var11;
        c3 c3Var12 = new c3("marker", 11);
        marker = c3Var12;
        c3 c3Var13 = new c3("mask", 12);
        mask = c3Var13;
        c3 c3Var14 = new c3("path", 13);
        path = c3Var14;
        c3 c3Var15 = new c3("pattern", 14);
        pattern = c3Var15;
        c3 c3Var16 = new c3("polygon", 15);
        polygon = c3Var16;
        c3 c3Var17 = new c3("polyline", 16);
        polyline = c3Var17;
        c3 c3Var18 = new c3("radialGradient", 17);
        radialGradient = c3Var18;
        c3 c3Var19 = new c3("rect", 18);
        rect = c3Var19;
        c3 c3Var20 = new c3("solidColor", 19);
        solidColor = c3Var20;
        c3 c3Var21 = new c3("stop", 20);
        stop = c3Var21;
        c3 c3Var22 = new c3("style", 21);
        style = c3Var22;
        c3 c3Var23 = new c3("SWITCH", 22);
        SWITCH = c3Var23;
        c3 c3Var24 = new c3("symbol", 23);
        symbol = c3Var24;
        c3 c3Var25 = new c3("text", 24);
        text = c3Var25;
        c3 c3Var26 = new c3("textPath", 25);
        textPath = c3Var26;
        c3 c3Var27 = new c3("title", 26);
        title = c3Var27;
        c3 c3Var28 = new c3("tref", 27);
        tref = c3Var28;
        c3 c3Var29 = new c3("tspan", 28);
        tspan = c3Var29;
        c3 c3Var30 = new c3("use", 29);
        use = c3Var30;
        c3 c3Var31 = new c3("view", 30);
        view = c3Var31;
        c3 c3Var32 = new c3("UNSUPPORTED", 31);
        UNSUPPORTED = c3Var32;
        $VALUES = new c3[]{c3Var, c3Var2, c3Var3, c3Var4, c3Var5, c3Var6, c3Var7, c3Var8, c3Var9, c3Var10, c3Var11, c3Var12, c3Var13, c3Var14, c3Var15, c3Var16, c3Var17, c3Var18, c3Var19, c3Var20, c3Var21, c3Var22, c3Var23, c3Var24, c3Var25, c3Var26, c3Var27, c3Var28, c3Var29, c3Var30, c3Var31, c3Var32};
        cache = new HashMap();
        for (c3 c3Var33 : values()) {
            if (c3Var33 == SWITCH) {
                cache.put("switch", c3Var33);
            } else if (c3Var33 != UNSUPPORTED) {
                cache.put(c3Var33.name(), c3Var33);
            }
        }
    }

    public static c3 a(String str) {
        c3 c3Var = cache.get(str);
        return c3Var != null ? c3Var : UNSUPPORTED;
    }

    public static c3 valueOf(String str) {
        return (c3) Enum.valueOf(c3.class, str);
    }

    public static c3[] values() {
        return (c3[]) $VALUES.clone();
    }
}
