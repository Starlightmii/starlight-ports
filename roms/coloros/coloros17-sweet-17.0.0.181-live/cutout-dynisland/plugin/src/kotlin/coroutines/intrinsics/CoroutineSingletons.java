package kotlin.coroutines.intrinsics;

import com.oplus.systemui.plugins.r8.T9;
import kotlin.enums.a;

/* JADX INFO: loaded from: classes.dex */
public enum CoroutineSingletons {
    COROUTINE_SUSPENDED,
    UNDECIDED,
    RESUMED;

    private static final /* synthetic */ T9 $ENTRIES = a.a(values());

    public static T9 getEntries() {
        return $ENTRIES;
    }
}
