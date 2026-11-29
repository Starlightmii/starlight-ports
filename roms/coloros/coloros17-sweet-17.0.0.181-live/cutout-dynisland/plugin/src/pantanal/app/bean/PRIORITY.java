package pantanal.app.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface PRIORITY {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int HIGH = 3;
    public static final int LOW = 1;
    public static final int NORMAL = 2;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int HIGH = 3;
        public static final int LOW = 1;
        public static final int NORMAL = 2;

        private Companion() {
        }
    }
}
