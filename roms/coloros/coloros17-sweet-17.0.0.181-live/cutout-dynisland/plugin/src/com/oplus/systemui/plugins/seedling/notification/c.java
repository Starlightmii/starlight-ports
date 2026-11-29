package com.oplus.systemui.plugins.seedling.notification;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.oplus.systemui.plugins.baseservice.keyguard.LockNtfMode;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.state.q;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e g = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(8);
    public static c h;
    public final Context a;
    public String c;
    public SeedlingPlugin.IStub e;
    public LockNtfMode b = LockNtfMode.b;
    public final LinkedHashMap d = new LinkedHashMap();
    public final a f = new a(this);

    public c(Context context) {
        this.a = context;
        q.i.D().b(new b(this));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:62:0x0103  */
    public static int c(com.oplus.systemui.plugins.seedling.data.interactor.n info) {
        int i;
        LockNtfMode lockNtfMode;
        boolean z;
        boolean zQ;
        Intrinsics.checkNotNullParameter(info, "info");
        if (!info.x()) {
            return 1;
        }
        Context sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx();
        int i2 = 0;
        com.oplus.systemui.plugins.livealert.lib.m mVar = info.a;
        if (sysUiCtx != null) {
            String strQ = mVar.q();
            int userId = mVar.getUserId();
            String str = strQ + "_" + userId;
            SharedPreferences sharedPreferences = sysUiCtx.getSharedPreferences("immersiveLastState", 0);
            if (sharedPreferences != null) {
                i = sharedPreferences.getInt(str, -1);
                if (i == -1) {
                    if (userId == 0 && (i = sharedPreferences.getInt(strQ, 99)) != 99) {
                        SharedPreferences.Editor editorRemove = sharedPreferences.edit().putInt(str, i).remove(strQ);
                        if (editorRemove != null) {
                            editorRemove.apply();
                        }
                    } else {
                        i = 99;
                    }
                }
            } else {
                i = 99;
            }
        } else {
            i = 99;
        }
        o.t("Notification", "ImmersiveStateController", "getLastState, name=" + mVar.e() + ", lastState:" + i);
        if (i != 99) {
            if (i != 0) {
                lockNtfMode = LockNtfMode.b;
            } else if (i != 1) {
                lockNtfMode = LockNtfMode.c;
            } else if (i != 2) {
                lockNtfMode = LockNtfMode.b;
            } else {
                lockNtfMode = LockNtfMode.d;
            }
            if (lockNtfMode == LockNtfMode.d) {
                if (info.l) {
                    i2 = 1;
                }
            }
        } else {
            if (com.heytap.log.core.bean.b.z(mVar.q())) {
                com.oplus.systemui.plugins.seedling.data.config.e eVar = info.d;
                if (eVar != null && eVar.y != 0 && ((Number) com.oplus.systemui.plugins.common.config.a.l.getValue()).intValue() == 0) {
                    Object obj = com.oplus.systemui.plugins.seedling.state.h.j;
                    com.oplus.systemui.plugins.seedling.state.h hVarP = com.heytap.log.core.bean.b.p();
                    String strE = mVar.e();
                    if (strE != null) {
                        String[] strArr = hVarP.i;
                        if (strArr == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("immersiveDefaultAppList");
                            strArr = null;
                        }
                        zQ = F2.Q(strArr, strE);
                    } else {
                        hVarP.getClass();
                        zQ = false;
                    }
                    if (zQ) {
                        z = true;
                    }
                }
                z = false;
            } else {
                com.oplus.systemui.plugins.seedling.data.config.e eVar2 = info.d;
                if (eVar2 == null || eVar2.y == 0 || ((Number) com.oplus.systemui.plugins.common.config.a.l.getValue()).intValue() != 0) {
                    z = false;
                } else {
                    z = true;
                }
            }
            if (!z) {
                if (i != 0) {
                    lockNtfMode = LockNtfMode.b;
                } else if (i != 1) {
                    lockNtfMode = LockNtfMode.c;
                } else if (i != 2) {
                    lockNtfMode = LockNtfMode.b;
                } else {
                    lockNtfMode = LockNtfMode.d;
                }
                if (lockNtfMode == LockNtfMode.d) {
                    if (info.l) {
                        i2 = 1;
                    }
                }
            } else if (info.l) {
                i2 = 1;
            }
        }
        return i2 ^ 1;
    }

    public static void e(int i, int i2, String item) {
        Context sysUiCtx;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        Intrinsics.checkNotNullParameter(item, "item");
        StringBuilder sb = new StringBuilder("setSateForItem, item=");
        sb.append(item);
        sb.append(",  state=");
        o.d("Notification", "ImmersiveStateController", AbstractC0517rj.k(sb, i, i2, ", reason="), null, 8);
        if (i2 != 101 && i2 != 111 && i2 != 201 && i2 != 211 && i2 != 302 && i2 != 303) {
            switch (i2) {
            }
        }
        try {
            if (item.length() <= 0 || (sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx()) == null) {
                return;
            }
            String str = item + "_" + ((com.oplus.systemui.plugins.baseservice.i) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.i.class)).f;
            SharedPreferences sharedPreferences = sysUiCtx.getSharedPreferences("immersiveLastState", 0);
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutInt = editorEdit.putInt(str, i)) == null) {
                return;
            }
            editorPutInt.apply();
        } catch (NumberFormatException unused) {
            o.j("Base", "ImmersiveStateController", "reason to number exception.", 8);
        }
    }

    public final com.oplus.systemui.plugins.seedling.notification.surface.e a(String cardKey) {
        Collection<com.oplus.systemui.plugins.seedling.notification.surface.e> collectionValues;
        Intrinsics.checkNotNullParameter(cardKey, "cardKey");
        Map map = (Map) this.d.get(Integer.valueOf(((com.oplus.systemui.plugins.baseservice.i) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.i.class)).f));
        if (map == null || (collectionValues = map.values()) == null) {
            return null;
        }
        for (com.oplus.systemui.plugins.seedling.notification.surface.e eVar : collectionValues) {
            LinkedHashSet linkedHashSetC = eVar.c();
            if (!linkedHashSetC.isEmpty()) {
                Iterator it = linkedHashSetC.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual((String) it.next(), cardKey)) {
                        return eVar;
                    }
                }
            }
        }
        return null;
    }

    public final boolean b() {
        return this.b == LockNtfMode.d;
    }

    public final void d(int i, int i2, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = new StringBuilder("requestImmersiveState, key=");
        sb.append(key);
        sb.append(", mode=");
        o.t("Notification", "ImmersiveStateController", AbstractC0517rj.k(sb, i, i2, ", reason="));
        Bundle bundle = new Bundle();
        bundle.putString("method", "requestImmersiveState");
        bundle.putInt("mode", i);
        bundle.putInt("reason", i2);
        bundle.putString("item", key);
        SeedlingPlugin.IStub iStub = this.e;
        if (iStub != null) {
            iStub.call(bundle);
        }
    }
}
