package androidx.window.core;

import com.heytap.mcssdk.constant.b;
import ja.l;
import ka.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class SpecificationComputer<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f2330a = new Companion(0);

    public static final class Companion {
        public /* synthetic */ Companion(int i7) {
            this();
        }

        public static SpecificationComputer a(Companion companion, Object obj, String str, VerificationMode verificationMode) {
            AndroidLogger androidLogger = AndroidLogger.f2315a;
            companion.getClass();
            i.e(obj, "<this>");
            i.e(str, "tag");
            i.e(verificationMode, "verificationMode");
            i.e(androidLogger, "logger");
            return new ValidSpecification(obj, str, verificationMode, androidLogger);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VerificationMode {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final VerificationMode f2331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ VerificationMode[] f2332b;

        /* JADX INFO: Fake field, exist only in values array */
        VerificationMode EF0;

        static {
            VerificationMode verificationMode = new VerificationMode("STRICT", 0);
            VerificationMode verificationMode2 = new VerificationMode("LOG", 1);
            VerificationMode verificationMode3 = new VerificationMode("QUIET", 2);
            f2331a = verificationMode3;
            f2332b = new VerificationMode[]{verificationMode, verificationMode2, verificationMode3};
        }

        public static VerificationMode valueOf(String str) {
            return (VerificationMode) Enum.valueOf(VerificationMode.class, str);
        }

        public static VerificationMode[] values() {
            return (VerificationMode[]) f2332b.clone();
        }
    }

    public static String b(Object obj, String str) {
        i.e(obj, "value");
        i.e(str, b.f5033a);
        return str + " value: " + obj;
    }

    public abstract Object a();

    public abstract SpecificationComputer c(String str, l lVar);
}
