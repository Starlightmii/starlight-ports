package x1;

import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f10278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10280c;
    public final int d;

    public i0(i0 i0Var, Object obj, Object obj2, int i7) {
        this.f10278a = i0Var;
        this.f10279b = obj;
        this.f10280c = obj2;
        this.d = i7;
    }

    public final void a(StringBuilder sb) {
        i0 i0Var = this.f10278a;
        if (i0Var == null) {
            sb.append('$');
            return;
        }
        i0Var.a(sb);
        Object obj = this.f10280c;
        if (obj == null) {
            sb.append(".null");
            return;
        }
        if (obj instanceof Integer) {
            sb.append('[');
            sb.append(((Integer) obj).intValue());
            sb.append(']');
            return;
        }
        sb.append('.');
        String string = obj.toString();
        for (int i7 = 0; i7 < string.length(); i7++) {
            char cCharAt = string.charAt(i7);
            if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'A' || cCharAt > 'Z') && ((cCharAt < 'a' || cCharAt > 'z') && cCharAt <= 128))) {
                for (int i10 = 0; i10 < string.length(); i10++) {
                    char cCharAt2 = string.charAt(i10);
                    if (cCharAt2 == '\\') {
                        sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                        sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                        sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                    } else {
                        if ((cCharAt2 >= '0' && cCharAt2 <= '9') || ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || ((cCharAt2 >= 'a' && cCharAt2 <= 'z') || cCharAt2 > 128))) {
                            sb.append(cCharAt2);
                        } else if (cCharAt2 == '\"') {
                            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                        } else {
                            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                        }
                    }
                    sb.append(cCharAt2);
                }
                return;
            }
        }
        sb.append(string);
    }

    public final String toString() {
        if (this.f10278a == null) {
            return "$";
        }
        StringBuilder sb = new StringBuilder();
        a(sb);
        return sb.toString();
    }
}
