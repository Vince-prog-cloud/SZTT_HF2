package Core;

import com.google.gson.annotations.SerializedName;

public enum STATUS {
    @SerializedName("elbírálás alatt")
    ELBIRALAS_ALATT,

    @SerializedName("elfogadott")
    ELFOGADVA,

    @SerializedName("elutasított")
    ELUTASITVA
}