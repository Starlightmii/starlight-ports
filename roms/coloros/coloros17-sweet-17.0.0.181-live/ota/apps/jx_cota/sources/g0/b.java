package g0;

import android.text.SpannableStringBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f5843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f5844c;
    public static final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f5845e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5846a;

    static {
        g gVar = h.f5855c;
        f5843b = Character.toString((char) 8206);
        f5844c = Character.toString((char) 8207);
        d = new b(false);
        f5845e = new b(true);
    }

    public b(boolean z10) {
        g gVar = h.f5853a;
        this.f5846a = z10;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        a aVar = new a(charSequence);
        aVar.f5842c = 0;
        int i7 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = aVar.f5842c;
            if (i12 < aVar.f5841b && i7 == 0) {
                CharSequence charSequence2 = aVar.f5840a;
                char cCharAt = charSequence2.charAt(i12);
                aVar.d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, aVar.f5842c);
                    aVar.f5842c = Character.charCount(iCodePointAt) + aVar.f5842c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    aVar.f5842c++;
                    char c5 = aVar.d;
                    directionality = c5 < 1792 ? a.f5839e[c5] : Character.getDirectionality(c5);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i11 == 0) {
                            return 1;
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i11++;
                                i10 = -1;
                                continue;
                            case 16:
                            case 17:
                                i11++;
                                i10 = 1;
                                continue;
                            case 18:
                                i11--;
                                i10 = 0;
                                continue;
                        }
                    }
                } else if (i11 == 0) {
                    return -1;
                }
                i7 = i11;
            }
        }
        if (i7 != 0) {
            if (i10 == 0) {
                while (aVar.f5842c > 0) {
                    switch (aVar.a()) {
                        case 14:
                        case 15:
                            if (i7 == i11) {
                                return -1;
                            }
                            i11--;
                            break;
                        case 16:
                        case 17:
                            if (i7 == i11) {
                                return 1;
                            }
                            i11--;
                            break;
                        case 18:
                            i11++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i10;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        a aVar = new a(charSequence);
        aVar.f5842c = aVar.f5841b;
        int i7 = 0;
        while (true) {
            int i10 = i7;
            while (aVar.f5842c > 0) {
                byte bA = aVar.a();
                if (bA == 0) {
                    if (i7 == 0) {
                        return -1;
                    }
                    if (i10 == 0) {
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i7 == 0) {
                        return 1;
                    }
                    if (i10 == 0) {
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i10 == i7) {
                                return -1;
                            }
                            i7--;
                            break;
                        case 16:
                        case 17:
                            if (i10 == i7) {
                                return 1;
                            }
                            i7--;
                            break;
                        case 18:
                            i7++;
                            break;
                        default:
                            if (i10 != 0) {
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    public final SpannableStringBuilder c(CharSequence charSequence) {
        String str;
        g gVar = h.f5855c;
        if (charSequence == null) {
            return null;
        }
        boolean zB = gVar.b(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zB2 = (zB ? h.f5854b : h.f5853a).b(charSequence, charSequence.length());
        String str2 = "";
        String str3 = f5844c;
        String str4 = f5843b;
        boolean z10 = this.f5846a;
        if (z10 || !(zB2 || a(charSequence) == 1)) {
            str = (!z10 || (zB2 && a(charSequence) != -1)) ? "" : str3;
        } else {
            str = str4;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (zB != z10) {
            spannableStringBuilder.append(zB ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zB3 = (zB ? h.f5854b : h.f5853a).b(charSequence, charSequence.length());
        if (!z10 && (zB3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z10 && (!zB3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
