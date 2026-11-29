package com.oplus.systemui.plugins.shared.data.parse;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.service.notification.StatusBarNotification;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.shared.template.component.model.G;
import com.oplus.systemui.plugins.shared.template.component.model.I;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0852h;
import com.oplus.systemui.plugins.shared.template.component.model.K;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.model.SizeType;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class CustomUIBaseConverter$createPicModel$1 extends FunctionReferenceImpl implements Function0<L> {
    final /* synthetic */ InterfaceC0852h $anim;
    final /* synthetic */ LiveAreaType $areaType;
    final /* synthetic */ I $cacheKey;
    final /* synthetic */ StatusBarNotification $data;
    final /* synthetic */ String $iconRes;
    final /* synthetic */ Object $iconResource;
    final /* synthetic */ SizeType $iconSizeType;
    final /* synthetic */ Intent $intent;
    final /* synthetic */ boolean $isEqualSize;
    final /* synthetic */ boolean $isIcon;
    final /* synthetic */ JSONObject $json;
    final /* synthetic */ Triple<Integer, Integer, Integer> $labelIconSize;
    final /* synthetic */ PendingIntent $pendingIntent;
    final /* synthetic */ JSONObject $progressWidgetJson;
    final /* synthetic */ int $shape;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomUIBaseConverter$createPicModel$1(StatusBarNotification statusBarNotification, String str, SizeType sizeType, LiveAreaType liveAreaType, Object obj, h hVar, Triple triple, int i, boolean z, boolean z2, JSONObject jSONObject, InterfaceC0852h interfaceC0852h, Intent intent, PendingIntent pendingIntent, I i2, JSONObject jSONObject2) {
        super(0, Intrinsics.Kotlin.class, "buildPicModel", "createPicModel$buildPicModel(Landroid/service/notification/StatusBarNotification;Ljava/lang/String;Lcom/oplus/systemui/plugins/shared/template/component/model/SizeType;Lcom/oplus/systemui/plugins/shared/data/parse/LiveAreaType;Ljava/lang/Object;Lcom/oplus/systemui/plugins/shared/data/parse/CustomUIBaseConverter;Lkotlin/Triple;IZZLorg/json/JSONObject;Lcom/oplus/systemui/plugins/shared/template/component/model/AnimModel;Landroid/content/Intent;Landroid/app/PendingIntent;Lcom/oplus/systemui/plugins/shared/template/component/model/PicModel$PicModelCacheKey;Lorg/json/JSONObject;)Lcom/oplus/systemui/plugins/shared/template/component/model/PicModel;", 0);
        this.$data = statusBarNotification;
        this.$iconRes = str;
        this.$iconSizeType = sizeType;
        this.$areaType = liveAreaType;
        this.$iconResource = obj;
        this.this$0 = hVar;
        this.$labelIconSize = triple;
        this.$shape = i;
        this.$isEqualSize = z;
        this.$isIcon = z2;
        this.$json = jSONObject;
        this.$anim = interfaceC0852h;
        this.$intent = intent;
        this.$pendingIntent = pendingIntent;
        this.$cacheKey = i2;
        this.$progressWidgetJson = jSONObject2;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0467  */
    /* JADX WARN: Code duplicated, block: B:58:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:59:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:62:0x0204  */
    @Override // kotlin.jvm.functions.Function0
    public final L invoke() {
        PendingIntent pendingIntent;
        I i;
        Triple<Integer, Integer, Integer> iconSize;
        Bitmap bitmapD;
        Pair pair;
        boolean z;
        List list;
        int dimensionPixelSize;
        String str;
        boolean z2;
        float intrinsicWidth;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        boolean z3;
        int i2;
        Triple<Integer, Integer, Integer> triple;
        Pair pair2;
        StatusBarNotification data = this.$data;
        String str2 = this.$iconRes;
        SizeType sizeType = this.$iconSizeType;
        LiveAreaType type = this.$areaType;
        Object obj = this.$iconResource;
        h hVar = this.this$0;
        Triple<Integer, Integer, Integer> triple2 = this.$labelIconSize;
        int i3 = this.$shape;
        boolean z4 = this.$isEqualSize;
        boolean z5 = this.$isIcon;
        JSONObject weightJSONObject = this.$json;
        InterfaceC0852h interfaceC0852h = this.$anim;
        Intent intent = this.$intent;
        PendingIntent pendingIntent2 = this.$pendingIntent;
        I i4 = this.$cacheKey;
        JSONObject jSONObject = this.$progressWidgetJson;
        String str3 = data.getKey() + "|" + str2 + "|" + sizeType + "|" + type;
        Integer num = null;
        Icon icon = obj instanceof Icon ? (Icon) obj : null;
        Drawable drawable = obj instanceof Drawable ? (Drawable) obj : null;
        InterfaceC0206ge interfaceC0206ge = f.a;
        Drawable drawable2 = drawable;
        Drawable drawableS = f.s(hVar.b, obj);
        Context context = hVar.a;
        Icon icon2 = icon;
        if (triple2 == null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sizeType, "size");
            Intrinsics.checkNotNullParameter(type, "type");
            int iOrdinal = type.ordinal();
            pendingIntent = pendingIntent2;
            if (iOrdinal == 0 || iOrdinal == 1) {
                interfaceC0852h = interfaceC0852h;
                i = i4;
                int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.pic_header_size);
                Integer numValueOf = Integer.valueOf(dimensionPixelSize4);
                if (!z4) {
                    dimensionPixelSize4 = 0;
                }
                iconSize = new Triple<>(numValueOf, Integer.valueOf(dimensionPixelSize4), Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.pic_header_radius)));
            } else {
                if (iOrdinal != 5) {
                    int iOrdinal2 = sizeType.ordinal();
                    if (iOrdinal2 == 0) {
                        pair2 = new Pair(Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.pic_mini_size)), Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.pic_mini_radius)));
                    } else if (iOrdinal2 == 1) {
                        pair2 = new Pair(Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.pic_small_size)), Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.pic_small_radius)));
                    } else if (iOrdinal2 == 2) {
                        pair2 = new Pair(Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.pic_regular_size)), Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.pic_regular_radius)));
                    } else {
                        if (iOrdinal2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        pair2 = new Pair(Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.pic_large_size)), Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.pic_large_radius)));
                    }
                    int iIntValue = ((Number) pair2.a()).intValue();
                    int iIntValue2 = ((Number) pair2.b()).intValue();
                    int i5 = iIntValue;
                    Integer numValueOf2 = Integer.valueOf(i5);
                    if (!z4) {
                        i5 = 0;
                    }
                    i = i4;
                    triple = new Triple<>(numValueOf2, Integer.valueOf(i5), Integer.valueOf(iIntValue2));
                } else {
                    interfaceC0852h = interfaceC0852h;
                    i = i4;
                    int dimensionPixelSize5 = context.getResources().getDimensionPixelSize(R.dimen.pic_mini_radius);
                    if (i3 == 1) {
                        int dimensionPixelSize6 = context.getResources().getDimensionPixelSize(R.dimen.pic_mini_card_height);
                        iconSize = new Triple<>(Integer.valueOf(dimensionPixelSize6), Integer.valueOf(dimensionPixelSize6), Integer.valueOf(dimensionPixelSize5));
                    } else if (i3 != 2) {
                        int dimensionPixelSize7 = context.getResources().getDimensionPixelSize(R.dimen.pic_mini_card_width);
                        triple = new Triple<>(Integer.valueOf(dimensionPixelSize7), Integer.valueOf(dimensionPixelSize7), Integer.valueOf(dimensionPixelSize5));
                    } else {
                        if (drawableS != null) {
                            z2 = drawableS.getIntrinsicHeight() > drawableS.getIntrinsicWidth();
                            if (drawableS.getIntrinsicWidth() > 0 && drawableS.getIntrinsicHeight() > 0) {
                                intrinsicWidth = drawableS.getIntrinsicWidth() / drawableS.getIntrinsicHeight();
                            }
                            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.pic_mini_card_height);
                            dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.pic_mini_card_width);
                            z3 = z2;
                            if (z2) {
                                i2 = dimensionPixelSize2;
                            } else {
                                i2 = (int) (dimensionPixelSize3 / intrinsicWidth);
                            }
                            Integer numValueOf3 = Integer.valueOf(i2);
                            if (z3) {
                                dimensionPixelSize3 = (int) (dimensionPixelSize2 * intrinsicWidth);
                            }
                            iconSize = new Triple<>(numValueOf3, Integer.valueOf(dimensionPixelSize3), Integer.valueOf(dimensionPixelSize5));
                        } else {
                            z2 = false;
                        }
                        intrinsicWidth = 1.0f;
                        dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.pic_mini_card_height);
                        dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.pic_mini_card_width);
                        z3 = z2;
                        if (z2) {
                            i2 = dimensionPixelSize2;
                        } else {
                            i2 = (int) (dimensionPixelSize3 / intrinsicWidth);
                        }
                        Integer numValueOf4 = Integer.valueOf(i2);
                        if (z3) {
                            dimensionPixelSize3 = (int) (dimensionPixelSize2 * intrinsicWidth);
                        }
                        iconSize = new Triple<>(numValueOf4, Integer.valueOf(dimensionPixelSize3), Integer.valueOf(dimensionPixelSize5));
                    }
                }
                iconSize = triple;
            }
        } else {
            pendingIntent = pendingIntent2;
            interfaceC0852h = interfaceC0852h;
            i = i4;
            iconSize = triple2;
        }
        Intrinsics.checkNotNullParameter(iconSize, "iconSize");
        if (drawableS == null) {
            bitmapD = null;
        } else {
            Pair pair3 = new Pair(iconSize.d(), iconSize.e());
            int iIntValue3 = ((Number) pair3.a()).intValue();
            int iIntValue4 = ((Number) pair3.b()).intValue();
            int intrinsicWidth2 = drawableS.getIntrinsicWidth();
            int intrinsicHeight = drawableS.getIntrinsicHeight();
            if (iIntValue4 <= 0 || iIntValue3 <= 0) {
                if (iIntValue4 != 0 || iIntValue3 <= 0) {
                    if (intrinsicWidth2 > 0) {
                        iIntValue3 = intrinsicWidth2;
                    }
                    if (intrinsicHeight <= 0) {
                        intrinsicHeight = iIntValue4;
                    }
                    iIntValue4 = iIntValue3;
                    iIntValue3 = intrinsicHeight;
                } else {
                    iIntValue4 = (intrinsicWidth2 <= 0 || intrinsicHeight <= 0) ? iIntValue3 : (int) ((intrinsicWidth2 * iIntValue3) / intrinsicHeight);
                }
            }
            bitmapD = com.heytap.log.strategy.f.d(drawableS, iIntValue4, iIntValue3);
        }
        if (z5) {
            if (bitmapD != null) {
                int iIntValue5 = ((Number) iconSize.e()).intValue();
                int iIntValue6 = ((Number) iconSize.d()).intValue();
                float fIntValue = ((Number) iconSize.f()).intValue();
                String strOptString = weightJSONObject.optString("desc");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                return new G(bitmapD, icon2, drawable2, str3, null, interfaceC0852h, 0, i3, iIntValue5, iIntValue6, fIntValue, intent, pendingIntent, strOptString, i, 80);
            }
            int i6 = CustomUIParseException.b;
            if (drawableS != null) {
                str = (drawableS.getIntrinsicWidth() <= 0 || drawableS.getIntrinsicHeight() <= 0) ? "drawable intrinsic size is invalid" : "buildIconBitmap returned null";
            } else {
                str = "drawable is null";
            }
            throw com.heytap.log.core.bean.b.w("createPicModel", "bitmap", str, "areaType=" + type + ", iconRes=" + str2 + ", iconSize=" + iconSize);
        }
        InterfaceC0852h interfaceC0852h2 = interfaceC0852h;
        I i7 = i;
        com.oplus.systemui.plugins.shared.template.component.model.u uVarD = f.d(context, jSONObject != null ? jSONObject.optJSONObject("ring") : null, data);
        boolean z6 = uVarD != null;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sizeType, "sizeType");
        Intrinsics.checkNotNullParameter(type, "type");
        int iOrdinal3 = type.ordinal();
        if (iOrdinal3 == 0) {
            pair = new Pair(Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.progress_widget_mini_size)), SizeType.b);
        } else if (iOrdinal3 == 3) {
            pair = new Pair(Integer.valueOf(z6 ? context.getResources().getDimensionPixelSize(R.dimen.progress_widget_regular_size_has_ring) : context.getResources().getDimensionPixelSize(R.dimen.progress_widget_regular_size)), SizeType.d);
        } else if (iOrdinal3 != 5) {
            int iOrdinal4 = sizeType.ordinal();
            if (iOrdinal4 == 0) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.progress_widget_mini_size);
            } else if (iOrdinal4 != 1) {
                dimensionPixelSize = z6 ? context.getResources().getDimensionPixelSize(R.dimen.progress_widget_large_size_has_ring) : context.getResources().getDimensionPixelSize(R.dimen.progress_widget_large_size);
            } else {
                dimensionPixelSize = z6 ? context.getResources().getDimensionPixelSize(R.dimen.progress_widget_small_size_has_ring) : context.getResources().getDimensionPixelSize(R.dimen.progress_widget_regular_size);
            }
            pair = new Pair(Integer.valueOf(dimensionPixelSize), sizeType);
        } else {
            pair = new Pair(Integer.valueOf(z6 ? context.getResources().getDimensionPixelSize(R.dimen.progress_widget_small_size_has_ring) : context.getResources().getDimensionPixelSize(R.dimen.progress_widget_small_size)), SizeType.c);
        }
        int iIntValue7 = ((Number) pair.a()).intValue();
        SizeType sizeType2 = (SizeType) pair.b();
        if (weightJSONObject != null) {
            String strOptString2 = weightJSONObject.optString("bgColor");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            num = (Integer) hVar.g(data, strOptString2);
        }
        if (jSONObject != null) {
            z = jSONObject.optInt("showProgress") == 1;
        }
        String strOptString3 = weightJSONObject.optString("progress", "0");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        int i8 = (int) (Float.parseFloat(strOptString3) * 100);
        Intrinsics.checkNotNull(weightJSONObject);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(weightJSONObject, "weightJSONObject");
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObjectOptJSONObject = weightJSONObject.optJSONObject("color");
        if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("colors")) {
            ArrayList arrayList = new ArrayList();
            String strOptString4 = weightJSONObject.optString("color");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            Integer num2 = (Integer) f.m(context, strOptString4, data);
            if (num2 != null) {
                arrayList.add(Integer.valueOf(num2.intValue()));
            }
            list = arrayList;
        } else {
            com.oplus.systemui.plugins.shared.template.component.model.u uVarD2 = f.d(context, jSONObjectOptJSONObject, data);
            list = uVarD2 != null ? uVarD2.c : EmptyList.b;
        }
        int iIntValue8 = num != null ? num.intValue() : 0;
        String strOptString5 = weightJSONObject.optString("desc");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        return new K(bitmapD, icon2, drawable2, str3, i8, z, iIntValue7, sizeType2, list, uVarD, interfaceC0852h2, iIntValue8, intent, pendingIntent, strOptString5, i7);
    }
}
