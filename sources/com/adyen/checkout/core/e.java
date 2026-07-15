package com.adyen.checkout.core;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e AMERICAN_EXPRESS;
    public static final e ARGENCARD;
    public static final e BCMC;
    public static final e BIJENKORF_CARD;
    public static final e CABAL;
    public static final e CARTEBANCAIRE;
    public static final e CODENSA;
    public static final e CUP;
    public static final d Companion;
    public static final e DANKORT;
    public static final e DINERS;
    public static final e DISCOVER;
    public static final e ELO;
    public static final e FORBRUGSFORENINGEN;
    public static final e HIPER;
    public static final e HIPERCARD;
    public static final e JCB;
    public static final e KARENMILLER;
    public static final e LASER;
    public static final e MAESTRO;
    public static final e MAESTRO_UK;
    public static final e MASTERCARD;
    public static final e MCALPHABANKBONUS;
    public static final e MIR;
    public static final e NARANJA;
    public static final e OASIS;
    public static final e SHOPPING;
    public static final e SOLO;
    public static final e TROY;
    public static final e UATP;
    public static final e VISA;
    public static final e VISAALPHABANKBONUS;
    public static final e VISADANKORT;
    public static final e WAREHOUSE;
    private final Pattern pattern;
    private final String txVariant;

    static {
        Pattern patternCompile = Pattern.compile("^3[47][0-9]{0,13}$");
        patternCompile.getClass();
        e eVar = new e("AMERICAN_EXPRESS", 0, "amex", patternCompile);
        AMERICAN_EXPRESS = eVar;
        Pattern patternCompile2 = Pattern.compile("^(50)(1)\\d*$");
        patternCompile2.getClass();
        e eVar2 = new e("ARGENCARD", 1, "argencard", patternCompile2);
        ARGENCARD = eVar2;
        Pattern patternCompile3 = Pattern.compile("^((6703)[0-9]{0,15}|(479658|606005)[0-9]{0,13})$");
        patternCompile3.getClass();
        e eVar3 = new e("BCMC", 2, "bcmc", patternCompile3);
        BCMC = eVar3;
        Pattern patternCompile4 = Pattern.compile("^(5100081)[0-9]{0,9}$");
        patternCompile4.getClass();
        e eVar4 = new e("BIJENKORF_CARD", 3, "bijcard", patternCompile4);
        BIJENKORF_CARD = eVar4;
        Pattern patternCompile5 = Pattern.compile("^(58|6[03])([03469])\\d*$");
        patternCompile5.getClass();
        e eVar5 = new e("CABAL", 4, "cabal", patternCompile5);
        CABAL = eVar5;
        Pattern patternCompile6 = Pattern.compile("^[4-6][0-9]{0,15}$");
        patternCompile6.getClass();
        e eVar6 = new e("CARTEBANCAIRE", 5, "cartebancaire", patternCompile6);
        CARTEBANCAIRE = eVar6;
        Pattern patternCompile7 = Pattern.compile("^(590712)[0-9]{0,10}$");
        patternCompile7.getClass();
        e eVar7 = new e("CODENSA", 6, "codensa", patternCompile7);
        CODENSA = eVar7;
        Pattern patternCompile8 = Pattern.compile("^(62|81)[0-9]{0,17}$");
        patternCompile8.getClass();
        e eVar8 = new e("CUP", 7, "cup", patternCompile8);
        CUP = eVar8;
        Pattern patternCompile9 = Pattern.compile("^(5019)[0-9]{0,12}$");
        patternCompile9.getClass();
        e eVar9 = new e("DANKORT", 8, "dankort", patternCompile9);
        DANKORT = eVar9;
        Pattern patternCompile10 = Pattern.compile("^(36)[0-9]{0,12}$");
        patternCompile10.getClass();
        e eVar10 = new e("DINERS", 9, "diners", patternCompile10);
        DINERS = eVar10;
        Pattern patternCompile11 = Pattern.compile("^(6011[0-9]{0,12}|(644|645|646|647|648|649)[0-9]{0,13}|65[0-9]{0,14})$");
        patternCompile11.getClass();
        e eVar11 = new e("DISCOVER", 10, "discover", patternCompile11);
        DISCOVER = eVar11;
        Pattern patternCompile12 = Pattern.compile("^((((506699)|(506770)|(506771)|(506772)|(506773)|(506774)|(506775)|(506776)|(506777)|(506778)|(401178)|(438935)|(451416)|(457631)|(457632)|(504175)|(627780)|(636368)|(636297))[0-9]{0,10})|((50676)|(50675)|(50674)|(50673)|(50672)|(50671)|(50670))[0-9]{0,11})$");
        patternCompile12.getClass();
        e eVar12 = new e("ELO", 11, "elo", patternCompile12);
        ELO = eVar12;
        Pattern patternCompile13 = Pattern.compile("^(60)(0)\\d*$");
        patternCompile13.getClass();
        e eVar13 = new e("FORBRUGSFORENINGEN", 12, "forbrugsforeningen", patternCompile13);
        FORBRUGSFORENINGEN = eVar13;
        Pattern patternCompile14 = Pattern.compile("^(450903)[0-9]{0,10}$");
        patternCompile14.getClass();
        e eVar14 = new e("VISAALPHABANKBONUS", 13, "visaalphabankbonus", patternCompile14);
        VISAALPHABANKBONUS = eVar14;
        Pattern patternCompile15 = Pattern.compile("^(510099)[0-9]{0,10}$");
        patternCompile15.getClass();
        e eVar15 = new e("MCALPHABANKBONUS", 14, "mcalphabankbonus", patternCompile15);
        MCALPHABANKBONUS = eVar15;
        Pattern patternCompile16 = Pattern.compile("^(637095|637599|637609|637612)[0-9]{0,10}$");
        patternCompile16.getClass();
        e eVar16 = new e("HIPER", 15, "hiper", patternCompile16);
        HIPER = eVar16;
        Pattern patternCompile17 = Pattern.compile("^(606282)[0-9]{0,10}$");
        patternCompile17.getClass();
        e eVar17 = new e("HIPERCARD", 16, "hipercard", patternCompile17);
        HIPERCARD = eVar17;
        Pattern patternCompile18 = Pattern.compile("^(352[8,9]{1}[0-9]{0,15}|35[4-8]{1}[0-9]{0,16})$");
        patternCompile18.getClass();
        e eVar18 = new e("JCB", 17, "jcb", patternCompile18);
        JCB = eVar18;
        Pattern patternCompile19 = Pattern.compile("^(982616)[0-9]{0,10}$");
        patternCompile19.getClass();
        e eVar19 = new e("OASIS", 18, "oasis", patternCompile19);
        OASIS = eVar19;
        Pattern patternCompile20 = Pattern.compile("^(98261465)[0-9]{0,8}$");
        patternCompile20.getClass();
        e eVar20 = new e("KARENMILLER", 19, "karenmillen", patternCompile20);
        KARENMILLER = eVar20;
        Pattern patternCompile21 = Pattern.compile("^(982633)[0-9]{0,10}$");
        patternCompile21.getClass();
        e eVar21 = new e("WAREHOUSE", 20, "warehouse", patternCompile21);
        WAREHOUSE = eVar21;
        Pattern patternCompile22 = Pattern.compile("^(6304|6706|6709|6771)[0-9]{0,15}$");
        patternCompile22.getClass();
        e eVar22 = new e("LASER", 21, "laser", patternCompile22);
        LASER = eVar22;
        Pattern patternCompile23 = Pattern.compile("^(5[0|6-8][0-9]{0,17}|6[0-9]{0,18})$");
        patternCompile23.getClass();
        e eVar23 = new e("MAESTRO", 22, "maestro", patternCompile23);
        MAESTRO = eVar23;
        Pattern patternCompile24 = Pattern.compile("^(6759)[0-9]{0,15}$");
        patternCompile24.getClass();
        e eVar24 = new e("MAESTRO_UK", 23, "maestrouk", patternCompile24);
        MAESTRO_UK = eVar24;
        Pattern patternCompile25 = Pattern.compile("^(5[1-5][0-9]{0,14}|2[2-7][0-9]{0,14})$");
        patternCompile25.getClass();
        e eVar25 = new e("MASTERCARD", 24, "mc", patternCompile25);
        MASTERCARD = eVar25;
        Pattern patternCompile26 = Pattern.compile("^(220)[0-9]{0,16}$");
        patternCompile26.getClass();
        e eVar26 = new e("MIR", 25, "mir", patternCompile26);
        MIR = eVar26;
        Pattern patternCompile27 = Pattern.compile("^(37|40|5[28])([279])\\d*$");
        patternCompile27.getClass();
        e eVar27 = new e("NARANJA", 26, "naranja", patternCompile27);
        NARANJA = eVar27;
        Pattern patternCompile28 = Pattern.compile("^(27|58|60)([39])\\d*$");
        patternCompile28.getClass();
        e eVar28 = new e("SHOPPING", 27, "shopping", patternCompile28);
        SHOPPING = eVar28;
        Pattern patternCompile29 = Pattern.compile("^(6767)[0-9]{0,15}$");
        patternCompile29.getClass();
        e eVar29 = new e("SOLO", 28, "solo", patternCompile29);
        SOLO = eVar29;
        Pattern patternCompile30 = Pattern.compile("^(97)(9)\\d*$");
        patternCompile30.getClass();
        e eVar30 = new e("TROY", 29, "troy", patternCompile30);
        TROY = eVar30;
        Pattern patternCompile31 = Pattern.compile("^1[0-9]{0,14}$");
        patternCompile31.getClass();
        e eVar31 = new e("UATP", 30, "uatp", patternCompile31);
        UATP = eVar31;
        Pattern patternCompile32 = Pattern.compile("^4[0-9]{0,18}$");
        patternCompile32.getClass();
        e eVar32 = new e("VISA", 31, "visa", patternCompile32);
        VISA = eVar32;
        Pattern patternCompile33 = Pattern.compile("^(4571)[0-9]{0,12}$");
        patternCompile33.getClass();
        e eVar33 = new e("VISADANKORT", 32, "visadankort", patternCompile33);
        VISADANKORT = eVar33;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9, eVar10, eVar11, eVar12, eVar13, eVar14, eVar15, eVar16, eVar17, eVar18, eVar19, eVar20, eVar21, eVar22, eVar23, eVar24, eVar25, eVar26, eVar27, eVar28, eVar29, eVar30, eVar31, eVar32, eVar33};
        $VALUES = eVarArr;
        $ENTRIES = new kotlin.enums.b(eVarArr);
        Companion = new d();
    }

    public e(String str, int i, String str2, Pattern pattern) {
        this.txVariant = str2;
        this.pattern = pattern;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }

    public final String a() {
        return this.txVariant;
    }

    public final boolean b(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile("\\s");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        strReplaceAll.getClass();
        Matcher matcher = this.pattern.matcher(strReplaceAll);
        return matcher.matches() || matcher.hitEnd();
    }
}
