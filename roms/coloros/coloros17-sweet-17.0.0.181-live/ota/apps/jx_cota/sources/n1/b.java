package n1;

/* JADX INFO: loaded from: classes.dex */
public enum b {
    JSON(".json"),
    ZIP(".zip");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7220a;

    b(String str) {
        this.f7220a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f7220a;
    }
}
