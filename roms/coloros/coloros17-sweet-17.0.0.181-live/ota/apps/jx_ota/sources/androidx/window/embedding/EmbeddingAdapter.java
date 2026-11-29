package androidx.window.embedding;

import android.os.Binder;
import android.os.IBinder;
import androidx.view.e;
import androidx.window.WindowSdkExtensions;
import androidx.window.core.PredicateAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.p;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/window/embedding/EmbeddingAdapter;", "", "Companion", "VendorApiLevel1Impl", "VendorApiLevel2Impl", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EmbeddingAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f2471b = new Companion(0);
    public static final Binder c = new Binder();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final VendorApiLevel2Impl f2472a = new VendorApiLevel2Impl();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/embedding/EmbeddingAdapter$Companion;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i9) {
            this();
        }

        public static Binder a() {
            return EmbeddingAdapter.c;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/EmbeddingAdapter$VendorApiLevel1Impl;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class VendorApiLevel1Impl {
        public static SplitAttributes a(androidx.window.extensions.embedding.SplitInfo splitInfo) {
            j.g(splitInfo, "splitInfo");
            SplitAttributes.Builder builder = new SplitAttributes.Builder();
            SplitAttributes.SplitType.Companion companion = SplitAttributes.SplitType.c;
            float splitRatio = splitInfo.getSplitRatio();
            companion.getClass();
            builder.c(SplitAttributes.SplitType.Companion.a(splitRatio));
            builder.b(SplitAttributes.LayoutDirection.f2496b);
            return builder.a();
        }

        public static SplitInfo b(androidx.window.extensions.embedding.SplitInfo splitInfo) {
            j.g(splitInfo, "splitInfo");
            List activities = splitInfo.getPrimaryActivityStack().getActivities();
            j.f(activities, "splitInfo.primaryActivityStack.activities");
            ActivityStack activityStack = new ActivityStack(activities, splitInfo.getPrimaryActivityStack().isEmpty());
            List activities2 = splitInfo.getSecondaryActivityStack().getActivities();
            j.f(activities2, "splitInfo.secondaryActivityStack.activities");
            ActivityStack activityStack2 = new ActivityStack(activities2, splitInfo.getSecondaryActivityStack().isEmpty());
            SplitAttributes splitAttributesA = a(splitInfo);
            EmbeddingAdapter.f2471b.getClass();
            return new SplitInfo(activityStack, activityStack2, splitAttributesA, Companion.a());
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/EmbeddingAdapter$VendorApiLevel2Impl;", "", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class VendorApiLevel2Impl {
        public VendorApiLevel2Impl() {
        }

        public final SplitInfo a(androidx.window.extensions.embedding.SplitInfo splitInfo) {
            j.g(splitInfo, "splitInfo");
            androidx.window.extensions.embedding.ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
            j.f(primaryActivityStack, "splitInfo.primaryActivityStack");
            List activities = primaryActivityStack.getActivities();
            j.f(activities, "primaryActivityStack.activities");
            ActivityStack activityStack = new ActivityStack(activities, primaryActivityStack.isEmpty());
            androidx.window.extensions.embedding.ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
            j.f(secondaryActivityStack, "splitInfo.secondaryActivityStack");
            List activities2 = secondaryActivityStack.getActivities();
            j.f(activities2, "secondaryActivityStack.activities");
            ActivityStack activityStack2 = new ActivityStack(activities2, secondaryActivityStack.isEmpty());
            androidx.window.extensions.embedding.SplitAttributes splitAttributes = splitInfo.getSplitAttributes();
            j.f(splitAttributes, "splitInfo.splitAttributes");
            EmbeddingAdapter.this.getClass();
            SplitAttributes splitAttributesC = EmbeddingAdapter.c(splitAttributes);
            EmbeddingAdapter.f2471b.getClass();
            return new SplitInfo(activityStack, activityStack2, splitAttributesC, Companion.a());
        }
    }

    static {
        new Binder();
    }

    public EmbeddingAdapter(PredicateAdapter predicateAdapter) {
    }

    public static SplitAttributes c(androidx.window.extensions.embedding.SplitAttributes splitAttributes) {
        SplitAttributes.SplitType splitTypeB;
        SplitAttributes.LayoutDirection layoutDirection;
        SplitAttributes.Builder builder = new SplitAttributes.Builder();
        androidx.window.extensions.embedding.SplitAttributes.SplitType.RatioSplitType splitType = splitAttributes.getSplitType();
        j.f(splitType, "splitAttributes.splitType");
        if (splitType instanceof androidx.window.extensions.embedding.SplitAttributes.SplitType.HingeSplitType) {
            splitTypeB = SplitAttributes.SplitType.f2501f;
        } else if (splitType instanceof androidx.window.extensions.embedding.SplitAttributes.SplitType.ExpandContainersSplitType) {
            splitTypeB = SplitAttributes.SplitType.d;
        } else {
            if (!(splitType instanceof androidx.window.extensions.embedding.SplitAttributes.SplitType.RatioSplitType)) {
                throw new IllegalArgumentException("Unknown split type: " + splitType);
            }
            SplitAttributes.SplitType.Companion companion = SplitAttributes.SplitType.c;
            float ratio = splitType.getRatio();
            companion.getClass();
            splitTypeB = SplitAttributes.SplitType.Companion.b(ratio);
        }
        builder.c(splitTypeB);
        int layoutDirection2 = splitAttributes.getLayoutDirection();
        if (layoutDirection2 == 0) {
            layoutDirection = SplitAttributes.LayoutDirection.c;
        } else if (layoutDirection2 == 1) {
            layoutDirection = SplitAttributes.LayoutDirection.d;
        } else if (layoutDirection2 == 3) {
            layoutDirection = SplitAttributes.LayoutDirection.f2496b;
        } else if (layoutDirection2 == 4) {
            layoutDirection = SplitAttributes.LayoutDirection.f2497e;
        } else {
            if (layoutDirection2 != 5) {
                throw new IllegalArgumentException(e.f(layoutDirection2, "Unknown layout direction: "));
            }
            layoutDirection = SplitAttributes.LayoutDirection.f2498f;
        }
        builder.b(layoutDirection);
        return builder.a();
    }

    public final SplitInfo a(androidx.window.extensions.embedding.SplitInfo splitInfo) {
        WindowSdkExtensions.f2417b.getClass();
        int i9 = WindowSdkExtensions.Companion.a().f2418a;
        if (i9 == 1) {
            return VendorApiLevel1Impl.b(splitInfo);
        }
        if (i9 == 2) {
            return this.f2472a.a(splitInfo);
        }
        androidx.window.extensions.embedding.ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
        j.f(primaryActivityStack, "splitInfo.primaryActivityStack");
        androidx.window.extensions.embedding.ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
        j.f(secondaryActivityStack, "splitInfo.secondaryActivityStack");
        List activities = primaryActivityStack.getActivities();
        j.f(activities, "primaryActivityStack.activities");
        ActivityStack activityStack = new ActivityStack(activities, primaryActivityStack.isEmpty());
        List activities2 = secondaryActivityStack.getActivities();
        j.f(activities2, "secondaryActivityStack.activities");
        ActivityStack activityStack2 = new ActivityStack(activities2, secondaryActivityStack.isEmpty());
        androidx.window.extensions.embedding.SplitAttributes splitAttributes = splitInfo.getSplitAttributes();
        j.f(splitAttributes, "splitInfo.splitAttributes");
        SplitAttributes splitAttributesC = c(splitAttributes);
        IBinder token = splitInfo.getToken();
        j.f(token, "splitInfo.token");
        return new SplitInfo(activityStack, activityStack2, splitAttributesC, token);
    }

    public final ArrayList b(List splitInfoList) {
        j.g(splitInfoList, "splitInfoList");
        List list = splitInfoList;
        ArrayList arrayList = new ArrayList(p.u0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a((androidx.window.extensions.embedding.SplitInfo) it.next()));
        }
        return arrayList;
    }
}
