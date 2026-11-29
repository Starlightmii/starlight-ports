package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.CancellationSignal;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.template.component.model.ProgressModel$TrackPosition;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import com.oplus.systemui.plugins.shared.template.component.view.CustomProgressBarView;
import com.oplus.systemui.plugins.shared.template.component.view.ProgressBarSubView;
import com.pantanal.server.content.upkmanage.database.SeedlingDatabase_Impl;
import com.pantanal.server.content.upkmanage.entity.UpkEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0388n1 implements InterfaceC0217gp {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Object f;

    public C0388n1(CustomProgressBarView host, ConstraintLayout rootLayout, ProgressBarSubView progressBar, CustomLottieView trackerIcon) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        Intrinsics.checkNotNullParameter(trackerIcon, "trackerIcon");
        this.a = host;
        this.b = rootLayout;
        this.c = progressBar;
        this.d = trackerIcon;
        this.e = ProgressModel$TrackPosition.c;
        this.f = new com.oplus.systemui.plugins.seedling.data.interactor.a(13, this);
    }

    public static boolean k(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList l(Context context, int i) {
        int iC = AbstractC0689xn.c(context, R.attr.colorControlHighlight);
        int iB = AbstractC0689xn.b(context, R.attr.colorButtonNormal);
        int[] iArr = AbstractC0689xn.b;
        int[] iArr2 = AbstractC0689xn.d;
        int iG = Q6.g(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, AbstractC0689xn.c, AbstractC0689xn.f}, new int[]{iB, iG, Q6.g(iC, i), i});
    }

    public static LayerDrawable m(Oj oj, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableC = oj.c(context, R.drawable.abc_star_black_48dp);
        Drawable drawableC2 = oj.c(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableC instanceof BitmapDrawable) && drawableC.getIntrinsicWidth() == dimensionPixelSize && drawableC.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableC;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableC.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableC2 instanceof BitmapDrawable) && drawableC2.getIntrinsicWidth() == dimensionPixelSize && drawableC2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableC2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableC2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableC2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void p(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterE;
        Rect rect = AbstractC0173f9.a;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = C0416o1.b;
        }
        PorterDuff.Mode mode2 = C0416o1.b;
        synchronized (C0416o1.class) {
            porterDuffColorFilterE = Oj.e(i, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterE);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public int a(String str) {
        SeedlingDatabase_Impl seedlingDatabase_Impl = (SeedlingDatabase_Impl) this.a;
        seedlingDatabase_Impl.assertNotSuspendingTransaction();
        C0300jp c0300jp = (C0300jp) this.d;
        InterfaceC0159en interfaceC0159enA = c0300jp.a();
        interfaceC0159enA.h(1, str);
        seedlingDatabase_Impl.beginTransaction();
        try {
            int iK = interfaceC0159enA.k();
            seedlingDatabase_Impl.setTransactionSuccessful();
            return iK;
        } finally {
            seedlingDatabase_Impl.endTransaction();
            c0300jp.d(interfaceC0159enA);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public UpkEntity b(int i, String str) throws Throwable {
        Xj xj;
        UpkEntity upkEntity;
        Xj xjA = Xj.a(2, "select *from UpkEntity where service_id = (?) and version_code = (?)");
        if (str == null) {
            xjA.n(1);
        } else {
            xjA.h(1, str);
        }
        xjA.s(2, i);
        SeedlingDatabase_Impl seedlingDatabase_Impl = (SeedlingDatabase_Impl) this.a;
        seedlingDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = seedlingDatabase_Impl.query(xjA, (CancellationSignal) null);
        try {
            int iQ = AbstractC0324kl.q(cursorQuery, "_id");
            int iQ2 = AbstractC0324kl.q(cursorQuery, "service_id");
            int iQ3 = AbstractC0324kl.q(cursorQuery, "hashed_service_id");
            int iQ4 = AbstractC0324kl.q(cursorQuery, "package_name");
            int iQ5 = AbstractC0324kl.q(cursorQuery, "label");
            int iQ6 = AbstractC0324kl.q(cursorQuery, "icons");
            int iQ7 = AbstractC0324kl.q(cursorQuery, "version_code");
            int iQ8 = AbstractC0324kl.q(cursorQuery, "version_name");
            int iQ9 = AbstractC0324kl.q(cursorQuery, "files_directory_path");
            int iQ10 = AbstractC0324kl.q(cursorQuery, "last_launch_time");
            int iQ11 = AbstractC0324kl.q(cursorQuery, "click_json_string");
            int iQ12 = AbstractC0324kl.q(cursorQuery, "host_package_name");
            int iQ13 = AbstractC0324kl.q(cursorQuery, "host_component_name");
            int iQ14 = AbstractC0324kl.q(cursorQuery, "install_time");
            xj = xjA;
            try {
                int iQ15 = AbstractC0324kl.q(cursorQuery, "use_template");
                int iQ16 = AbstractC0324kl.q(cursorQuery, "need_delete");
                if (cursorQuery.moveToFirst()) {
                    UpkEntity upkEntity2 = new UpkEntity();
                    upkEntity2.setId(cursorQuery.getLong(iQ));
                    upkEntity2.setServiceId(cursorQuery.isNull(iQ2) ? null : cursorQuery.getString(iQ2));
                    upkEntity2.setHashServiceId(cursorQuery.isNull(iQ3) ? null : cursorQuery.getString(iQ3));
                    upkEntity2.setPackageName(cursorQuery.isNull(iQ4) ? null : cursorQuery.getString(iQ4));
                    upkEntity2.setLabel(cursorQuery.isNull(iQ5) ? null : cursorQuery.getString(iQ5));
                    upkEntity2.setIcons(cursorQuery.isNull(iQ6) ? null : cursorQuery.getString(iQ6));
                    upkEntity2.setVersionCode(cursorQuery.getInt(iQ7));
                    upkEntity2.setVersionName(cursorQuery.isNull(iQ8) ? null : cursorQuery.getString(iQ8));
                    upkEntity2.setFilesDirectoryPath(cursorQuery.isNull(iQ9) ? null : cursorQuery.getString(iQ9));
                    upkEntity2.setLastLaunchTime(cursorQuery.getLong(iQ10));
                    upkEntity2.setClickJsonString(cursorQuery.isNull(iQ11) ? null : cursorQuery.getString(iQ11));
                    upkEntity2.setHostPackageName(cursorQuery.isNull(iQ12) ? null : cursorQuery.getString(iQ12));
                    upkEntity2.setHostComponentName(cursorQuery.isNull(iQ13) ? null : cursorQuery.getString(iQ13));
                    upkEntity2.setInstallTime(cursorQuery.getLong(iQ14));
                    upkEntity2.setUseTemplate(cursorQuery.getInt(iQ15));
                    upkEntity2.setNeedDelete(cursorQuery.getInt(iQ16));
                    upkEntity = upkEntity2;
                } else {
                    upkEntity = null;
                }
                cursorQuery.close();
                xj.p();
                return upkEntity;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                xj.p();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            xj = xjA;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public UpkEntity c(String str) throws Throwable {
        Xj xj;
        UpkEntity upkEntity;
        Xj xjA = Xj.a(1, "SELECT * FROM UpkEntity WHERE host_package_name = ?");
        xjA.h(1, str);
        SeedlingDatabase_Impl seedlingDatabase_Impl = (SeedlingDatabase_Impl) this.a;
        seedlingDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = seedlingDatabase_Impl.query(xjA, (CancellationSignal) null);
        try {
            int iQ = AbstractC0324kl.q(cursorQuery, "_id");
            int iQ2 = AbstractC0324kl.q(cursorQuery, "service_id");
            int iQ3 = AbstractC0324kl.q(cursorQuery, "hashed_service_id");
            int iQ4 = AbstractC0324kl.q(cursorQuery, "package_name");
            int iQ5 = AbstractC0324kl.q(cursorQuery, "label");
            int iQ6 = AbstractC0324kl.q(cursorQuery, "icons");
            int iQ7 = AbstractC0324kl.q(cursorQuery, "version_code");
            int iQ8 = AbstractC0324kl.q(cursorQuery, "version_name");
            int iQ9 = AbstractC0324kl.q(cursorQuery, "files_directory_path");
            int iQ10 = AbstractC0324kl.q(cursorQuery, "last_launch_time");
            int iQ11 = AbstractC0324kl.q(cursorQuery, "click_json_string");
            int iQ12 = AbstractC0324kl.q(cursorQuery, "host_package_name");
            int iQ13 = AbstractC0324kl.q(cursorQuery, "host_component_name");
            int iQ14 = AbstractC0324kl.q(cursorQuery, "install_time");
            xj = xjA;
            try {
                int iQ15 = AbstractC0324kl.q(cursorQuery, "use_template");
                int iQ16 = AbstractC0324kl.q(cursorQuery, "need_delete");
                if (cursorQuery.moveToFirst()) {
                    UpkEntity upkEntity2 = new UpkEntity();
                    upkEntity2.setId(cursorQuery.getLong(iQ));
                    upkEntity2.setServiceId(cursorQuery.isNull(iQ2) ? null : cursorQuery.getString(iQ2));
                    upkEntity2.setHashServiceId(cursorQuery.isNull(iQ3) ? null : cursorQuery.getString(iQ3));
                    upkEntity2.setPackageName(cursorQuery.isNull(iQ4) ? null : cursorQuery.getString(iQ4));
                    upkEntity2.setLabel(cursorQuery.isNull(iQ5) ? null : cursorQuery.getString(iQ5));
                    upkEntity2.setIcons(cursorQuery.isNull(iQ6) ? null : cursorQuery.getString(iQ6));
                    upkEntity2.setVersionCode(cursorQuery.getInt(iQ7));
                    upkEntity2.setVersionName(cursorQuery.isNull(iQ8) ? null : cursorQuery.getString(iQ8));
                    upkEntity2.setFilesDirectoryPath(cursorQuery.isNull(iQ9) ? null : cursorQuery.getString(iQ9));
                    upkEntity2.setLastLaunchTime(cursorQuery.getLong(iQ10));
                    upkEntity2.setClickJsonString(cursorQuery.isNull(iQ11) ? null : cursorQuery.getString(iQ11));
                    upkEntity2.setHostPackageName(cursorQuery.isNull(iQ12) ? null : cursorQuery.getString(iQ12));
                    upkEntity2.setHostComponentName(cursorQuery.isNull(iQ13) ? null : cursorQuery.getString(iQ13));
                    upkEntity2.setInstallTime(cursorQuery.getLong(iQ14));
                    upkEntity2.setUseTemplate(cursorQuery.getInt(iQ15));
                    upkEntity2.setNeedDelete(cursorQuery.getInt(iQ16));
                    upkEntity = upkEntity2;
                } else {
                    upkEntity = null;
                }
                cursorQuery.close();
                xj.p();
                return upkEntity;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                xj.p();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            xj = xjA;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public void d(int i, String str) {
        SeedlingDatabase_Impl seedlingDatabase_Impl = (SeedlingDatabase_Impl) this.a;
        seedlingDatabase_Impl.assertNotSuspendingTransaction();
        C0300jp c0300jp = (C0300jp) this.e;
        InterfaceC0159en interfaceC0159enA = c0300jp.a();
        interfaceC0159enA.h(1, str);
        interfaceC0159enA.s(2, i);
        seedlingDatabase_Impl.beginTransaction();
        try {
            interfaceC0159enA.k();
            seedlingDatabase_Impl.setTransactionSuccessful();
        } finally {
            seedlingDatabase_Impl.endTransaction();
            c0300jp.d(interfaceC0159enA);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public UpkEntity e(String str) throws Throwable {
        Xj xj;
        UpkEntity upkEntity;
        Xj xjA = Xj.a(1, "SELECT * FROM UpkEntity WHERE service_id = ? and need_delete = -1");
        xjA.h(1, str);
        SeedlingDatabase_Impl seedlingDatabase_Impl = (SeedlingDatabase_Impl) this.a;
        seedlingDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = seedlingDatabase_Impl.query(xjA, (CancellationSignal) null);
        try {
            int iQ = AbstractC0324kl.q(cursorQuery, "_id");
            int iQ2 = AbstractC0324kl.q(cursorQuery, "service_id");
            int iQ3 = AbstractC0324kl.q(cursorQuery, "hashed_service_id");
            int iQ4 = AbstractC0324kl.q(cursorQuery, "package_name");
            int iQ5 = AbstractC0324kl.q(cursorQuery, "label");
            int iQ6 = AbstractC0324kl.q(cursorQuery, "icons");
            int iQ7 = AbstractC0324kl.q(cursorQuery, "version_code");
            int iQ8 = AbstractC0324kl.q(cursorQuery, "version_name");
            int iQ9 = AbstractC0324kl.q(cursorQuery, "files_directory_path");
            int iQ10 = AbstractC0324kl.q(cursorQuery, "last_launch_time");
            int iQ11 = AbstractC0324kl.q(cursorQuery, "click_json_string");
            int iQ12 = AbstractC0324kl.q(cursorQuery, "host_package_name");
            int iQ13 = AbstractC0324kl.q(cursorQuery, "host_component_name");
            int iQ14 = AbstractC0324kl.q(cursorQuery, "install_time");
            xj = xjA;
            try {
                int iQ15 = AbstractC0324kl.q(cursorQuery, "use_template");
                int iQ16 = AbstractC0324kl.q(cursorQuery, "need_delete");
                if (cursorQuery.moveToFirst()) {
                    UpkEntity upkEntity2 = new UpkEntity();
                    upkEntity2.setId(cursorQuery.getLong(iQ));
                    upkEntity2.setServiceId(cursorQuery.isNull(iQ2) ? null : cursorQuery.getString(iQ2));
                    upkEntity2.setHashServiceId(cursorQuery.isNull(iQ3) ? null : cursorQuery.getString(iQ3));
                    upkEntity2.setPackageName(cursorQuery.isNull(iQ4) ? null : cursorQuery.getString(iQ4));
                    upkEntity2.setLabel(cursorQuery.isNull(iQ5) ? null : cursorQuery.getString(iQ5));
                    upkEntity2.setIcons(cursorQuery.isNull(iQ6) ? null : cursorQuery.getString(iQ6));
                    upkEntity2.setVersionCode(cursorQuery.getInt(iQ7));
                    upkEntity2.setVersionName(cursorQuery.isNull(iQ8) ? null : cursorQuery.getString(iQ8));
                    upkEntity2.setFilesDirectoryPath(cursorQuery.isNull(iQ9) ? null : cursorQuery.getString(iQ9));
                    upkEntity2.setLastLaunchTime(cursorQuery.getLong(iQ10));
                    upkEntity2.setClickJsonString(cursorQuery.isNull(iQ11) ? null : cursorQuery.getString(iQ11));
                    upkEntity2.setHostPackageName(cursorQuery.isNull(iQ12) ? null : cursorQuery.getString(iQ12));
                    upkEntity2.setHostComponentName(cursorQuery.isNull(iQ13) ? null : cursorQuery.getString(iQ13));
                    upkEntity2.setInstallTime(cursorQuery.getLong(iQ14));
                    upkEntity2.setUseTemplate(cursorQuery.getInt(iQ15));
                    upkEntity2.setNeedDelete(cursorQuery.getInt(iQ16));
                    upkEntity = upkEntity2;
                } else {
                    upkEntity = null;
                }
                cursorQuery.close();
                xj.p();
                return upkEntity;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                xj.p();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            xj = xjA;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public void f() {
        SeedlingDatabase_Impl seedlingDatabase_Impl = (SeedlingDatabase_Impl) this.a;
        seedlingDatabase_Impl.assertNotSuspendingTransaction();
        C0300jp c0300jp = (C0300jp) this.f;
        InterfaceC0159en interfaceC0159enA = c0300jp.a();
        seedlingDatabase_Impl.beginTransaction();
        try {
            interfaceC0159enA.k();
            seedlingDatabase_Impl.setTransactionSuccessful();
        } finally {
            seedlingDatabase_Impl.endTransaction();
            c0300jp.d(interfaceC0159enA);
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public Qa g() {
        Xj xjA = Xj.a(0, "SELECT * FROM UpkEntity");
        return androidx.room.a.a((SeedlingDatabase_Impl) this.a, new String[]{UpkEntity.TABLE_NAME}, new CallableC0328kp(this, xjA));
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public void h(UpkEntity upkEntity) {
        SeedlingDatabase_Impl seedlingDatabase_Impl = (SeedlingDatabase_Impl) this.a;
        seedlingDatabase_Impl.assertNotSuspendingTransaction();
        seedlingDatabase_Impl.beginTransaction();
        try {
            C0300jp c0300jp = (C0300jp) this.c;
            InterfaceC0159en interfaceC0159enA = c0300jp.a();
            try {
                c0300jp.b(interfaceC0159enA, upkEntity);
                interfaceC0159enA.k();
                c0300jp.d(interfaceC0159enA);
                seedlingDatabase_Impl.setTransactionSuccessful();
                seedlingDatabase_Impl.endTransaction();
            } catch (Throwable th) {
                c0300jp.d(interfaceC0159enA);
                throw th;
            }
        } catch (Throwable th2) {
            seedlingDatabase_Impl.endTransaction();
            throw th2;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public void i(UpkEntity upkEntity) {
        SeedlingDatabase_Impl seedlingDatabase_Impl = (SeedlingDatabase_Impl) this.a;
        seedlingDatabase_Impl.assertNotSuspendingTransaction();
        seedlingDatabase_Impl.beginTransaction();
        try {
            C0300jp c0300jp = (C0300jp) this.b;
            InterfaceC0159en interfaceC0159enA = c0300jp.a();
            try {
                c0300jp.b(interfaceC0159enA, upkEntity);
                interfaceC0159enA.y();
                c0300jp.d(interfaceC0159enA);
                seedlingDatabase_Impl.setTransactionSuccessful();
                seedlingDatabase_Impl.endTransaction();
            } catch (Throwable th) {
                c0300jp.d(interfaceC0159enA);
                throw th;
            }
        } catch (Throwable th2) {
            seedlingDatabase_Impl.endTransaction();
            throw th2;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0217gp
    public List j() {
        Xj xjA = Xj.a(0, "select files_directory_path from UpkEntity where need_delete = 1");
        SeedlingDatabase_Impl seedlingDatabase_Impl = (SeedlingDatabase_Impl) this.a;
        seedlingDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = seedlingDatabase_Impl.query(xjA, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.isNull(0) ? null : cursorQuery.getString(0));
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            xjA.p();
        }
    }

    public ColorStateList n(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return fr.t(context, R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            return fr.t(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return l(context, AbstractC0689xn.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return l(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return l(context, AbstractC0689xn.c(context, R.attr.colorAccent));
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return fr.t(context, R.color.abc_tint_spinner);
            }
            if (k((int[]) this.b, i)) {
                return AbstractC0689xn.d(context, R.attr.colorControlNormal);
            }
            if (k((int[]) this.e, i)) {
                return fr.t(context, R.color.abc_tint_default);
            }
            if (k((int[]) this.f, i)) {
                return fr.t(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return fr.t(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = AbstractC0689xn.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = AbstractC0689xn.b;
            iArr2[0] = AbstractC0689xn.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = AbstractC0689xn.e;
            iArr2[1] = AbstractC0689xn.c(context, R.attr.colorControlActivated);
            iArr[2] = AbstractC0689xn.f;
            iArr2[2] = AbstractC0689xn.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = AbstractC0689xn.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = AbstractC0689xn.e;
            iArr2[1] = AbstractC0689xn.c(context, R.attr.colorControlActivated);
            iArr[2] = AbstractC0689xn.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void o() {
        if (((CustomLottieView) this.d).getVisibility() == 0 && ((CustomProgressBarView) this.a).isAttachedToWindow()) {
            ProgressBarSubView progressBarSubView = (ProgressBarSubView) this.c;
            com.oplus.systemui.plugins.seedling.data.interactor.a aVar = (com.oplus.systemui.plugins.seedling.data.interactor.a) this.f;
            progressBarSubView.removeCallbacks(aVar);
            progressBarSubView.post(aVar);
        }
    }

    public C0388n1(SeedlingDatabase_Impl seedlingDatabase_Impl) {
        this.a = seedlingDatabase_Impl;
        this.b = new C0300jp(seedlingDatabase_Impl, 1);
        new AtomicBoolean(false);
        this.c = new C0300jp(seedlingDatabase_Impl, 2);
        new AtomicBoolean(false);
        new AtomicBoolean(false);
        new AtomicBoolean(false);
        this.d = new C0300jp(seedlingDatabase_Impl, 3);
        new AtomicBoolean(false);
        this.e = new C0300jp(seedlingDatabase_Impl, 4);
        this.f = new C0300jp(seedlingDatabase_Impl, 0);
        new AtomicBoolean(false);
    }

    public C0388n1() {
        this.a = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        this.b = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.c = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};
        this.d = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        this.e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }
}
