package com.adyen.checkout.ui.core.internal.ui;

import com.ebay.kleinanzeigen.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g BR;
    public static final g CA;
    public static final f Companion;
    public static final g DEFAULT;
    public static final g GB;
    public static final g US;
    private final e apartmentSuite;
    private final e city;
    private final e country;
    private final e houseNumber;
    private final e postalCode;
    private final e stateProvince;
    private final e street;

    static {
        Integer numValueOf = Integer.valueOf(R.style.AdyenCheckout_StreetInput_Optional);
        e eVar = new e(R.style.AdyenCheckout_StreetInput, numValueOf, true);
        Integer numValueOf2 = Integer.valueOf(R.style.AdyenCheckout_HouseNumberInput_Optional);
        e eVar2 = new e(R.style.AdyenCheckout_HouseNumberInput, numValueOf2, true);
        Integer numValueOf3 = Integer.valueOf(R.style.AdyenCheckout_ApartmentSuiteInput_Optional);
        e eVar3 = new e(R.style.AdyenCheckout_ApartmentSuiteInput, numValueOf3, false);
        Integer numValueOf4 = Integer.valueOf(R.style.AdyenCheckout_PostalCodeInput_Optional);
        e eVar4 = new e(R.style.AdyenCheckout_PostalCodeInput, numValueOf4, true);
        Integer numValueOf5 = Integer.valueOf(R.style.AdyenCheckout_CityInput_Optional);
        g gVar = new g("BR", 0, eVar, eVar2, eVar3, eVar4, new e(R.style.AdyenCheckout_CityInput, numValueOf5, true), new e(R.style.AdyenCheckout_DropdownTextInputLayout_StatesInput, null, true), new e(R.style.AdyenCheckout_DropdownTextInputLayout_CountryInput, null, true));
        BR = gVar;
        Integer numValueOf6 = Integer.valueOf(R.style.AdyenCheckout_AddressInput_Optional);
        g gVar2 = new g("CA", 1, new e(R.style.AdyenCheckout_AddressInput, numValueOf6, true), new e(0, 0, false), new e(R.style.AdyenCheckout_ApartmentSuiteInput, numValueOf3, false), new e(R.style.AdyenCheckout_PostalCodeInput, numValueOf4, true), new e(R.style.AdyenCheckout_CityInput, numValueOf5, true), new e(R.style.AdyenCheckout_ProvinceTerritoryInput, null, true), new e(R.style.AdyenCheckout_DropdownTextInputLayout_CountryInput, null, true));
        CA = gVar2;
        g gVar3 = new g("GB", 2, new e(R.style.AdyenCheckout_StreetInput, numValueOf, true), new e(R.style.AdyenCheckout_HouseNumberInput, numValueOf2, true), new e(0, 0, false), new e(R.style.AdyenCheckout_PostalCodeInput, numValueOf4, true), new e(R.style.AdyenCheckout_CityTownInput, Integer.valueOf(R.style.AdyenCheckout_CityTownInput_Optional), true), new e(0, 0, false), new e(R.style.AdyenCheckout_DropdownTextInputLayout_CountryInput, null, true));
        GB = gVar3;
        g gVar4 = new g("US", 3, new e(R.style.AdyenCheckout_AddressInput, numValueOf6, true), new e(0, 0, false), new e(R.style.AdyenCheckout_ApartmentSuiteInput, numValueOf3, false), new e(R.style.AdyenCheckout_ZipCodeInput, Integer.valueOf(R.style.AdyenCheckout_ZipCodeInput_Optional), true), new e(R.style.AdyenCheckout_CityInput, numValueOf5, true), new e(R.style.AdyenCheckout_DropdownTextInputLayout_StatesInput, null, true), new e(R.style.AdyenCheckout_DropdownTextInputLayout_CountryInput, null, true));
        US = gVar4;
        g gVar5 = new g("DEFAULT", 4, new e(R.style.AdyenCheckout_StreetInput, numValueOf, true), new e(R.style.AdyenCheckout_HouseNumberInput, numValueOf2, true), new e(R.style.AdyenCheckout_ApartmentSuiteInput, numValueOf3, false), new e(R.style.AdyenCheckout_PostalCodeInput, numValueOf4, true), new e(R.style.AdyenCheckout_CityInput, numValueOf5, true), new e(R.style.AdyenCheckout_ProvinceTerritoryInput, Integer.valueOf(R.style.AdyenCheckout_ProvinceTerritoryInput_Optional), true), new e(R.style.AdyenCheckout_DropdownTextInputLayout_CountryInput, null, true));
        DEFAULT = gVar5;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5};
        $VALUES = gVarArr;
        $ENTRIES = new kotlin.enums.b(gVarArr);
        Companion = new f();
    }

    public g(String str, int i, e eVar, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7) {
        this.street = eVar;
        this.houseNumber = eVar2;
        this.apartmentSuite = eVar3;
        this.postalCode = eVar4;
        this.city = eVar5;
        this.stateProvince = eVar6;
        this.country = eVar7;
    }

    public static kotlin.enums.a d() {
        return $ENTRIES;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    public final e a() {
        return this.apartmentSuite;
    }

    public final e b() {
        return this.city;
    }

    public final e c() {
        return this.country;
    }

    public final e e() {
        return this.houseNumber;
    }

    public final e f() {
        return this.postalCode;
    }

    public final e g() {
        return this.stateProvince;
    }

    public final e h() {
        return this.street;
    }
}
