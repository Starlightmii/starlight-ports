package pantanal.annotaions;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface SeedlingType {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int IMMEDIATE = 2;
    public static final int LIVE = 1;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int IMMEDIATE = 2;
        public static final int LIVE = 1;

        private Companion() {
        }
    }
}
