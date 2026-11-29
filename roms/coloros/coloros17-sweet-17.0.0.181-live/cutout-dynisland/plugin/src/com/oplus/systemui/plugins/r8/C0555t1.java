package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0;
import com.oplus.systemui.plugins.seedling.card.animation.C0812b;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import com.pantanal.server.content.upkmanage.database.SeedlingDatabase_Impl;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0555t1 implements InterfaceC0622vc, InterfaceC0750a0 {
    public int b;
    public Object c;
    public Object d;

    public /* synthetic */ C0555t1(int i, Object obj, Object obj2) {
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public static void b(String str) {
        if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e) {
            Log.w("SupportSQLite", "delete failed: ", e);
        }
    }

    public void a() {
        Gn gn;
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            Rect rect = AbstractC0173f9.a;
        }
        if (drawable == null || (gn = (Gn) this.d) == null) {
            return;
        }
        C0416o1.d(drawable, gn, imageView.getDrawableState());
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0622vc
    public void c(C0142e6 c0142e6, String str, Float f, int i) {
        AbstractC0594uc.J(this, str, f);
    }

    public void d(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = AbstractC0239hj.f;
        C0222h2 c0222h2L = C0222h2.l(context, attributeSet, iArr, i);
        Context context2 = imageView.getContext();
        WeakHashMap weakHashMap = Yp.a;
        Vp.d(imageView, context2, iArr, attributeSet, (TypedArray) c0222h2L.b, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) c0222h2L.b;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = fr.u(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                Rect rect = AbstractC0173f9.a;
            }
            if (typedArray.hasValue(2)) {
                AbstractC0734zc.c(imageView, c0222h2L.f(2));
            }
            if (typedArray.hasValue(3)) {
                AbstractC0734zc.d(imageView, AbstractC0173f9.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            c0222h2L.n();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:? A[LOOP:3: B:12:0x0022->B:91:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0070 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x005b A[SYNTHETIC] */
    public void e(C0509rb c0509rb, int i, int i2) {
        List list;
        TreeMap treeMap;
        Set setKeySet;
        Iterator it;
        boolean z;
        int iIntValue;
        C0395n8 c0395n8 = (C0395n8) this.c;
        Wg wg = (Wg) this.d;
        int i3 = 0;
        if (c0395n8 != null) {
            Wg wg2 = c0395n8.b;
            wg2.getClass();
            if (i == i2) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean z2 = i2 > i;
                ArrayList arrayList = new ArrayList();
                int i4 = i;
                while (true) {
                    if (z2) {
                        if (i4 < i2) {
                            treeMap = (TreeMap) ((HashMap) wg2.c).get(Integer.valueOf(i4));
                            if (treeMap != null) {
                                if (z2) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    Integer num = (Integer) it.next();
                                    iIntValue = num.intValue();
                                    if (!z2) {
                                        if (iIntValue >= i2 && iIntValue < i4) {
                                            arrayList.add((Eg) treeMap.get(num));
                                            z = true;
                                            i4 = iIntValue;
                                            break;
                                            break;
                                        }
                                    } else if (iIntValue <= i2 && iIntValue > i4) {
                                        arrayList.add((Eg) treeMap.get(num));
                                        z = true;
                                        i4 = iIntValue;
                                        break;
                                    }
                                }
                                if (!z) {
                                }
                            }
                            list = null;
                        } else {
                            list = arrayList;
                        }
                    } else if (i4 > i2) {
                        treeMap = (TreeMap) ((HashMap) wg2.c).get(Integer.valueOf(i4));
                        if (treeMap != null) {
                            if (z2) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z = false;
                                    break;
                                    break;
                                }
                                Integer num2 = (Integer) it.next();
                                iIntValue = num2.intValue();
                                if (!z2) {
                                    if (iIntValue <= i2) {
                                        continue;
                                    }
                                } else if (iIntValue >= i2) {
                                    continue;
                                }
                            }
                            if (!z) {
                            }
                        }
                        list = null;
                    } else {
                        list = arrayList;
                    }
                }
            }
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                Cursor cursorZ = c0509rb.z("SELECT name FROM sqlite_master WHERE type = 'trigger'");
                while (cursorZ.moveToNext()) {
                    try {
                        arrayList2.add(cursorZ.getString(0));
                    } catch (Throwable th) {
                        cursorZ.close();
                        throw th;
                    }
                }
                cursorZ.close();
                int size = arrayList2.size();
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    String str = (String) obj;
                    if (str.startsWith("room_fts_content_sync_")) {
                        c0509rb.g("DROP TRIGGER IF EXISTS ".concat(str));
                    }
                }
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((Eg) it2.next()).a(c0509rb);
                }
                Wj wjK = Wg.k(c0509rb);
                if (wjK.b) {
                    g(c0509rb);
                    return;
                } else {
                    throw new IllegalStateException("Migration didn't properly handle: " + ((String) wjK.c));
                }
            }
        }
        if (((C0395n8) this.c) == null) {
            throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        c0509rb.g("DROP TABLE IF EXISTS `UpkEntity`");
        SeedlingDatabase_Impl seedlingDatabase_Impl = (SeedlingDatabase_Impl) wg.c;
        if (seedlingDatabase_Impl.mCallbacks != null && seedlingDatabase_Impl.mCallbacks.size() > 0) {
            seedlingDatabase_Impl.mCallbacks.get(0).getClass();
            throw new ClassCastException();
        }
        c0509rb.g("CREATE TABLE IF NOT EXISTS `UpkEntity` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `service_id` TEXT, `hashed_service_id` TEXT, `package_name` TEXT, `label` TEXT, `icons` TEXT, `version_code` INTEGER NOT NULL, `version_name` TEXT, `files_directory_path` TEXT, `last_launch_time` INTEGER NOT NULL, `click_json_string` TEXT, `host_package_name` TEXT, `host_component_name` TEXT, `install_time` INTEGER NOT NULL, `use_template` INTEGER NOT NULL DEFAULT -1, `need_delete` INTEGER NOT NULL DEFAULT -1)");
        c0509rb.g("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        c0509rb.g("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '465943d8479475d90b62886a73327eef')");
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0622vc
    public void f(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        switch (((C0142e6) this.c).b.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
                COERenderer cOERenderer = (COERenderer) this.d;
                int layerIndex = cOERenderer.getLayerIndex();
                float[] fArr = (float[]) value;
                ArrayList arrayList = new ArrayList(fArr.length);
                for (float f : fArr) {
                    Intrinsics.checkNotNull(Float.valueOf(f), "null cannot be cast to non-null type kotlin.Any");
                    arrayList.add(Float.valueOf(f));
                }
                Object[] array = arrayList.toArray(new Object[0]);
                cOERenderer.setParameterCache(this.b, key, true, layerIndex, Arrays.copyOf(array, array.length));
                break;
            case 4:
            case 5:
            case 6:
                COERenderer cOERenderer2 = (COERenderer) this.d;
                cOERenderer2.setParameterCache(this.b, key, true, cOERenderer2.getLayerIndex(), value);
                break;
        }
    }

    public void g(C0509rb c0509rb) {
        c0509rb.g("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        c0509rb.g("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '465943d8479475d90b62886a73327eef')");
    }

    @Override // com.oplus.systemui.plugins.seedling.animatorscenes.InterfaceC0750a0
    public com.oplus.systemui.plugins.seedling.engine.animatorengine.h k() {
        com.oplus.systemui.plugins.seedling.engine.animatorengine.h hVar = new com.oplus.systemui.plugins.seedling.engine.animatorengine.h(true);
        com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = (com.oplus.systemui.plugins.seedling.card.ui.model.n) this.c;
        if ((nVar != null ? nVar.c : null) == null) {
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "ShapeDisappearAnimatorScene", "instantView == null");
            return hVar;
        }
        long j = this.b == 2 ? 350L : 200L;
        com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "ShapeDisappearAnimatorScene", "begin create scene, duration: " + j);
        com.oplus.systemui.plugins.seedling.card.animation.F f = new com.oplus.systemui.plugins.seedling.card.animation.F(nVar.c, j);
        hVar.f(new X(10, this));
        View view = (View) this.d;
        View viewL = view != null ? com.heytap.log.strategy.f.l(view) : null;
        com.heytap.log.collect.auto.d dVarT = hVar.t(f);
        if (viewL != null) {
            Context context = viewL.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            dVarT.R(new C0812b(viewL, 0.0f, com.oplus.systemui.plugins.seedling.util.c.a(context, 12.0f), j, 1, (byte) 0));
        }
        return hVar;
    }

    public C0555t1(ImageView imageView) {
        this.b = 0;
        this.c = imageView;
    }
}
