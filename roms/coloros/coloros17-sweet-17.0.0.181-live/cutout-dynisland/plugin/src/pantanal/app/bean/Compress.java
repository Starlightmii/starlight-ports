package pantanal.app.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface Compress {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int FLATER = 1;
    public static final int NONE = 0;
    public static final int SIMPLIFY = 2;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int FLATER = 1;
        public static final int NONE = 0;
        public static final int SIMPLIFY = 2;

        private Companion() {
        }
    }
}
