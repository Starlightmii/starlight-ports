package ah;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import org.apache.commons.lang3.j;
import org.apache.commons.lang3.text.translate.NumericEntityUnescaper$OPTION;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f296b = 0;
    public final Object c;

    public a(b[] bVarArr) {
        this.c = (b[]) ((Object[]) bVarArr.clone());
    }

    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090 A[Catch: NumberFormatException -> 0x00ca, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x00ca, blocks: (B:55:0x0090, B:56:0x009f), top: B:71:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:56:0x009f A[Catch: NumberFormatException -> 0x00ca, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x00ca, blocks: (B:55:0x0090, B:56:0x009f), top: B:71:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1  */
    @Override // ah.b
    public final int a(String str, int i9, StringWriter stringWriter) throws IOException {
        int i10;
        int i11;
        int i12;
        EnumSet enumSet;
        Object obj = this.c;
        switch (this.f296b) {
            case 0:
                for (b bVar : (b[]) obj) {
                    int iA = bVar.a(str, i9, stringWriter);
                    if (iA != 0) {
                        return iA;
                    }
                }
                return 0;
            default:
                int length = str.length();
                if (str.charAt(i9) != '&' || i9 >= length - 2 || str.charAt(i9 + 1) != '#') {
                    return 0;
                }
                int i13 = i9 + 2;
                char cCharAt = str.charAt(i13);
                if (cCharAt == 'x' || cCharAt == 'X') {
                    i13 = i9 + 3;
                    if (i13 == length) {
                        return 0;
                    }
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                try {
                    for (int i14 = i13; i14 < length; i14++) {
                        char cCharAt2 = str.charAt(i14);
                        int i15 = j.f12366a;
                        if ((cCharAt2 < '0' || cCharAt2 > '9') && ((cCharAt2 < 'a' || cCharAt2 > 'f') && (cCharAt2 < 'A' || cCharAt2 > 'F'))) {
                            if (i14 == length && str.charAt(i14) == ';') {
                                i11 = 1;
                            } else {
                                i11 = 0;
                            }
                            if (i11 == 0) {
                                NumericEntityUnescaper$OPTION numericEntityUnescaper$OPTION = NumericEntityUnescaper$OPTION.semiColonRequired;
                                enumSet = (EnumSet) obj;
                                if (enumSet == null && enumSet.contains(numericEntityUnescaper$OPTION)) {
                                    return 0;
                                }
                                NumericEntityUnescaper$OPTION numericEntityUnescaper$OPTION2 = NumericEntityUnescaper$OPTION.errorIfNoSemiColon;
                                if (enumSet != null && enumSet.contains(numericEntityUnescaper$OPTION2)) {
                                    throw new IllegalArgumentException("Semi-colon required at end of numeric entity");
                                }
                            }
                            if (i10 != 0) {
                                i12 = Integer.parseInt(str.subSequence(i13, i14).toString(), 16);
                            } else {
                                i12 = Integer.parseInt(str.subSequence(i13, i14).toString(), 10);
                            }
                            if (i12 > 65535) {
                                char[] chars = Character.toChars(i12);
                                stringWriter.write(chars[0]);
                                stringWriter.write(chars[1]);
                            } else {
                                stringWriter.write(i12);
                            }
                            return ((i14 + 2) - i13) + i10 + i11;
                        }
                    }
                    if (i10 != 0) {
                        i12 = Integer.parseInt(str.subSequence(i13, i14).toString(), 16);
                    } else {
                        i12 = Integer.parseInt(str.subSequence(i13, i14).toString(), 10);
                    }
                    if (i12 > 65535) {
                        char[] chars2 = Character.toChars(i12);
                        stringWriter.write(chars2[0]);
                        stringWriter.write(chars2[1]);
                    } else {
                        stringWriter.write(i12);
                    }
                    return ((i14 + 2) - i13) + i10 + i11;
                } catch (NumberFormatException unused) {
                    return 0;
                }
                if (i14 == length) {
                    i11 = 0;
                } else {
                    i11 = 0;
                }
                if (i11 == 0) {
                    NumericEntityUnescaper$OPTION numericEntityUnescaper$OPTION3 = NumericEntityUnescaper$OPTION.semiColonRequired;
                    enumSet = (EnumSet) obj;
                    if (enumSet == null) {
                    }
                    NumericEntityUnescaper$OPTION numericEntityUnescaper$OPTION4 = NumericEntityUnescaper$OPTION.errorIfNoSemiColon;
                    if (enumSet != null) {
                        throw new IllegalArgumentException("Semi-colon required at end of numeric entity");
                    }
                }
                break;
        }
    }

    public a(NumericEntityUnescaper$OPTION[] numericEntityUnescaper$OPTIONArr) {
        if (numericEntityUnescaper$OPTIONArr.length > 0) {
            this.c = EnumSet.copyOf((Collection) Arrays.asList(numericEntityUnescaper$OPTIONArr));
        } else {
            this.c = EnumSet.copyOf((Collection) Collections.singletonList(NumericEntityUnescaper$OPTION.semiColonRequired));
        }
    }
}
