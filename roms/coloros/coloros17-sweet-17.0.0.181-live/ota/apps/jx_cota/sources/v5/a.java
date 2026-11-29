package v5;

/* JADX INFO: loaded from: classes.dex */
public enum a {
    /* JADX INFO: Fake field, exist only in values array */
    HIGN_END(1),
    MID_END(2),
    /* JADX INFO: Fake field, exist only in values array */
    LOW_END(3),
    /* JADX INFO: Fake field, exist only in values array */
    ULTRA_LOW_END(4);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9820a;

    a(int i7) {
        this.f9820a = i7;
    }

    public static void a(int i7) {
        for (a aVar : values()) {
            if (aVar.f9820a == i7) {
                return;
            }
        }
        throw new IllegalArgumentException("AnimLevel Invalid int value");
    }
}
