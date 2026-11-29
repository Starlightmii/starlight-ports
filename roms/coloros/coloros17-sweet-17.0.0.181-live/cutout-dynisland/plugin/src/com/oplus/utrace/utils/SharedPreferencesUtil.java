package com.oplus.utrace.utils;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesUtil {
    public static final SharedPreferencesUtil INSTANCE = new SharedPreferencesUtil();
    private static Context context;
    private static volatile SharedPreferences.Editor editor;
    private static volatile SharedPreferences instance;

    private SharedPreferencesUtil() {
    }

    @JvmStatic
    public static final boolean getBoolean(String key) {
        SharedPreferences sp;
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key) || (sp = INSTANCE.getSp()) == null) {
            return false;
        }
        return sp.getBoolean(key, false);
    }

    @JvmStatic
    public static final int getInt(String key) {
        SharedPreferences sp;
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key) || (sp = INSTANCE.getSp()) == null) {
            return 0;
        }
        return sp.getInt(key, 0);
    }

    @JvmStatic
    public static final long getLong(String key) {
        SharedPreferences sp;
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key) || (sp = INSTANCE.getSp()) == null) {
            return 0L;
        }
        return sp.getLong(key, 0L);
    }

    private final SharedPreferences getSp() {
        return (SharedPreferences) initSpSync().c();
    }

    @JvmStatic
    public static final String getString(String key) {
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key)) {
            return null;
        }
        SharedPreferences sp = INSTANCE.getSp();
        return (sp == null || (string = sp.getString(key, "")) == null) ? "" : string;
    }

    @JvmStatic
    private static final void initSp() {
        Object objA;
        try {
            Context context2 = context;
            objA = context2 != null ? context2.getSharedPreferences("utrace", 4) : null;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.d("UTrace.Sdk.SpUtil", "initSp() context=" + context + " exception=" + thA);
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        instance = (SharedPreferences) objA;
        SharedPreferences sharedPreferences = instance;
        editor = sharedPreferences != null ? sharedPreferences.edit() : null;
    }

    @JvmStatic
    private static final Pair<SharedPreferences, SharedPreferences.Editor> initSpSync() {
        if (instance == null && UtilsKt.isUserUnlocked()) {
            synchronized (INSTANCE) {
                try {
                    if (instance == null) {
                        initSp();
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return new Pair<>(instance, editor);
    }

    @JvmStatic
    public static final void putBoolean(final String key, final boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key)) {
            return;
        }
        withEditor(z2, new Function1<SharedPreferences.Editor, Unit>() { // from class: com.oplus.utrace.utils.SharedPreferencesUtil.putBoolean.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SharedPreferences.Editor editor2) {
                invoke2(editor2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SharedPreferences.Editor it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.putBoolean(key, z);
            }
        });
    }

    public static /* synthetic */ void putBoolean$default(String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        putBoolean(str, z, z2);
    }

    @JvmStatic
    public static final void putInt(final String key, final int i, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key)) {
            return;
        }
        withEditor(z, new Function1<SharedPreferences.Editor, Unit>() { // from class: com.oplus.utrace.utils.SharedPreferencesUtil.putInt.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SharedPreferences.Editor editor2) {
                invoke2(editor2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SharedPreferences.Editor it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.putInt(key, i);
            }
        });
    }

    public static /* synthetic */ void putInt$default(String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        putInt(str, i, z);
    }

    @JvmStatic
    public static final void putLong(final String key, final long j, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key)) {
            return;
        }
        withEditor(z, new Function1<SharedPreferences.Editor, Unit>() { // from class: com.oplus.utrace.utils.SharedPreferencesUtil.putLong.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SharedPreferences.Editor editor2) {
                invoke2(editor2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SharedPreferences.Editor it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.putLong(key, j);
            }
        });
    }

    public static /* synthetic */ void putLong$default(String str, long j, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        putLong(str, j, z);
    }

    @JvmStatic
    public static final void putString(final String key, final String value, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (StringsKt.isBlank(key)) {
            return;
        }
        withEditor(z, new Function1<SharedPreferences.Editor, Unit>() { // from class: com.oplus.utrace.utils.SharedPreferencesUtil.putString.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SharedPreferences.Editor editor2) {
                invoke2(editor2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SharedPreferences.Editor it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.putString(key, value);
            }
        });
    }

    public static /* synthetic */ void putString$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        putString(str, str2, z);
    }

    @JvmStatic
    public static final void reload() {
        if (UtilsKt.isUserUnlocked()) {
            synchronized (INSTANCE) {
                initSp();
                Unit unit = Unit.a;
            }
        }
    }

    @JvmStatic
    public static final void remove(final String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt.isBlank(key)) {
            return;
        }
        withEditor(z, new Function1<SharedPreferences.Editor, Unit>() { // from class: com.oplus.utrace.utils.SharedPreferencesUtil.remove.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SharedPreferences.Editor editor2) {
                invoke2(editor2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SharedPreferences.Editor it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.remove(key);
            }
        });
    }

    public static /* synthetic */ void remove$default(String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        remove(str, z);
    }

    @JvmStatic
    public static final void setContext(Context context2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        context = context2;
    }

    @JvmStatic
    private static final void withEditor(boolean z, Function1<? super SharedPreferences.Editor, Unit> function1) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) initSpSync().d();
        if (editor2 != null) {
            function1.invoke(editor2);
            if (z) {
                editor2.commit();
            } else {
                editor2.apply();
            }
        }
    }
}
