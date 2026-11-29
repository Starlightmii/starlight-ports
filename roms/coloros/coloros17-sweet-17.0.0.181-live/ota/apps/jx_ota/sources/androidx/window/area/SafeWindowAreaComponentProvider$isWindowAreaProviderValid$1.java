package androidx.window.area;

import androidx.window.reflection.ReflectionUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SafeWindowAreaComponentProvider$isWindowAreaProviderValid$1 extends Lambda implements sf.a {
    final /* synthetic */ Object $windowExtensions;
    final /* synthetic */ SafeWindowAreaComponentProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeWindowAreaComponentProvider$isWindowAreaProviderValid$1(Object obj, SafeWindowAreaComponentProvider safeWindowAreaComponentProvider) {
        super(0);
        this.$windowExtensions = obj;
        this.this$0 = safeWindowAreaComponentProvider;
    }

    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public final Boolean mo43invoke() throws NoSuchMethodException {
        Method getWindowAreaComponentMethod = this.$windowExtensions.getClass().getMethod("getWindowAreaComponent", null);
        ReflectionUtils reflectionUtils = ReflectionUtils.f2571a;
        j.f(getWindowAreaComponentMethod, "getWindowAreaComponentMethod");
        reflectionUtils.getClass();
        if (!Modifier.isPublic(getWindowAreaComponentMethod.getModifiers())) {
            return Boolean.FALSE;
        }
        this.this$0.getClass();
        throw null;
    }
}
