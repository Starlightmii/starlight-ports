package androidx.security.crypto;

/* JADX INFO: loaded from: classes.dex */
enum EncryptedSharedPreferences$EncryptedType {
    STRING(0),
    STRING_SET(1),
    INT(2),
    LONG(3),
    FLOAT(4),
    BOOLEAN(5);

    private final int mId;

    EncryptedSharedPreferences$EncryptedType(int i9) {
        this.mId = i9;
    }

    public static EncryptedSharedPreferences$EncryptedType fromId(int i9) {
        if (i9 == 0) {
            return STRING;
        }
        if (i9 == 1) {
            return STRING_SET;
        }
        if (i9 == 2) {
            return INT;
        }
        if (i9 == 3) {
            return LONG;
        }
        if (i9 == 4) {
            return FLOAT;
        }
        if (i9 != 5) {
            return null;
        }
        return BOOLEAN;
    }

    public int getId() {
        return this.mId;
    }
}
