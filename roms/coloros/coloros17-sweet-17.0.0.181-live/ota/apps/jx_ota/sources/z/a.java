package z;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f13691e = new byte[1792];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f13692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13693b;
    public int c;
    public char d;

    static {
        for (int i9 = 0; i9 < 1792; i9++) {
            f13691e[i9] = Character.getDirectionality(i9);
        }
    }

    public a(CharSequence charSequence) {
        this.f13692a = charSequence;
        this.f13693b = charSequence.length();
    }

    public final byte a() {
        int i9 = this.c - 1;
        CharSequence charSequence = this.f13692a;
        char cCharAt = charSequence.charAt(i9);
        this.d = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(charSequence, this.c);
            this.c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.c--;
        char c = this.d;
        return c < 1792 ? f13691e[c] : Character.getDirectionality(c);
    }
}
