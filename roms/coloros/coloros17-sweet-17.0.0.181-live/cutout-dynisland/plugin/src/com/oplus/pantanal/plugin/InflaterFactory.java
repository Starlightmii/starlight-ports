package com.oplus.pantanal.plugin;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.Oh;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class InflaterFactory implements LayoutInflater.Factory2 {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "InflaterFactory";
    private LayoutInflater.Factory mBaseFactory;
    private ClassLoader mClassLoader;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public InflaterFactory(LayoutInflater.Factory2 factory2, ClassLoader classLoader) {
        if (classLoader == null) {
            throw new IllegalArgumentException("classLoader is null");
        }
        this.mBaseFactory = factory2;
        this.mClassLoader = classLoader;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String name, Context context, AttributeSet attrs) {
        View view2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        try {
            ClassLoader classLoader = this.mClassLoader;
            Intrinsics.checkNotNull(classLoader);
            Object objNewInstance = classLoader.loadClass(name).getConstructor(Context.class, AttributeSet.class).newInstance(context, attrs);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type android.view.View");
            view2 = (View) objNewInstance;
        } catch (Exception e) {
            ILog.DefaultImpls.v$default(Oh.b, TAG, a.B("onCreateView Exception ", e.getMessage()), false, null, false, 0, false, null, 252, null);
            view2 = null;
        }
        if (view2 != null) {
            return view2;
        }
        LayoutInflater.Factory factory = this.mBaseFactory;
        if (factory != null) {
            return factory.onCreateView(name, context, attrs);
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String name, Context context, AttributeSet attrs) {
        View view;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        try {
            ClassLoader classLoader = this.mClassLoader;
            Intrinsics.checkNotNull(classLoader);
            Object objNewInstance = classLoader.loadClass(name).getConstructor(Context.class, AttributeSet.class).newInstance(context, attrs);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type android.view.View");
            view = (View) objNewInstance;
        } catch (Exception e) {
            ILog.DefaultImpls.v$default(Oh.b, TAG, a.B("onCreateView Exception ", e.getMessage()), false, null, false, 0, false, null, 252, null);
            view = null;
        }
        if (view != null) {
            return view;
        }
        LayoutInflater.Factory factory = this.mBaseFactory;
        if (factory != null) {
            return factory.onCreateView(name, context, attrs);
        }
        return null;
    }
}
