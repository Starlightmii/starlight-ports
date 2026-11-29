package g0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f5839e = new byte[1792];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f5840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5842c;
    public char d;

    static {
        for (int i7 = 0; i7 < 1792; i7++) {
            f5839e[i7] = Character.getDirectionality(i7);
        }
    }

    public a(CharSequence charSequence) {
        this.f5840a = charSequence;
        this.f5841b = charSequence.length();
    }

    public final byte a() {
        int i7 = this.f5842c - 1;
        CharSequence charSequence = this.f5840a;
        char cCharAt = charSequence.charAt(i7);
        this.d = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(charSequence, this.f5842c);
            this.f5842c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.f5842c--;
        char c5 = this.d;
        return c5 < 1792 ? f5839e[c5] : Character.getDirectionality(c5);
    }
}
