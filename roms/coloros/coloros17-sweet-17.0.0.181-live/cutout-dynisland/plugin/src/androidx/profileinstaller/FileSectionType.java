package androidx.profileinstaller;

/* JADX INFO: loaded from: classes2.dex */
enum FileSectionType {
    b("DEX_FILES"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("EXTRA_DESCRIPTORS"),
    c("CLASSES"),
    d("METHODS"),
    /* JADX INFO: Fake field, exist only in values array */
    EF53("AGGREGATION_COUNT");

    private final long mValue;

    FileSectionType(String str) {
        this.mValue = j;
    }

    public final long a() {
        return this.mValue;
    }
}
