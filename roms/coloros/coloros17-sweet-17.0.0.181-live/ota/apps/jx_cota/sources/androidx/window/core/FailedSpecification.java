package androidx.window.core;

import a0.c;
import com.heytap.mcssdk.constant.b;
import ja.l;
import java.util.ArrayList;
import java.util.Collection;
import ka.i;
import t2.d;
import x9.j;
import x9.t;

/* JADX INFO: loaded from: classes.dex */
final class FailedSpecification<T> extends SpecificationComputer<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2326c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Logger f2327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SpecificationComputer.VerificationMode f2328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WindowStrictModeException f2329g;

    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[SpecificationComputer.VerificationMode.values().length];
            iArr[0] = 1;
            iArr[1] = 2;
            iArr[2] = 3;
        }
    }

    public FailedSpecification(Object obj, String str, String str2, Logger logger, SpecificationComputer.VerificationMode verificationMode) {
        Collection collectionN;
        i.e(obj, "value");
        i.e(str, "tag");
        i.e(logger, "logger");
        i.e(verificationMode, "verificationMode");
        this.f2325b = obj;
        this.f2326c = str;
        this.d = str2;
        this.f2327e = logger;
        this.f2328f = verificationMode;
        String strB = SpecificationComputer.b(obj, str2);
        i.e(strB, b.f5033a);
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(strB);
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        i.d(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length < 0) {
            throw new IllegalArgumentException(c.l("Requested element count ", length, " is less than zero.").toString());
        }
        if (length == 0) {
            collectionN = t.f10713a;
        } else {
            int length2 = stackTrace.length;
            if (length >= length2) {
                collectionN = j.J(stackTrace);
            } else if (length == 1) {
                collectionN = d.n(stackTrace[length2 - 1]);
            } else {
                ArrayList arrayList = new ArrayList(length);
                for (int i7 = length2 - length; i7 < length2; i7++) {
                    arrayList.add(stackTrace[i7]);
                }
                collectionN = arrayList;
            }
        }
        Object[] array = collectionN.toArray(new StackTraceElement[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        windowStrictModeException.setStackTrace((StackTraceElement[]) array);
        this.f2329g = windowStrictModeException;
    }

    @Override // androidx.window.core.SpecificationComputer
    public final Object a() throws WindowStrictModeException {
        int iOrdinal = this.f2328f.ordinal();
        if (iOrdinal == 0) {
            throw this.f2329g;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return null;
            }
            throw new a1.c();
        }
        this.f2327e.a(this.f2326c, SpecificationComputer.b(this.f2325b, this.d));
        return null;
    }

    @Override // androidx.window.core.SpecificationComputer
    public final SpecificationComputer c(String str, l lVar) {
        i.e(lVar, "condition");
        return this;
    }
}
