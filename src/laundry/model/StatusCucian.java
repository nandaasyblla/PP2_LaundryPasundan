package laundry.model;

public enum StatusCucian {
    DITERIMA, DICUCI, DISETRIKA, SIAP, DIAMBIL;

    public StatusCucian berikutnya() {
        return this == DIAMBIL ? null : values()[ordinal() + 1];
    }
}