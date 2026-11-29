package androidx.window.embedding;

import androidx.view.e;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/EmbeddingAspectRatio;", "", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EmbeddingAspectRatio {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f2474b = new Companion(0);
    public static final EmbeddingAspectRatio c = new EmbeddingAspectRatio("ALWAYS_ALLOW");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2475a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/window/embedding/EmbeddingAspectRatio$Companion;", "", "<init>", "()V", "Landroidx/window/embedding/EmbeddingAspectRatio;", "ALWAYS_ALLOW", "Landroidx/window/embedding/EmbeddingAspectRatio;", "ALWAYS_DISALLOW", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i9) {
            this();
        }

        private Companion() {
        }
    }

    public EmbeddingAspectRatio(String str) {
        this.f2475a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EmbeddingAspectRatio)) {
            return false;
        }
        EmbeddingAspectRatio embeddingAspectRatio = (EmbeddingAspectRatio) obj;
        embeddingAspectRatio.getClass();
        return j.b(this.f2475a, embeddingAspectRatio.f2475a);
    }

    public final int hashCode() {
        return (Float.hashCode(0.0f) * 31) + this.f2475a.hashCode();
    }

    public final String toString() {
        return e.o(new StringBuilder("EmbeddingAspectRatio("), this.f2475a, ')');
    }
}
