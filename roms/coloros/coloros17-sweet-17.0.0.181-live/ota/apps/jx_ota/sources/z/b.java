package z;

import android.text.SpannableStringBuilder;
import com.oplus.ota.shelf.r;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f13694b;
    public static final String c;
    public static final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f13695e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13696a;

    static {
        r rVar = g.c;
        f13694b = Character.toString((char) 8206);
        c = Character.toString((char) 8207);
        d = new b(false);
        f13695e = new b(true);
    }

    public b(boolean z10) {
        r rVar = g.f13700a;
        this.f13696a = z10;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        a aVar = new a(charSequence);
        aVar.c = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = aVar.c;
            if (i12 < aVar.f13693b && i9 == 0) {
                CharSequence charSequence2 = aVar.f13692a;
                char cCharAt = charSequence2.charAt(i12);
                aVar.d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(charSequence2, aVar.c);
                    aVar.c = Character.charCount(iCodePointAt) + aVar.c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    aVar.c++;
                    char c4 = aVar.d;
                    directionality = c4 < 1792 ? a.f13691e[c4] : Character.getDirectionality(c4);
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
                i9 = i11;
            }
        }
        if (i9 == 0) {
            return 0;
        }
        if (i10 != 0) {
            return i10;
        }
        while (aVar.c > 0) {
            switch (aVar.a()) {
                case 14:
                case 15:
                    if (i9 == i11) {
                        return -1;
                    }
                    i11--;
                    break;
                case 16:
                case 17:
                    if (i9 == i11) {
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
        return 0;
    }

    public static int b(CharSequence charSequence) {
        a aVar = new a(charSequence);
        aVar.c = aVar.f13693b;
        int i9 = 0;
        while (true) {
            int i10 = i9;
            while (aVar.c > 0) {
                byte bA = aVar.a();
                if (bA == 0) {
                    if (i9 == 0) {
                        return -1;
                    }
                    if (i10 == 0) {
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i9 == 0) {
                        return 1;
                    }
                    if (i10 == 0) {
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i10 == i9) {
                                return -1;
                            }
                            i9--;
                            break;
                        case 16:
                        case 17:
                            if (i10 == i9) {
                                return 1;
                            }
                            i9--;
                            break;
                        case 18:
                            i9++;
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
        r rVar = g.c;
        if (charSequence == null) {
            return null;
        }
        boolean zB = rVar.b(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zB2 = (zB ? g.f13701b : g.f13700a).b(charSequence.length(), charSequence);
        String str2 = "";
        String str3 = c;
        String str4 = f13694b;
        boolean z10 = this.f13696a;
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
        boolean zB3 = (zB ? g.f13701b : g.f13700a).b(charSequence.length(), charSequence);
        if (!z10 && (zB3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z10 && (!zB3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
