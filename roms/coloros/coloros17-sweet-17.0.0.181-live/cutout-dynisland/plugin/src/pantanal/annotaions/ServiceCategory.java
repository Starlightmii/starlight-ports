package pantanal.annotaions;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface ServiceCategory {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int NON_SYSTEM_SERVICE = 1;
    public static final int SYSTEM_SERVICE = 2;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Map<Integer, String> DES_SERVICE_CATEGORY = a.J(new Pair(1, "non_system_service"), new Pair(2, "system_service"));
        public static final int NON_SYSTEM_SERVICE = 1;
        public static final int SYSTEM_SERVICE = 2;

        private Companion() {
        }

        public final Map<Integer, String> getDES_SERVICE_CATEGORY() {
            return DES_SERVICE_CATEGORY;
        }
    }
}
