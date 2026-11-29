package s1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f8816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m0 f8817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ m0[] f8818c;

    static {
        m0 m0Var = new m0("CamelCase", 0);
        f8816a = m0Var;
        m0 m0Var2 = new m0("PascalCase", 1);
        m0 m0Var3 = new m0("SnakeCase", 2);
        m0 m0Var4 = new m0("KebabCase", 3);
        m0 m0Var5 = new m0("NoChange", 4);
        m0 m0Var6 = new m0("NeverUseThisValueExceptDefaultValue", 5);
        f8817b = m0Var6;
        f8818c = new m0[]{m0Var, m0Var2, m0Var3, m0Var4, m0Var5, m0Var6};
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) f8818c.clone();
    }

    public final String a(String str) {
        int iOrdinal = ordinal();
        int i7 = 0;
        if (iOrdinal == 0) {
            char cCharAt = str.charAt(0);
            if (cCharAt < 'A' || cCharAt > 'Z') {
                return str;
            }
            char[] charArray = str.toCharArray();
            charArray[0] = (char) (charArray[0] + ' ');
            return new String(charArray);
        }
        if (iOrdinal == 1) {
            char cCharAt2 = str.charAt(0);
            if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                return str;
            }
            char[] charArray2 = str.toCharArray();
            charArray2[0] = (char) (charArray2[0] - ' ');
            return new String(charArray2);
        }
        if (iOrdinal == 2) {
            StringBuilder sb = new StringBuilder();
            while (i7 < str.length()) {
                char cCharAt3 = str.charAt(i7);
                if (cCharAt3 < 'A' || cCharAt3 > 'Z') {
                    sb.append(cCharAt3);
                } else {
                    char c5 = (char) (cCharAt3 + ' ');
                    if (i7 > 0) {
                        sb.append('_');
                    }
                    sb.append(c5);
                }
                i7++;
            }
            return sb.toString();
        }
        if (iOrdinal != 3) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        while (i7 < str.length()) {
            char cCharAt4 = str.charAt(i7);
            if (cCharAt4 < 'A' || cCharAt4 > 'Z') {
                sb2.append(cCharAt4);
            } else {
                char c10 = (char) (cCharAt4 + ' ');
                if (i7 > 0) {
                    sb2.append('-');
                }
                sb2.append(c10);
            }
            i7++;
        }
        return sb2.toString();
    }
}
