package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$drawable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f715c;
    public Serializable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Serializable f716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Serializable f717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Serializable f718g;

    public e0(Context context) {
        j9.b bVar;
        String string;
        String str;
        this.f713a = 1;
        this.d = "";
        Objects.requireNonNull(context, "TrackEvent: context is null");
        this.f714b = context;
        ArrayMap arrayMap = new ArrayMap();
        this.f715c = arrayMap;
        arrayMap.put("dataType", 1006);
        String str2 = (String) ((HashMap) m9.a.f7164a.f7222b).get("ssoid");
        arrayMap.put("ssoid", TextUtils.isEmpty(str2) ? "0" : str2);
        l9.g gVar = l9.f.f7072a;
        if (((String) gVar.f7074b) == null) {
            gVar.f();
        }
        arrayMap.put("statSId", (String) gVar.f7074b);
        String strA = o9.a.a(context);
        if (TextUtils.isEmpty(strA)) {
            Log.w("OplusTrack-TrackEvent", "appId is empty");
        } else {
            f(strA);
        }
        HashMap map = j9.b.f6463c;
        synchronized (j9.b.class) {
            bVar = (j9.b) j9.b.f6463c.get(strA);
        }
        if (bVar != null) {
            bVar.b().getClass();
            arrayMap.put("headerFlag", 0);
            arrayMap.put("appVersion", bVar.b().f6461b);
            arrayMap.put(com.heytap.mcssdk.constant.b.f5036e, bVar.b().f6460a);
            arrayMap.put("appName", bVar.b().f6462c);
            return;
        }
        String str3 = "0";
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo != null && (str = packageInfo.versionName) != null) {
                str3 = str;
            }
        } catch (Exception e10) {
            Log.e("OplusTrack-ApkInfoUtil", e10.toString());
        }
        arrayMap.put("appVersion", str3);
        arrayMap.put(com.heytap.mcssdk.constant.b.f5036e, o9.a.b(context));
        try {
            PackageManager packageManager = context.getPackageManager();
            string = packageManager.getPackageInfo(context.getPackageName(), 0).applicationInfo.loadLabel(packageManager).toString();
        } catch (Exception e11) {
            Log.e(okio.a.k("OplusTrack-", "ApkInfoUtil"), e11.toString());
            string = "0";
        }
        arrayMap.put("appName", string);
    }

    public static boolean b(int i7, int[] iArr) {
        for (int i10 : iArr) {
            if (i10 == i7) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList c(Context context, int i7) {
        int iC = h3.c(context, R$attr.colorControlHighlight);
        int iB = h3.b(context, R$attr.colorButtonNormal);
        int[] iArr = h3.f753b;
        int[] iArr2 = h3.d;
        int iC2 = a0.d.c(iC, i7);
        return new ColorStateList(new int[][]{iArr, iArr2, h3.f754c, h3.f756f}, new int[]{iB, iC2, a0.d.c(iC, i7), i7});
    }

    public static LayerDrawable d(j2 j2Var, Context context, int i7) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i7);
        Drawable drawableC = j2Var.c(context, R$drawable.abc_star_black_48dp);
        Drawable drawableC2 = j2Var.c(context, R$drawable.abc_star_half_black_48dp);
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
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    public static void h(Drawable drawable, int i7, PorterDuff.Mode mode) {
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = f0.f735b;
        }
        drawableMutate.setColorFilter(f0.c(i7, mode));
    }

    public void a(String str, String str2) {
        ((ArrayMap) this.f715c).put(str, str2);
    }

    public ColorStateList e(Context context, int i7) {
        if (i7 == R$drawable.abc_edit_text_material) {
            return x1.d.q(context, R$color.abc_tint_edittext);
        }
        if (i7 == R$drawable.abc_switch_track_mtrl_alpha) {
            return x1.d.q(context, R$color.abc_tint_switch_track);
        }
        if (i7 != R$drawable.abc_switch_thumb_material) {
            if (i7 == R$drawable.abc_btn_default_mtrl_shape) {
                return c(context, h3.c(context, R$attr.colorButtonNormal));
            }
            if (i7 == R$drawable.abc_btn_borderless_material) {
                return c(context, 0);
            }
            if (i7 == R$drawable.abc_btn_colored_material) {
                return c(context, h3.c(context, R$attr.colorAccent));
            }
            if (i7 == R$drawable.abc_spinner_mtrl_am_alpha || i7 == R$drawable.abc_spinner_textfield_background_material) {
                return x1.d.q(context, R$color.abc_tint_spinner);
            }
            if (b(i7, (int[]) this.f715c)) {
                return h3.d(context, R$attr.colorControlNormal);
            }
            if (b(i7, (int[]) this.f717f)) {
                return x1.d.q(context, R$color.abc_tint_default);
            }
            if (b(i7, (int[]) this.f718g)) {
                return x1.d.q(context, R$color.abc_tint_btn_checkable);
            }
            if (i7 == R$drawable.abc_seekbar_thumb_material) {
                return x1.d.q(context, R$color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        int i10 = R$attr.colorSwitchThumbNormal;
        ColorStateList colorStateListD = h3.d(context, i10);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = h3.f753b;
            iArr2[0] = h3.b(context, i10);
            iArr[1] = h3.f755e;
            iArr2[1] = h3.c(context, R$attr.colorControlActivated);
            iArr[2] = h3.f756f;
            iArr2[2] = h3.c(context, i10);
        } else {
            int[] iArr3 = h3.f753b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = h3.f755e;
            iArr2[1] = h3.c(context, R$attr.colorControlActivated);
            iArr[2] = h3.f756f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void f(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.d = str;
        a("appIdStr", str);
        if (TextUtils.isDigitsOnly((String) this.d)) {
            ((ArrayMap) this.f715c).put("appId", Integer.valueOf(Integer.parseInt((String) this.d)));
        }
    }

    public void g(Map map) {
        JSONObject jSONObject = new JSONObject();
        if (!map.isEmpty()) {
            try {
                for (String str : map.keySet()) {
                    jSONObject.put(str, map.get(str));
                }
            } catch (Exception e10) {
                Log.e("OplusTrack-CastUtil", e10.toString());
            }
        }
        String string = jSONObject.toString();
        this.f716e = string;
        a("logMap", string);
    }

    public String toString() {
        switch (this.f713a) {
            case 1:
                return " type is :1006, tag is :" + ((String) this.f717f) + ", eventID is :" + ((String) this.f718g) + ", map is :" + ((String) this.f716e);
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int[], java.io.Serializable] */
    public e0() {
        this.f713a = 0;
        this.f714b = new int[]{R$drawable.abc_textfield_search_default_mtrl_alpha, R$drawable.abc_textfield_default_mtrl_alpha, R$drawable.abc_ab_share_pack_mtrl_alpha};
        this.f715c = new int[]{R$drawable.abc_ic_commit_search_api_mtrl_alpha, R$drawable.abc_seekbar_tick_mark_material, R$drawable.abc_ic_menu_share_mtrl_alpha, R$drawable.abc_ic_menu_copy_mtrl_am_alpha, R$drawable.abc_ic_menu_cut_mtrl_alpha, R$drawable.abc_ic_menu_selectall_mtrl_alpha, R$drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.d = new int[]{R$drawable.abc_textfield_activated_mtrl_alpha, R$drawable.abc_textfield_search_activated_mtrl_alpha, R$drawable.abc_cab_background_top_mtrl_alpha, R$drawable.abc_text_cursor_material, R$drawable.abc_text_select_handle_left_mtrl, R$drawable.abc_text_select_handle_middle_mtrl, R$drawable.abc_text_select_handle_right_mtrl};
        this.f716e = new int[]{R$drawable.abc_popup_background_mtrl_mult, R$drawable.abc_cab_background_internal_bg, R$drawable.abc_menu_hardkey_panel_mtrl_mult};
        this.f717f = new int[]{R$drawable.abc_tab_indicator_material, R$drawable.abc_textfield_search_material};
        this.f718g = new int[]{R$drawable.abc_btn_check_material, R$drawable.abc_btn_radio_material, R$drawable.abc_btn_check_material_anim, R$drawable.abc_btn_radio_material_anim};
    }
}
