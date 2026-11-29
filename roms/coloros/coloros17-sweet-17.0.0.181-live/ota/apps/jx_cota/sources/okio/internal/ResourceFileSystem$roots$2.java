package okio.internal;

import ja.a;
import java.util.List;
import ka.j;
import w9.f;

/* JADX INFO: loaded from: classes.dex */
public final class ResourceFileSystem$roots$2 extends j implements a {
    final /* synthetic */ ResourceFileSystem this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceFileSystem$roots$2(ResourceFileSystem resourceFileSystem) {
        super(0);
        this.this$0 = resourceFileSystem;
    }

    @Override // ja.a
    public final List<f> invoke() {
        ResourceFileSystem resourceFileSystem = this.this$0;
        return resourceFileSystem.toClasspathRoots(resourceFileSystem.classLoader);
    }
}
