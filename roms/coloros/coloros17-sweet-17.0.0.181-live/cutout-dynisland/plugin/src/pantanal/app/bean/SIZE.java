package pantanal.app.bean;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@Retention(RetentionPolicy.SOURCE)
public @interface SIZE {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int FOUR_PLUS_FOUR = 3;
    public static final int NOTIFICATION_LG = 9;
    public static final int NOTIFICATION_MD = 8;
    public static final int NOTIFICATION_SM = 7;
    public static final int N_PLUS_FOUR = 4;
    public static final int ONE_PLUS_ONE = 10;
    public static final int ONE_PLUS_TWO = 5;
    public static final int TWO_PLUS_FOUR = 2;
    public static final int TWO_PLUS_TWO = 1;
    public static final int WIDGET_ONE_PLUS_ONE = 6;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int FOUR_PLUS_FOUR = 3;
        public static final int NOTIFICATION_LG = 9;
        public static final int NOTIFICATION_MD = 8;
        public static final int NOTIFICATION_SM = 7;
        public static final int N_PLUS_FOUR = 4;
        public static final int ONE_PLUS_ONE = 10;
        public static final int ONE_PLUS_TWO = 5;
        public static final int TWO_PLUS_FOUR = 2;
        public static final int TWO_PLUS_TWO = 1;
        public static final int WIDGET_ONE_PLUS_ONE = 6;

        private Companion() {
        }
    }
}
