package androidx.window.layout;

/* JADX INFO: loaded from: classes.dex */
public interface FoldingFeature extends DisplayFeature {

    public static final class OcclusionType {

        public static final class Companion {
            public /* synthetic */ Companion(int i7) {
                this();
            }

            private Companion() {
            }
        }

        static {
            new Companion(0);
        }

        public final String toString() {
            throw null;
        }
    }

    public static final class Orientation {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Orientation f2372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Orientation f2373c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2374a;

        public static final class Companion {
            public /* synthetic */ Companion(int i7) {
                this();
            }

            private Companion() {
            }
        }

        static {
            new Companion(0);
            f2372b = new Orientation("VERTICAL");
            f2373c = new Orientation("HORIZONTAL");
        }

        public Orientation(String str) {
            this.f2374a = str;
        }

        public final String toString() {
            return this.f2374a;
        }
    }

    public static final class State {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final State f2375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final State f2376c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2377a;

        public static final class Companion {
            public /* synthetic */ Companion(int i7) {
                this();
            }

            private Companion() {
            }
        }

        static {
            new Companion(0);
            f2375b = new State("FLAT");
            f2376c = new State("HALF_OPENED");
        }

        public State(String str) {
            this.f2377a = str;
        }

        public final String toString() {
            return this.f2377a;
        }
    }

    Orientation a();

    boolean c();

    State getState();
}
