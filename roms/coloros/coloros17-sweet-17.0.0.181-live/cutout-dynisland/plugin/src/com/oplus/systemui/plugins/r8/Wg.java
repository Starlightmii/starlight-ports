package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.network.FileExtension;
import com.google.gson.JsonIOException;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import com.oplus.utrace.lib.NodeIDKt;
import com.oplus.vfxsdk.naive.parse.COERenderer;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Wg implements InterfaceC0622vc, InterfaceC0570tg, InterfaceC0348lh, Zf, U {
    public final /* synthetic */ int b;
    public Object c;

    public /* synthetic */ Wg(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    public static Wj k(C0509rb c0509rb) {
        HashSet hashSet;
        ArrayList arrayList;
        HashMap map = new HashMap(16);
        map.put("_id", new C0243hn("_id", 1, 1, "INTEGER", true, null));
        map.put("service_id", new C0243hn("service_id", 0, 1, "TEXT", false, null));
        map.put("hashed_service_id", new C0243hn("hashed_service_id", 0, 1, "TEXT", false, null));
        map.put("package_name", new C0243hn("package_name", 0, 1, "TEXT", false, null));
        map.put("label", new C0243hn("label", 0, 1, "TEXT", false, null));
        map.put("icons", new C0243hn("icons", 0, 1, "TEXT", false, null));
        map.put("version_code", new C0243hn("version_code", 0, 1, "INTEGER", true, null));
        map.put("version_name", new C0243hn("version_name", 0, 1, "TEXT", false, null));
        map.put("files_directory_path", new C0243hn("files_directory_path", 0, 1, "TEXT", false, null));
        map.put("last_launch_time", new C0243hn("last_launch_time", 0, 1, "INTEGER", true, null));
        map.put("click_json_string", new C0243hn("click_json_string", 0, 1, "TEXT", false, null));
        map.put("host_package_name", new C0243hn("host_package_name", 0, 1, "TEXT", false, null));
        map.put("host_component_name", new C0243hn("host_component_name", 0, 1, "TEXT", false, null));
        map.put("install_time", new C0243hn("install_time", 0, 1, "INTEGER", true, null));
        map.put("use_template", new C0243hn("use_template", 0, 1, "INTEGER", true, NodeIDKt.DEFAULT_SPAN_NAME));
        map.put("need_delete", new C0243hn("need_delete", 0, 1, "INTEGER", true, NodeIDKt.DEFAULT_SPAN_NAME));
        C0354ln c0354ln = new C0354ln(map, new HashSet(0), new HashSet(0));
        Cursor cursorZ = c0509rb.z("PRAGMA table_info(`UpkEntity`)");
        HashMap map2 = new HashMap();
        try {
            if (cursorZ.getColumnCount() > 0) {
                int columnIndex = cursorZ.getColumnIndex("name");
                int columnIndex2 = cursorZ.getColumnIndex(UTraceSQLiteHelperKt.COL_TYPE);
                int columnIndex3 = cursorZ.getColumnIndex("notnull");
                int columnIndex4 = cursorZ.getColumnIndex("pk");
                int columnIndex5 = cursorZ.getColumnIndex("dflt_value");
                while (cursorZ.moveToNext()) {
                    String string = cursorZ.getString(columnIndex);
                    map2.put(string, new C0243hn(string, cursorZ.getInt(columnIndex4), 2, cursorZ.getString(columnIndex2), cursorZ.getInt(columnIndex3) != 0, cursorZ.getString(columnIndex5)));
                }
            }
            cursorZ.close();
            HashSet hashSet2 = new HashSet();
            Cursor cursorZ2 = c0509rb.z("PRAGMA foreign_key_list(`UpkEntity`)");
            try {
                int columnIndex6 = cursorZ2.getColumnIndex("id");
                int columnIndex7 = cursorZ2.getColumnIndex("seq");
                int columnIndex8 = cursorZ2.getColumnIndex("table");
                int columnIndex9 = cursorZ2.getColumnIndex("on_delete");
                int columnIndex10 = cursorZ2.getColumnIndex("on_update");
                ArrayList arrayListA = C0354ln.a(cursorZ2);
                int count = cursorZ2.getCount();
                int i = 0;
                while (i < count) {
                    cursorZ2.moveToPosition(i);
                    if (cursorZ2.getInt(columnIndex7) != 0) {
                        arrayList = arrayListA;
                    } else {
                        int i2 = cursorZ2.getInt(columnIndex6);
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        int size = arrayListA.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayListA.get(i3);
                            i3++;
                            int i4 = size;
                            C0298jn c0298jn = (C0298jn) obj;
                            ArrayList arrayList4 = arrayListA;
                            if (c0298jn.b == i2) {
                                arrayList2.add(c0298jn.d);
                                arrayList3.add(c0298jn.e);
                            }
                            size = i4;
                            arrayListA = arrayList4;
                        }
                        arrayList = arrayListA;
                        hashSet2.add(new C0270in(cursorZ2.getString(columnIndex8), cursorZ2.getString(columnIndex9), cursorZ2.getString(columnIndex10), arrayList2, arrayList3));
                    }
                    i++;
                    columnIndex6 = columnIndex6;
                    columnIndex7 = columnIndex7;
                    count = count;
                    arrayListA = arrayList;
                }
                cursorZ2.close();
                Cursor cursorZ3 = c0509rb.z("PRAGMA index_list(`UpkEntity`)");
                try {
                    int columnIndex11 = cursorZ3.getColumnIndex("name");
                    int columnIndex12 = cursorZ3.getColumnIndex("origin");
                    int columnIndex13 = cursorZ3.getColumnIndex("unique");
                    if (columnIndex11 != -1 && columnIndex12 != -1 && columnIndex13 != -1) {
                        hashSet = new HashSet();
                        while (true) {
                            if (!cursorZ3.moveToNext()) {
                                cursorZ3.close();
                                break;
                            }
                            if ("c".equals(cursorZ3.getString(columnIndex12))) {
                                C0326kn c0326knB = C0354ln.b(c0509rb, cursorZ3.getString(columnIndex11), cursorZ3.getInt(columnIndex13) == 1);
                                if (c0326knB == null) {
                                    cursorZ3.close();
                                    hashSet = null;
                                    break;
                                }
                                hashSet.add(c0326knB);
                            }
                        }
                    } else {
                        cursorZ3.close();
                        hashSet = null;
                        break;
                    }
                    C0354ln c0354ln2 = new C0354ln(map2, hashSet2, hashSet);
                    if (c0354ln.equals(c0354ln2)) {
                        return new Wj((String) null, true);
                    }
                    return new Wj("UpkEntity(com.pantanal.server.content.upkmanage.entity.UpkEntity).\n Expected:\n" + c0354ln + "\n Found:\n" + c0354ln2, false);
                } catch (Throwable th) {
                    cursorZ3.close();
                    throw th;
                }
            } catch (Throwable th2) {
                cursorZ2.close();
                throw th2;
            }
        } catch (Throwable th3) {
            cursorZ.close();
            throw th3;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0570tg
    public void a(MenuC0069bg menuC0069bg, boolean z) {
        ((LayoutInflaterFactory2C0332l1) this.c).i(menuC0069bg);
    }

    @Override // com.oplus.systemui.plugins.r8.U
    public void b(View view) {
        int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
        ViewPager2 viewPager2 = ((C0357lq) this.c).d;
        if (viewPager2.s) {
            viewPager2.c(currentItem, true);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0622vc
    public void c(C0142e6 c0142e6, String str, Float f, int i) {
        switch (this.b) {
            case 1:
                AbstractC0594uc.J(this, str, f);
                break;
            default:
                AbstractC0594uc.J(this, str, f);
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Zf
    public void d(MenuC0069bg menuC0069bg) {
        Toolbar toolbar = (Toolbar) this.c;
        C0275j0 c0275j0 = toolbar.b.u;
        if (c0275j0 == null || !c0275j0.f()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.H.c).iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0570tg
    public boolean e(MenuC0069bg menuC0069bg) {
        Window.Callback callback = ((LayoutInflaterFactory2C0332l1) this.c).g.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, menuC0069bg);
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.oplus.systemui.plugins.r8.InterfaceC0622vc
    public void f(Object value, String key) {
        switch (this.b) {
            case 1:
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                AbstractC0163f abstractC0163f = (AbstractC0163f) this.c;
                if (abstractC0163f instanceof Xh) {
                    ((Xh) abstractC0163f).b((Float) value);
                } else if (abstractC0163f instanceof Zh) {
                    ((Zh) abstractC0163f).b((Integer) value);
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                float[] fArr = (float[]) value;
                int iHashCode = key.hashCode();
                COERenderer cOERenderer = (COERenderer) this.c;
                switch (iHashCode) {
                    case -192516410:
                        if (key.equals("builtin_layout")) {
                            cOERenderer.layout[2] = fArr[0];
                            cOERenderer.layout[3] = fArr[1];
                        }
                        break;
                    case -7974665:
                        if (key.equals("builtin_rotate")) {
                            cOERenderer.rotation[0] = fArr[0];
                            cOERenderer.rotation[1] = fArr[1];
                        }
                        break;
                    case 554480174:
                        if (key.equals("builtin_scale")) {
                            cOERenderer.scale[0] = fArr[0];
                            cOERenderer.scale[1] = fArr[1];
                        }
                        break;
                    case 952338482:
                        if (key.equals("builtin_translate")) {
                            cOERenderer.layout[0] = fArr[0];
                            cOERenderer.layout[1] = fArr[1];
                        }
                        break;
                }
                cOERenderer.updateTransform();
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Zf
    public boolean g(MenuC0069bg menuC0069bg, MenuItem menuItem) {
        ((Toolbar) this.c).getClass();
        return false;
    }

    public void h(Eg... egArr) {
        for (Eg eg : egArr) {
            int i = eg.a;
            HashMap map = (HashMap) this.c;
            TreeMap treeMap = (TreeMap) map.get(Integer.valueOf(i));
            if (treeMap == null) {
                treeMap = new TreeMap();
                map.put(Integer.valueOf(i), treeMap);
            }
            int i2 = eg.b;
            Eg eg2 = (Eg) treeMap.get(Integer.valueOf(i2));
            if (eg2 != null) {
                Log.w("ROOM", "Overriding migration " + eg2 + " with " + eg);
            }
            treeMap.put(Integer.valueOf(i2), eg);
        }
    }

    public Ff i(Context context, String str, InputStream inputStream, String str2, String str3) {
        Ff ffF;
        FileExtension fileExtension;
        if (str2 == null) {
            str2 = "application/json";
        }
        boolean zContains = str2.contains("application/zip");
        Vg vg = (Vg) this.c;
        if (zContains || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            AbstractC0068bf.a();
            FileExtension fileExtension2 = FileExtension.ZIP;
            ffF = str3 != null ? AbstractC0486qf.f(context, new ZipInputStream(new FileInputStream(vg.l(str, inputStream, fileExtension2))), str) : AbstractC0486qf.f(context, new ZipInputStream(inputStream), null);
            fileExtension = fileExtension2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            AbstractC0068bf.a();
            fileExtension = FileExtension.GZIP;
            ffF = str3 != null ? AbstractC0486qf.c(new GZIPInputStream(new FileInputStream(vg.l(str, inputStream, fileExtension))), str) : AbstractC0486qf.c(new GZIPInputStream(inputStream), null);
        } else {
            AbstractC0068bf.a();
            fileExtension = FileExtension.JSON;
            ffF = str3 != null ? AbstractC0486qf.c(new FileInputStream(vg.l(str, inputStream, fileExtension).getAbsolutePath()), str) : AbstractC0486qf.c(inputStream, null);
        }
        if (str3 != null && ffF.a != null) {
            File file = new File(vg.j(), Vg.h(str, fileExtension, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            AbstractC0068bf.a();
            if (!zRenameTo) {
                AbstractC0068bf.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return ffF;
    }

    public void j(float f) {
        int i = (int) f;
        C0448p5 c0448p5 = (C0448p5) this.c;
        c0448p5.setCircleTranslation(i);
        int i2 = c0448p5.x0;
        if (i2 > 0) {
            float fMax = Math.max(0, Math.min(i2, i));
            float f2 = c0448p5.m() ? 1.0f - (fMax / c0448p5.x0) : fMax / c0448p5.x0;
            c0448p5.setInnerCircleAlpha(1.0f - f2);
            c0448p5.setBarColor(Q6.c(f2, c0448p5.M0, c0448p5.L0));
        }
    }

    public void l(int i) {
        float f = (i >> 16) & 255;
        float f2 = (i >> 8) & 255;
        float f3 = i & 255;
        C0667x1 c0667x1 = (C0667x1) this.c;
        C0394n7 c0394n7 = (C0394n7) c0667x1.c;
        c0394n7.getClass();
        float fD = AbstractC0594uc.d(f, 0.0f, 255.0f);
        float[] fArr = c0394n7.s;
        fArr[0] = fD;
        fArr[1] = AbstractC0594uc.d(f2, 0.0f, 255.0f);
        fArr[2] = AbstractC0594uc.d(f3, 0.0f, 255.0f);
        c0394n7.t = true;
        C0394n7 c0394n8 = (C0394n7) c0667x1.c;
        c0394n8.getClass();
        float fD2 = AbstractC0594uc.d(f, 0.0f, 255.0f);
        float[] fArr2 = c0394n8.u;
        fArr2[0] = fD2;
        fArr2[1] = AbstractC0594uc.d(f2, 0.0f, 255.0f);
        fArr2[2] = AbstractC0594uc.d(f3, 0.0f, 255.0f);
        c0394n8.v = true;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0348lh
    public Object m() {
        switch (this.b) {
            case 8:
                Type type = (Type) this.c;
                if (!(type instanceof ParameterizedType)) {
                    throw new JsonIOException("Invalid EnumSet type: " + type.toString());
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new JsonIOException("Invalid EnumSet type: " + type.toString());
            default:
                Constructor constructor = (Constructor) this.c;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e) {
                    AbstractC0510rc abstractC0510rc = AbstractC0601uj.a;
                    throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
                } catch (InstantiationException e2) {
                    throw new RuntimeException("Failed to invoke constructor '" + AbstractC0601uj.b(constructor) + "' with no args", e2);
                } catch (InvocationTargetException e3) {
                    throw new RuntimeException("Failed to invoke constructor '" + AbstractC0601uj.b(constructor) + "' with no args", e3.getCause());
                }
        }
    }

    public Wg(int i) {
        this.b = i;
        switch (i) {
            case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                this.c = new LinkedHashMap(0, 0.75f, true);
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
            default:
                C0667x1 c0667x1 = new C0667x1(7);
                this.c = c0667x1;
                TextUtils.getLayoutDirectionFromLocale(Locale.getDefault());
                C0394n7 c0394n7 = (C0394n7) c0667x1.c;
                c0394n7.getClass();
                c0394n7.e = AbstractC0594uc.d(1.0f, 0.0f, 1.0f);
                c0394n7.h = true;
                float fD = AbstractC0594uc.d(248.0f, 0.0f, 255.0f);
                float[] fArr = c0394n7.s;
                fArr[0] = fD;
                fArr[1] = AbstractC0594uc.d(119.0f, 0.0f, 255.0f);
                fArr[2] = AbstractC0594uc.d(96.0f, 0.0f, 255.0f);
                c0394n7.t = true;
                float fD2 = AbstractC0594uc.d(248.0f, 0.0f, 255.0f);
                float[] fArr2 = c0394n7.u;
                fArr2[0] = fD2;
                fArr2[1] = AbstractC0594uc.d(119.0f, 0.0f, 255.0f);
                fArr2[2] = AbstractC0594uc.d(96.0f, 0.0f, 255.0f);
                c0394n7.v = true;
                c0394n7.q = AbstractC0594uc.d(500.0f, 10.0f, 2000.0f);
                c0394n7.r = true;
                c0394n7.p = AbstractC0594uc.d(0.008f, 0.0f, 0.1f);
                c0394n7.r = true;
                c0394n7.y = AbstractC0594uc.d(2.0f, 0.0f, 3.0f);
                c0394n7.A = true;
                c0394n7.z = AbstractC0594uc.d(1.0f, 0.0f, 3.0f);
                c0394n7.A = true;
                c0394n7.B = AbstractC0594uc.e(1, 0, 5);
                c0394n7.D = true;
                c0394n7.g = AbstractC0594uc.d(0.2f, 0.0f, 1.0f);
                c0394n7.h = true;
                c0394n7.k = AbstractC0594uc.d(0.1f, 0.0f, 2.0f);
                c0394n7.m = true;
                c0394n7.l = AbstractC0594uc.d(0.0f, 0.0f, 5.0f);
                c0394n7.m = true;
                c0394n7.w = AbstractC0594uc.d(0.0f, 0.0f, 1.0f);
                c0394n7.A = true;
                c0394n7.x = AbstractC0594uc.d(0.0f, 0.0f, 1.0f);
                c0394n7.A = true;
                c0394n7.n = AbstractC0594uc.d(0.0f, 0.0f, 1.0f);
                c0394n7.r = true;
                c0394n7.o = AbstractC0594uc.d(0.0f, 0.0f, 1.0f);
                c0394n7.r = true;
                break;
            case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                break;
        }
    }

    public Wg(Vg vg, C0730z8 c0730z8) {
        this.b = 0;
        this.c = vg;
    }

    public Wg(TextView textView) {
        this.b = 10;
        this.c = new J9(textView);
    }
}
