package pantanal.content;

import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.M7;
import com.oplus.systemui.plugins.r8.N7;
import com.oplus.systemui.plugins.r8.Nh;
import com.oplus.systemui.plugins.r8.Oh;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.Entrance;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static M7 a(final Nh contextProxy, final Entrance entrance) {
        Intrinsics.checkNotNullParameter(contextProxy, "contextProxy");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        if (entrance != Entrance.UNKNOWN) {
            return (M7) a.computeIfAbsent(entrance, new N7(0, new Function1<Entrance, M7>() { // from class: pantanal.content.ContentManagerFactory$getContentManager$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final M7 invoke(Entrance entrance2) {
                    Entrance it = entrance2;
                    Intrinsics.checkNotNullParameter(it, "it");
                    ConcurrentHashMap concurrentHashMap = b.a;
                    return new c(contextProxy, entrance);
                }
            }));
        }
        ILog.DefaultImpls.w$default(Oh.b, "ContentManagerFactory", "getContentManager return null,because entrance is UNKNOWN", false, null, false, 0, false, null, 252, null);
        return null;
    }
}
