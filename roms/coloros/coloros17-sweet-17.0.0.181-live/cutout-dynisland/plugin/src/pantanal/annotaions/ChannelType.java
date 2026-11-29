package pantanal.annotaions;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a;

/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface ChannelType {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int NEW_CHANNEL = 2;
    public static final int OLD_CHANNEL = 1;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Map<Integer, String> DES_CHANNEL_TYPE = a.J(new Pair(1, "old_channel"), new Pair(2, "new_channel"));
        public static final int NEW_CHANNEL = 2;
        public static final int OLD_CHANNEL = 1;

        private Companion() {
        }

        public final Map<Integer, String> getDES_CHANNEL_TYPE() {
            return DES_CHANNEL_TYPE;
        }
    }
}
