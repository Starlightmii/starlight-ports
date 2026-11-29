package androidx.room;

import com.oplus.systemui.plugins.r8.C0240hk;
import com.oplus.systemui.plugins.r8.CallableC0328kp;
import com.pantanal.server.content.upkmanage.database.SeedlingDatabase_Impl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final C0240hk a(SeedlingDatabase_Impl db, String[] tableNames, CallableC0328kp callable) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(callable, "callable");
        return new C0240hk(new CoroutinesRoom$Companion$createFlow$1(false, db, tableNames, callable, null));
    }
}
