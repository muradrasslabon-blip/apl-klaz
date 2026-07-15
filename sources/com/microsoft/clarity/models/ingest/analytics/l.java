package com.microsoft.clarity.models.ingest.analytics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {
    private static final /* synthetic */ l[] $VALUES;
    public static final l Automation;
    public static final l BestRating;
    public static final l CartDiscount;
    public static final l CartPrice;
    public static final l CartShipping;
    public static final l CartTax;
    public static final l CartTotal;
    public static final l ClientTimestamp;
    public static final l ColorDepth;
    public static final l CumulativeLayoutShift;
    public static final l DeviceMemory;
    public static final l EventCount;
    public static final l FirstInputDelay;
    public static final l HardwareConcurrency;
    public static final l Iframed;
    public static final l InvokeCount;
    public static final l LargestPaint;
    public static final l LayoutCost;
    public static final l LongTaskCount;
    public static final l MaxTouchPoints;
    public static final l Mobile;
    public static final l Playback;
    public static final l ProductPrice;
    public static final l RatingCount;
    public static final l RatingValue;
    public static final l ReviewCount;
    public static final l ScreenHeight;
    public static final l ScreenWidth;
    public static final l SinglePage;
    public static final l ThreadBlockedTime;
    public static final l TotalBytes;
    public static final l TotalCost;
    public static final l UploadTime;
    public static final l UsedMemory;
    public static final l WorstRating;

    static {
        l lVar = new l("ClientTimestamp", 0);
        ClientTimestamp = lVar;
        l lVar2 = new l("Playback", 1);
        Playback = lVar2;
        l lVar3 = new l("TotalBytes", 2);
        TotalBytes = lVar3;
        l lVar4 = new l("LayoutCost", 3);
        LayoutCost = lVar4;
        l lVar5 = new l("TotalCost", 4);
        TotalCost = lVar5;
        l lVar6 = new l("InvokeCount", 5);
        InvokeCount = lVar6;
        l lVar7 = new l("ThreadBlockedTime", 6);
        ThreadBlockedTime = lVar7;
        l lVar8 = new l("LongTaskCount", 7);
        LongTaskCount = lVar8;
        l lVar9 = new l("LargestPaint", 8);
        LargestPaint = lVar9;
        l lVar10 = new l("CumulativeLayoutShift", 9);
        CumulativeLayoutShift = lVar10;
        l lVar11 = new l("FirstInputDelay", 10);
        FirstInputDelay = lVar11;
        l lVar12 = new l("RatingValue", 11);
        RatingValue = lVar12;
        l lVar13 = new l("RatingCount", 12);
        RatingCount = lVar13;
        l lVar14 = new l("ProductPrice", 13);
        ProductPrice = lVar14;
        l lVar15 = new l("ScreenWidth", 14);
        ScreenWidth = lVar15;
        l lVar16 = new l("ScreenHeight", 15);
        ScreenHeight = lVar16;
        l lVar17 = new l("ColorDepth", 16);
        ColorDepth = lVar17;
        l lVar18 = new l("ReviewCount", 17);
        ReviewCount = lVar18;
        l lVar19 = new l("BestRating", 18);
        BestRating = lVar19;
        l lVar20 = new l("WorstRating", 19);
        WorstRating = lVar20;
        l lVar21 = new l("CartPrice", 20);
        CartPrice = lVar21;
        l lVar22 = new l("CartShipping", 21);
        CartShipping = lVar22;
        l lVar23 = new l("CartDiscount", 22);
        CartDiscount = lVar23;
        l lVar24 = new l("CartTax", 23);
        CartTax = lVar24;
        l lVar25 = new l("CartTotal", 24);
        CartTotal = lVar25;
        l lVar26 = new l("EventCount", 25);
        EventCount = lVar26;
        l lVar27 = new l("Automation", 26);
        Automation = lVar27;
        l lVar28 = new l("Mobile", 27);
        Mobile = lVar28;
        l lVar29 = new l("UploadTime", 28);
        UploadTime = lVar29;
        l lVar30 = new l("SinglePage", 29);
        SinglePage = lVar30;
        l lVar31 = new l("UsedMemory", 30);
        UsedMemory = lVar31;
        l lVar32 = new l("Iframed", 31);
        Iframed = lVar32;
        l lVar33 = new l("MaxTouchPoints", 32);
        MaxTouchPoints = lVar33;
        l lVar34 = new l("HardwareConcurrency", 33);
        HardwareConcurrency = lVar34;
        l lVar35 = new l("DeviceMemory", 34);
        DeviceMemory = lVar35;
        $VALUES = new l[]{lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9, lVar10, lVar11, lVar12, lVar13, lVar14, lVar15, lVar16, lVar17, lVar18, lVar19, lVar20, lVar21, lVar22, lVar23, lVar24, lVar25, lVar26, lVar27, lVar28, lVar29, lVar30, lVar31, lVar32, lVar33, lVar34, lVar35};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) $VALUES.clone();
    }
}
