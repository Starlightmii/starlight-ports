package androidx.window.embedding;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, d2 = {"Landroidx/window/embedding/EmbeddingBackend;", "", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface EmbeddingBackend {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f2476a = Companion.f2477a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/embedding/EmbeddingBackend$Companion;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Companion f2477a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final sf.b f2478b = new sf.b() { // from class: androidx.window.embedding.EmbeddingBackend$Companion$decorator$1
            @Override // sf.b
            public final EmbeddingBackend invoke(EmbeddingBackend it) {
                j.g(it, "it");
                return it;
            }
        };

        private Companion() {
        }
    }

    boolean a(Activity activity);
}
