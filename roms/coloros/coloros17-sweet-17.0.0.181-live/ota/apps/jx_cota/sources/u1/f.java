package u1;

import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f9551e = new f(0, null, 1443168256, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f9552f = new f(1, null, 1509950721, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f9553g = new f(2, null, 1124075009, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f9554h = new f(3, null, 1107297537, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f9555i = new f(4, null, 1392510721, 1);
    public static final f j = new f(5, null, 1224736769, 1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f9556k = new f(6, null, 1174536705, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f f9557l = new f(7, null, 1241579778, 1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final f f9558m = new f(8, null, 1141048066, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f9560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9561c;
    public final int d;

    public f(int i7, char[] cArr, int i10, int i11) {
        this.f9559a = i7;
        this.f9560b = cArr;
        this.f9561c = i10;
        this.d = i11;
    }

    public static f b(int i7, char[] cArr) {
        char c5;
        char c10 = cArr[i7];
        if (c10 == 'F') {
            return f9556k;
        }
        if (c10 == 'S') {
            return f9555i;
        }
        if (c10 == 'V') {
            return f9551e;
        }
        if (c10 == 'I') {
            return j;
        }
        if (c10 == 'J') {
            return f9557l;
        }
        if (c10 == 'Z') {
            return f9552f;
        }
        if (c10 != '[') {
            switch (c10) {
                case 'B':
                    return f9554h;
                case 'C':
                    return f9553g;
                case 'D':
                    return f9558m;
                default:
                    int i10 = 1;
                    while (cArr[i7 + i10] != ';') {
                        i10++;
                    }
                    return new f(10, cArr, i7 + 1, i10 - 1);
            }
        }
        int i11 = 1;
        while (true) {
            c5 = cArr[i7 + i11];
            if (c5 != '[') {
                break;
            }
            i11++;
        }
        if (c5 == 'L') {
            do {
                i11++;
            } while (cArr[i7 + i11] != ';');
        }
        return new f(9, cArr, i7, i11 + 1);
    }

    public static f c(String str) {
        return b(0, str.toCharArray());
    }

    public final String a() {
        int i7 = this.f9559a;
        int i10 = this.f9561c;
        char[] cArr = this.f9560b;
        switch (i7) {
            case 0:
                return "void";
            case 1:
                return "boolean";
            case 2:
                return "char";
            case 3:
                return "byte";
            case 4:
                return "short";
            case 5:
                return "int";
            case 6:
                return "float";
            case 7:
                return "long";
            case 8:
                return "double";
            case 9:
                int i11 = 1;
                int i12 = 1;
                while (cArr[i10 + i12] == '[') {
                    i12++;
                }
                StringBuilder sb = new StringBuilder(b(i12 + i10, cArr).a());
                while (cArr[i10 + i11] == '[') {
                    i11++;
                }
                while (i11 > 0) {
                    sb.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                    i11--;
                }
                return sb.toString();
            default:
                return new String(cArr, i10, this.d).replace(IOUtils.DIR_SEPARATOR_UNIX, '.');
        }
    }
}
