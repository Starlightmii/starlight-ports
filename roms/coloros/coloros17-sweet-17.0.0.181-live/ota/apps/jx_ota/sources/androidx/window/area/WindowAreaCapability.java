package androidx.window.area;

import androidx.window.core.ExperimentalWindowApi;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/area/WindowAreaCapability;", "", "Operation", "Status", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindowAreaCapability {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/area/WindowAreaCapability$Operation;", "", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @ExperimentalWindowApi
    public static final class Operation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f2421a = 0;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/window/area/WindowAreaCapability$Operation$Companion;", "", "()V", "OPERATION_PRESENT_ON_AREA", "Landroidx/window/area/WindowAreaCapability$Operation;", "OPERATION_TRANSFER_ACTIVITY_TO_AREA", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(int i9) {
                this();
            }

            private Companion() {
            }
        }

        static {
            new Companion(0);
        }

        public final String toString() {
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/area/WindowAreaCapability$Status;", "", "Companion", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @ExperimentalWindowApi
    public static final class Status {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Status f2422b;
        public static final Status c;
        public static final Status d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Status f2423e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2424a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Landroidx/window/area/WindowAreaCapability$Status$Companion;", "", "<init>", "()V", "Landroidx/window/area/WindowAreaCapability$Status;", "WINDOW_AREA_STATUS_ACTIVE", "Landroidx/window/area/WindowAreaCapability$Status;", "WINDOW_AREA_STATUS_AVAILABLE", "WINDOW_AREA_STATUS_UNAVAILABLE", "WINDOW_AREA_STATUS_UNSUPPORTED", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(int i9) {
                this();
            }

            private Companion() {
            }
        }

        static {
            new Companion(0);
            f2422b = new Status("UNSUPPORTED");
            c = new Status("UNAVAILABLE");
            d = new Status("AVAILABLE");
            f2423e = new Status("ACTIVE");
        }

        public Status(String str) {
            this.f2424a = str;
        }

        /* JADX INFO: renamed from: toString, reason: from getter */
        public final String getF2424a() {
            return this.f2424a;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof WindowAreaCapability)) {
            return false;
        }
        throw null;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        throw null;
    }
}
