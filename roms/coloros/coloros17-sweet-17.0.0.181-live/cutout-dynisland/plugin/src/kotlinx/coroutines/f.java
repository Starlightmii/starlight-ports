package kotlinx.coroutines;

import com.oplus.systemui.plugins.r8.C0341la;
import java.io.Closeable;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends c implements Closeable, AutoCloseable {
    static {
        new C0341la(c.b, new Function1<CoroutineContext.Element, f>() { // from class: kotlinx.coroutines.ExecutorCoroutineDispatcher$Key$1
            @Override // kotlin.jvm.functions.Function1
            public final f invoke(CoroutineContext.Element element) {
                CoroutineContext.Element element2 = element;
                if (element2 instanceof f) {
                    return (f) element2;
                }
                return null;
            }
        });
    }
}
