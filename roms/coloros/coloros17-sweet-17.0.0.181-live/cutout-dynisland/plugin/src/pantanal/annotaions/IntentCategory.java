package pantanal.annotaions;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface IntentCategory {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int INTENT_FROM_CLOUD = 1;
    public static final int INTENT_FROM_DT_USER_HABIT = 2;
    public static final int INTENT_FROM_GUARANTEED = 3;
    public static final int INTENT_FROM_INSTALL = 4;
    public static final int INTENT_FROM_RULE = 0;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int INTENT_FROM_CLOUD = 1;
        public static final int INTENT_FROM_DT_USER_HABIT = 2;
        public static final int INTENT_FROM_GUARANTEED = 3;
        public static final int INTENT_FROM_INSTALL = 4;
        public static final int INTENT_FROM_RULE = 0;

        private Companion() {
        }
    }
}
