package r7;

/* JADX INFO: loaded from: classes.dex */
public enum a {
    JSON(".json"),
    ZIP(".zip");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8508a;

    a(String str) {
        this.f8508a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f8508a;
    }
}
