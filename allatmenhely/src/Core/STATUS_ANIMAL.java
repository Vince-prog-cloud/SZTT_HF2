package Core;

import com.google.gson.annotations.SerializedName;

public enum STATUS_ANIMAL {
    @SerializedName("örökbefogadható")
    OROKBEFOGADHATO,

    @SerializedName("karanténban/kezelés alatt")
    KARANTENBAN_KEZELES_ALATT,

    @SerializedName("próbaidőn")
    PROBAIDON,

    @SerializedName("örökbe fogadott")
    OROKBEFOGADOTT
}