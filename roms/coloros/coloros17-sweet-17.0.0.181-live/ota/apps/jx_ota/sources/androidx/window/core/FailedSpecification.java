package androidx.window.core;

import androidx.view.e;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.k;
import kotlin.jvm.internal.j;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/FailedSpecification;", "", "T", "Landroidx/window/core/SpecificationComputer;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class FailedSpecification<T> extends SpecificationComputer<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2454b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Logger f2455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final VerificationMode f2456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WindowStrictModeException f2457g;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VerificationMode.values().length];
            try {
                iArr[VerificationMode.STRICT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VerificationMode.LOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VerificationMode.QUIET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FailedSpecification(Object value, String tag, String str, Logger logger, VerificationMode verificationMode) {
        Collection collectionE;
        j.g(value, "value");
        j.g(tag, "tag");
        j.g(logger, "logger");
        j.g(verificationMode, "verificationMode");
        this.f2454b = value;
        this.c = tag;
        this.d = str;
        this.f2455e = logger;
        this.f2456f = verificationMode;
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(SpecificationComputer.b(value, str));
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        j.f(stackTrace, "stackTrace");
        int length = stackTrace.length - 2;
        length = length < 0 ? 0 : length;
        if (length < 0) {
            throw new IllegalArgumentException(e.h(length, "Requested element count ", " is less than zero.").toString());
        }
        if (length == 0) {
            collectionE = EmptyList.INSTANCE;
        } else {
            int length2 = stackTrace.length;
            if (length >= length2) {
                int length3 = stackTrace.length;
                collectionE = length3 != 0 ? length3 != 1 ? k.S(stackTrace) : o9.e.E(stackTrace[0]) : EmptyList.INSTANCE;
            } else if (length == 1) {
                collectionE = o9.e.E(stackTrace[length2 - 1]);
            } else {
                ArrayList arrayList = new ArrayList(length);
                for (int i9 = length2 - length; i9 < length2; i9++) {
                    arrayList.add(stackTrace[i9]);
                }
                collectionE = arrayList;
            }
        }
        windowStrictModeException.setStackTrace((StackTraceElement[]) collectionE.toArray(new StackTraceElement[0]));
        this.f2457g = windowStrictModeException;
    }

    @Override // androidx.window.core.SpecificationComputer
    /* JADX INFO: renamed from: a */
    public final Object getF2459b() throws WindowStrictModeException {
        int i9 = WhenMappings.$EnumSwitchMapping$0[this.f2456f.ordinal()];
        if (i9 == 1) {
            throw this.f2457g;
        }
        if (i9 != 2) {
            if (i9 == 3) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.f2455e.a(this.c, SpecificationComputer.b(this.f2454b, this.d));
        return null;
    }

    @Override // androidx.window.core.SpecificationComputer
    public final SpecificationComputer c(String str, b condition) {
        j.g(condition, "condition");
        return this;
    }
}
