package androidx.window.core;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b \u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/window/core/SpecificationComputer;", "", "T", "<init>", "()V", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class SpecificationComputer<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f2458a = new Companion(0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/SpecificationComputer$Companion;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i9) {
            this();
        }

        public static SpecificationComputer a(Companion companion, Object obj, String tag, VerificationMode verificationMode) {
            AndroidLogger logger = AndroidLogger.f2442a;
            companion.getClass();
            j.g(obj, "<this>");
            j.g(tag, "tag");
            j.g(verificationMode, "verificationMode");
            j.g(logger, "logger");
            return new ValidSpecification(obj, tag, verificationMode, logger);
        }

        private Companion() {
        }
    }

    public static String b(Object value, String message) {
        j.g(value, "value");
        j.g(message, "message");
        return message + " value: " + value;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object getF2459b();

    public abstract SpecificationComputer c(String str, b bVar);
}
