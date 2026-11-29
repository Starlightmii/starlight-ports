package pantanal.app.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface CardCatetory {
    public static final int APP = 2;
    public static final int CONTENT_OPERATION = 3;
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int INSTANT = 1;
    public static final int SEEDING = 100;
    public static final int SERVICE = 4;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int APP = 2;
        public static final int CONTENT_OPERATION = 3;
        public static final int INSTANT = 1;
        public static final int SEEDING = 100;
        public static final int SERVICE = 4;

        private Companion() {
        }
    }
}
