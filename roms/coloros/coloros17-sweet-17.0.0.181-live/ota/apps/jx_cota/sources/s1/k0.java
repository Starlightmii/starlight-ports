package s1;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements Cloneable, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8804b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f8805c;
    public Boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8806e;

    public k0(String str) {
        this.f8806e = str;
        n();
        o();
    }

    public static final boolean j(char c5) {
        return c5 == ' ' || c5 == '\t' || c5 == '\r' || c5 == '\n' || c5 == '\f' || c5 == '\b';
    }

    /* JADX WARN: Code duplicated, block: B:128:0x019d  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:133:0x01af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x01b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:142:0x01c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:152:0x01db  */
    /* JADX WARN: Code duplicated, block: B:154:0x01e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:158:0x01eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:200:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    public final boolean b() {
        char c5;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char cCharAt;
        char c18 = this.f8805c;
        if (c18 == '\"') {
            n();
            while (!this.f8803a) {
                char c19 = this.f8805c;
                if (c19 == '\\') {
                    n();
                    if (this.f8805c == 'u') {
                        n();
                        n();
                        n();
                        n();
                        n();
                    } else {
                        n();
                    }
                } else {
                    if (c19 == '\"') {
                        n();
                        return true;
                    }
                    n();
                }
            }
            return false;
        }
        if (c18 == '+' || c18 == '-') {
            if (c18 != '-' || c18 == '+') {
                n();
                o();
                c5 = this.f8805c;
                if (c5 >= '0' || c5 > '9') {
                    return false;
                }
            }
            do {
                n();
                c10 = this.f8805c;
                if (c10 >= '0') {
                }
                if (c10 == '.') {
                    n();
                    c14 = this.f8805c;
                    if (c14 >= '0' || c14 > '9') {
                        return false;
                    }
                    while (true) {
                        char c20 = this.f8805c;
                        if (c20 >= '0' && c20 <= '9') {
                            n();
                        }
                    }
                }
                c11 = this.f8805c;
                if (c11 != 'e' || c11 == 'E') {
                    n();
                    c12 = this.f8805c;
                    if (c12 != '-' || c12 == '+') {
                        n();
                    }
                    c13 = this.f8805c;
                    if (c13 >= '0' || c13 > '9') {
                        return false;
                    }
                    n();
                    while (true) {
                        char c21 = this.f8805c;
                        if (c21 >= '0' && c21 <= '9') {
                            n();
                        }
                    }
                }
            } while (c10 <= '9');
            if (c10 == '.') {
                n();
                c14 = this.f8805c;
                if (c14 >= '0') {
                    return false;
                }
                return false;
            }
            c11 = this.f8805c;
            if (c11 != 'e') {
                n();
                c12 = this.f8805c;
                if (c12 != '-') {
                    n();
                } else {
                    n();
                }
                c13 = this.f8805c;
                if (c13 >= '0') {
                    return false;
                }
                return false;
            }
            n();
            c12 = this.f8805c;
            if (c12 != '-') {
                n();
            } else {
                n();
            }
            c13 = this.f8805c;
            if (c13 >= '0') {
                return false;
            }
            return false;
        }
        if (c18 == '[') {
            n();
            o();
            if (this.f8805c == ']') {
                n();
                return true;
            }
            while (b()) {
                o();
                char c22 = this.f8805c;
                if (c22 != ',') {
                    if (c22 != ']') {
                        return false;
                    }
                    n();
                    return true;
                }
                n();
                o();
            }
            return false;
        }
        if (c18 == 'f') {
            n();
            if (this.f8805c != 'a') {
                return false;
            }
            n();
            if (this.f8805c != 'l') {
                return false;
            }
            n();
            if (this.f8805c != 's') {
                return false;
            }
            n();
            if (this.f8805c != 'e') {
                return false;
            }
            n();
            if (!j(this.f8805c) && (c15 = this.f8805c) != ',' && c15 != ']' && c15 != '}' && c15 != 0) {
                return false;
            }
        } else if (c18 == 'n') {
            n();
            if (this.f8805c != 'u') {
                return false;
            }
            n();
            if (this.f8805c != 'l') {
                return false;
            }
            n();
            if (this.f8805c != 'l') {
                return false;
            }
            n();
            if (!j(this.f8805c) && (c16 = this.f8805c) != ',' && c16 != ']' && c16 != '}' && c16 != 0) {
                return false;
            }
        } else {
            if (c18 != 't') {
                if (c18 == '{') {
                    n();
                    while (j(this.f8805c)) {
                        n();
                    }
                    if (this.f8805c == '}') {
                        n();
                        return true;
                    }
                    while (this.f8805c == '\"') {
                        int i7 = this.f8804b + 1;
                        while (true) {
                            String str = this.f8806e;
                            if (i7 >= str.length() || (cCharAt = str.charAt(i7)) == '\\') {
                                n();
                                while (true) {
                                    char c23 = this.f8805c;
                                    if (c23 == '\\') {
                                        n();
                                        if (this.f8805c == 'u') {
                                            n();
                                            n();
                                            n();
                                            n();
                                            n();
                                        } else {
                                            n();
                                        }
                                    } else {
                                        if (c23 == '\"') {
                                            n();
                                            break;
                                        }
                                        if (this.f8803a) {
                                            break;
                                        }
                                        n();
                                    }
                                }
                            } else {
                                if (cCharAt == '\"') {
                                    int i10 = i7 + 1;
                                    this.f8805c = str.charAt(i10);
                                    this.f8804b = i10;
                                    break;
                                }
                                i7++;
                            }
                        }
                        o();
                        if (this.f8805c != ':') {
                            return false;
                        }
                        n();
                        o();
                        if (!b()) {
                            return false;
                        }
                        o();
                        char c24 = this.f8805c;
                        if (c24 != ',') {
                            if (c24 != '}') {
                                return false;
                            }
                            n();
                            return true;
                        }
                        n();
                        o();
                    }
                    return false;
                }
                switch (c18) {
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        if (c18 != '-') {
                            n();
                            o();
                            c5 = this.f8805c;
                            if (c5 >= '0') {
                                return false;
                            }
                            return false;
                        }
                        n();
                        o();
                        c5 = this.f8805c;
                        if (c5 >= '0') {
                            return false;
                        }
                        return false;
                        do {
                            n();
                            c10 = this.f8805c;
                            if (c10 >= '0') {
                            }
                            if (c10 == '.') {
                                n();
                                c14 = this.f8805c;
                                if (c14 >= '0') {
                                    return false;
                                }
                                return false;
                            }
                            c11 = this.f8805c;
                            if (c11 != 'e') {
                                n();
                                c12 = this.f8805c;
                                if (c12 != '-') {
                                    n();
                                } else {
                                    n();
                                }
                                c13 = this.f8805c;
                                if (c13 >= '0') {
                                    return false;
                                }
                                return false;
                            }
                            n();
                            c12 = this.f8805c;
                            if (c12 != '-') {
                                n();
                            } else {
                                n();
                            }
                            c13 = this.f8805c;
                            if (c13 >= '0') {
                                return false;
                            }
                            return false;
                        } while (c10 <= '9');
                        if (c10 == '.') {
                            n();
                            c14 = this.f8805c;
                            if (c14 >= '0') {
                                return false;
                            }
                            return false;
                        }
                        c11 = this.f8805c;
                        if (c11 != 'e') {
                            n();
                            c12 = this.f8805c;
                            if (c12 != '-') {
                                n();
                            } else {
                                n();
                            }
                            c13 = this.f8805c;
                            if (c13 >= '0') {
                                return false;
                            }
                            return false;
                        }
                        n();
                        c12 = this.f8805c;
                        if (c12 != '-') {
                            n();
                        } else {
                            n();
                        }
                        c13 = this.f8805c;
                        if (c13 >= '0') {
                            return false;
                        }
                        return false;
                    default:
                        return false;
                }
            }
            n();
            if (this.f8805c != 'r') {
                return false;
            }
            n();
            if (this.f8805c != 'u') {
                return false;
            }
            n();
            if (this.f8805c != 'e') {
                return false;
            }
            n();
            if (!j(this.f8805c) && (c17 = this.f8805c) != ',' && c17 != ']' && c17 != '}' && c17 != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final void n() {
        int i7 = this.f8804b + 1;
        this.f8804b = i7;
        String str = this.f8806e;
        if (i7 < str.length()) {
            this.f8805c = str.charAt(this.f8804b);
        } else {
            this.f8805c = (char) 0;
            this.f8803a = true;
        }
    }

    public final void o() {
        while (j(this.f8805c)) {
            n();
        }
    }
}
