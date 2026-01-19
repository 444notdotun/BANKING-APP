package com.bankapp.bankapp.data.models;


public enum BankDetails {
        ACCESS_BANK("044", 301),
        AFRIBANK("014", 402),
        CITIBANK("023", 409),
        DIAMOND_BANK("063", 553),
        ECOBANK("050", 879),
        EQUITORIAL_TRUST_BANK("040", 104),
        FIRSTBANK("011",390 ),
        FCMB("214", 678),
        FIDELITY_BANK("070", 909),
        FINBANK("085", 898),
        GUARANTY_TRUST_BANK("058", 212),
        INTERCONTINENTAL_BANK("069",789 ),
        OCEANIC_BANK("056",653 ),
        BANK_PHB("082",809 ),
        SKYE_BANK("076", 565),
        SPRING_BANK("084", 875),
        STANBIC_IBTC("221",211 ),
        STANDARD_CHARTERED_BANK("068", 876),
        STERLING_BANK("232", 973),
        UNITED_BANK_FOR_AFRICA("033",345 ),
        UNION_BANK("032", 785),
        WEMA_BANK("035", 897),
        ZENITH_BANK("057",674 ),
        UNITY_BANK("215", 874);

    private final String code;
    private final  int bankCount;

    BankDetails(String code, int bankCount){
        this.code = code;
        this.bankCount = bankCount;
    }
    public String getCode() {
        return code;
    }

    public int getBankCount() {
        return bankCount;
    }
}
