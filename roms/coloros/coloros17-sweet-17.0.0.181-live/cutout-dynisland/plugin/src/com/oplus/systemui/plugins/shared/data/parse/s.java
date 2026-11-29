package com.oplus.systemui.plugins.shared.data.parse;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Pj;
import com.oplus.systemui.plugins.r8.Tj;
import com.oplus.systemui.plugins.shared.data.model.LACapsuleSectionStyle;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.data.model.LayoutAlign;
import com.oplus.systemui.plugins.shared.template.component.model.ButtonListModel$LayoutMode;
import com.oplus.systemui.plugins.shared.template.component.model.C0845a;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.C0857m;
import com.oplus.systemui.plugins.shared.template.component.model.C0858n;
import com.oplus.systemui.plugins.shared.template.component.model.C0860p;
import com.oplus.systemui.plugins.shared.template.component.model.C0861q;
import com.oplus.systemui.plugins.shared.template.component.model.FontWeight;
import com.oplus.systemui.plugins.shared.template.component.model.G;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.model.LabelType;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import com.oplus.wrapper.os.UserHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class s extends v {
    public final Context a;
    public final Context b;

    public s(Context context, Context hostContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.a = context;
        this.b = hostContext;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:113:0x01db  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x022f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0236 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0238  */
    /* JADX WARN: Code duplicated, block: B:127:0x023b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0264  */
    /* JADX WARN: Code duplicated, block: B:134:0x026d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0276  */
    /* JADX WARN: Code duplicated, block: B:139:0x0283  */
    /* JADX WARN: Code duplicated, block: B:141:0x0291  */
    /* JADX WARN: Code duplicated, block: B:142:0x0294  */
    /* JADX WARN: Code duplicated, block: B:145:0x02c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:157:0x030b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0318  */
    /* JADX WARN: Code duplicated, block: B:161:0x031f  */
    /* JADX WARN: Code duplicated, block: B:163:0x032c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0333  */
    /* JADX WARN: Code duplicated, block: B:166:0x033f  */
    /* JADX WARN: Code duplicated, block: B:169:0x0357  */
    /* JADX WARN: Code duplicated, block: B:170:0x035a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0382  */
    /* JADX WARN: Code duplicated, block: B:174:0x0384 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x0386  */
    /* JADX WARN: Code duplicated, block: B:177:0x0397  */
    /* JADX WARN: Code duplicated, block: B:180:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:181:0x03be  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v2, types: [int] */
    /* JADX WARN: Type inference failed for: r38v6 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /* JADX WARN: Type inference failed for: r46v2, types: [com.oplus.systemui.plugins.shared.template.component.model.FontWeight] */
    public static com.oplus.systemui.plugins.shared.data.model.e k(s sVar, StatusBarNotification data, Map dataRepo, boolean z, CharSequence charSequence, CharSequence charSequence2, Pair pair, Integer num, Pair pair2, Integer num2, com.oplus.systemui.plugins.shared.data.model.a aVar, int i) {
        Pair pair3;
        boolean z2;
        CharSequence string;
        ?? r38;
        int i2;
        FontWeight fontWeight;
        Pair pair4;
        int color;
        Object obj;
        Pair pairB;
        int i3;
        Integer numValueOf;
        int iIntValue;
        int iIntValue2;
        int dimensionPixelSize;
        int i4;
        Drawable drawableLoadDrawable;
        boolean z3;
        Drawable drawableLoadDrawable2;
        boolean z4 = (i & 4) != 0 ? false : z;
        CharSequence charSequence3 = (i & 8) != 0 ? null : charSequence;
        CharSequence charSequence4 = (i & 16) != 0 ? null : charSequence2;
        Pair pairB2 = (i & 64) != 0 ? null : pair;
        Integer numValueOf2 = (i & 128) != 0 ? null : num;
        Pair pair5 = (i & 256) != 0 ? null : pair2;
        Integer num3 = (i & 512) != 0 ? null : num2;
        com.oplus.systemui.plugins.shared.data.model.a textLineData = (i & 1024) != 0 ? new com.oplus.systemui.plugins.shared.data.model.a(15) : aVar;
        sVar.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        Intrinsics.checkNotNullParameter(textLineData, "textLineData");
        if (charSequence3 == null) {
            Bundle bundle = data.getNotification().extras;
            charSequence3 = bundle != null ? bundle.getCharSequence("android.title") : null;
        }
        if (charSequence4 == null) {
            Bundle bundle2 = data.getNotification().extras;
            charSequence4 = bundle2 != null ? bundle2.getCharSequence("android.text") : null;
        }
        Bundle bundle3 = data.getNotification().extras;
        CharSequence charSequence5 = bundle3 != null ? bundle3.getCharSequence("android.subText") : null;
        CharSequence charSequenceP = sVar.p(charSequence3);
        CharSequence charSequenceP2 = sVar.p(charSequence4);
        CharSequence charSequenceP3 = sVar.p(charSequence5);
        Context context = sVar.a;
        if (pairB2 == null) {
            Icon largeIcon = data.getNotification().getLargeIcon();
            pairB2 = (largeIcon == null || (drawableLoadDrawable2 = largeIcon.loadDrawable(context)) == null) ? null : com.heytap.log.core.bean.b.b(context, drawableLoadDrawable2, context.getResources().getDimensionPixelSize(R.dimen.card_template_large_icon_size));
        }
        if (numValueOf2 == null) {
            numValueOf2 = Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.card_template_large_icon_size));
        }
        InterfaceC0206ge interfaceC0206ge = f.a;
        Pair pairJ = f.j(context, data);
        Bundle bundle4 = data.getNotification().extras;
        boolean z5 = bundle4 != null && bundle4.getBoolean("android.showChronometer", false);
        Bundle bundle5 = data.getNotification().extras;
        boolean z6 = z5;
        boolean z7 = bundle5 != null && bundle5.getBoolean("android.chronometerCountDown", false);
        int color2 = z4 ? context.getResources().getColor(R.color.mini_card_text_color, null) : context.getResources().getColor(R.color.card_content_title_color, null);
        Float fValueOf = z4 ? Float.valueOf(context.getResources().getDimensionPixelSize(R.dimen.mini_card_text_size)) : null;
        int i5 = z4 ? 1 : textLineData.a;
        int i6 = z4 ? 1 : textLineData.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z4 && charSequenceP.length() == 0 && charSequenceP2.length() == 0) {
            try {
                String packageName = data.getPackageName();
                pair3 = pairJ;
                try {
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    PackageManager packageManager = context.getPackageManager();
                    z3 = z4;
                    try {
                        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 0);
                        Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                        color2 = color2;
                        string = packageManager.getApplicationLabel(applicationInfo).toString();
                        r38 = z3;
                    } catch (PackageManager.NameNotFoundException e) {
                        e = e;
                        com.heytap.log.a.q(8, "onClick NameNotFoundException ", e.getMessage(), "Template", "NotificationStyleDataConverter");
                        z2 = z3;
                        string = charSequenceP;
                        r38 = z2;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    e = e2;
                    z3 = z4;
                    com.heytap.log.a.q(8, "onClick NameNotFoundException ", e.getMessage(), "Template", "NotificationStyleDataConverter");
                    z2 = z3;
                    string = charSequenceP;
                    r38 = z2;
                    if (string != null) {
                        linkedHashMap.put("title", new C0860p(string, Integer.valueOf(color2), fValueOf, null, Integer.valueOf(i5), Integer.valueOf(i6), 3848));
                    }
                    if (r38 != 0) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    if (data.getNotification().when == 0) {
                        if (charSequenceP2.length() != 0) {
                            if (r38 != 0) {
                                fontWeight = FontWeight.b;
                            } else {
                                fontWeight = null;
                            }
                            linkedHashMap.put("content", new C0860p(charSequenceP2, Integer.valueOf(color2), fValueOf, fontWeight, Integer.valueOf(i2), Integer.valueOf((int) r38), 3848));
                        }
                    } else if (charSequenceP2.length() != 0) {
                        if (r38 != 0) {
                            fontWeight = FontWeight.b;
                        } else {
                            fontWeight = null;
                        }
                        linkedHashMap.put("content", new C0860p(charSequenceP2, Integer.valueOf(color2), fValueOf, fontWeight, Integer.valueOf(i2), Integer.valueOf((int) r38), 3848));
                    }
                    if (r38 != 0) {
                        if (r38 != 0) {
                            pair4 = null;
                            color = context.getResources().getColor(R.color.mini_card_text_color, null);
                        } else {
                            pair4 = null;
                            color = context.getResources().getColor(R.color.card_content_text_color, null);
                        }
                        if (r38 != 0) {
                            obj = FontWeight.b;
                        } else {
                            obj = pair4;
                        }
                        linkedHashMap.put("subContent", new C0860p(charSequenceP3, Integer.valueOf(color), fValueOf, obj, Integer.valueOf(i2), Integer.valueOf((int) r38), 3848));
                    } else {
                        if (r38 != 0) {
                            pair4 = null;
                            color = context.getResources().getColor(R.color.mini_card_text_color, null);
                        } else {
                            pair4 = null;
                            color = context.getResources().getColor(R.color.card_content_text_color, null);
                        }
                        if (r38 != 0) {
                            obj = FontWeight.b;
                        } else {
                            obj = pair4;
                        }
                        linkedHashMap.put("subContent", new C0860p(charSequenceP3, Integer.valueOf(color), fValueOf, obj, Integer.valueOf(i2), Integer.valueOf((int) r38), 3848));
                    }
                    if (pairB2 == null) {
                        pairB = pairB2;
                    } else {
                        pairB = pairB2;
                    }
                    if (pairB != null) {
                        Bitmap bitmap = (Bitmap) pairB.c();
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        dataRepo.put("primaryColor", Integer.valueOf(com.heytap.log.core.bean.b.s(bitmap)));
                        Bitmap bitmap2 = (Bitmap) pairB.c();
                        if (r38 != 0) {
                            iIntValue = ((Number) pair3.d()).intValue();
                        } else {
                            iIntValue = numValueOf2.intValue();
                        }
                        int i7 = iIntValue;
                        if (r38 != 0) {
                            iIntValue2 = ((Number) pair3.c()).intValue();
                        } else {
                            iIntValue2 = numValueOf2.intValue();
                        }
                        int i8 = iIntValue2;
                        if (r38 != 0) {
                            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mini_card_large_icon_radius);
                        } else {
                            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.card_template_large_icon_radius);
                        }
                        float f = dimensionPixelSize;
                        if (((Boolean) pairB.d()).booleanValue()) {
                            i4 = -1;
                        } else {
                            i4 = 0;
                        }
                        linkedHashMap.put("pic", new G(bitmap2, null, null, null, null, null, i4, 2, i7, i8, f, null, null, null, null, 30750));
                    }
                    if (pair5 != null) {
                        if (num3 == null) {
                            if (r38 != 0) {
                                numValueOf = Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.mini_card_app_icon_size));
                            } else {
                                numValueOf = Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.call_card_template_app_icon_size));
                            }
                            num3 = numValueOf;
                        }
                        Bitmap bitmap3 = (Bitmap) pair5.c();
                        if (((Boolean) pair5.d()).booleanValue()) {
                            i3 = -1;
                        } else {
                            i3 = 0;
                        }
                        linkedHashMap.put("mark", new G(bitmap3, null, null, null, null, null, i3, 2, num3.intValue(), num3.intValue(), context.getResources().getDimensionPixelSize(R.dimen.card_app_icon_radius), null, null, null, null, 30750));
                    }
                    return new com.oplus.systemui.plugins.shared.data.model.e(null, LACardSectionStyle.c, linkedHashMap, null, null, 25);
                }
            } catch (PackageManager.NameNotFoundException e3) {
                e = e3;
                pair3 = pairJ;
            }
            if (string != null && string.length() != 0) {
                linkedHashMap.put("title", new C0860p(string, Integer.valueOf(color2), fValueOf, null, Integer.valueOf(i5), Integer.valueOf(i6), 3848));
            }
            if (r38 != 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            if (data.getNotification().when == 0 && z6) {
                InterfaceC0206ge interfaceC0206ge2 = f.a;
                Float f2 = fValueOf;
                fValueOf = f2;
                linkedHashMap.put("content", new C0861q(f.n(data.getNotification().when, z7), null, z7, true, false, false, null, Integer.valueOf(color2), f2, null, r38 != 0 ? FontWeight.b : null, 0, null, null, 0, 0, 62066));
            } else if (charSequenceP2.length() != 0) {
                if (r38 != 0) {
                    fontWeight = FontWeight.b;
                } else {
                    fontWeight = null;
                }
                linkedHashMap.put("content", new C0860p(charSequenceP2, Integer.valueOf(color2), fValueOf, fontWeight, Integer.valueOf(i2), Integer.valueOf((int) r38), 3848));
            }
            if ((r38 != 0 || linkedHashMap.get("content") == null) && charSequenceP3.length() != 0) {
                if (r38 != 0) {
                    pair4 = null;
                    color = context.getResources().getColor(R.color.mini_card_text_color, null);
                } else {
                    pair4 = null;
                    color = context.getResources().getColor(R.color.card_content_text_color, null);
                }
                if (r38 != 0) {
                    obj = FontWeight.b;
                } else {
                    obj = pair4;
                }
                linkedHashMap.put("subContent", new C0860p(charSequenceP3, Integer.valueOf(color), fValueOf, obj, Integer.valueOf(i2), Integer.valueOf((int) r38), 3848));
            } else {
                pair4 = null;
            }
            if (pairB2 == null || r38 == 0) {
                pairB = pairB2;
            } else {
                Icon smallIcon = data.getNotification().getSmallIcon();
                pairB = (smallIcon == null || (drawableLoadDrawable = smallIcon.loadDrawable(context)) == null) ? pair4 : com.heytap.log.core.bean.b.b(context, drawableLoadDrawable, context.getResources().getDimensionPixelSize(R.dimen.card_template_app_icon_size));
            }
            if (pairB != null) {
                Bitmap bitmap4 = (Bitmap) pairB.c();
                Intrinsics.checkNotNullParameter(bitmap4, "bitmap");
                dataRepo.put("primaryColor", Integer.valueOf(com.heytap.log.core.bean.b.s(bitmap4)));
                Bitmap bitmap5 = (Bitmap) pairB.c();
                if (r38 != 0) {
                    iIntValue = ((Number) pair3.d()).intValue();
                } else {
                    iIntValue = numValueOf2.intValue();
                }
                int i9 = iIntValue;
                if (r38 != 0) {
                    iIntValue2 = ((Number) pair3.c()).intValue();
                } else {
                    iIntValue2 = numValueOf2.intValue();
                }
                int i10 = iIntValue2;
                if (r38 != 0) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mini_card_large_icon_radius);
                } else {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.card_template_large_icon_radius);
                }
                float f3 = dimensionPixelSize;
                if (((Boolean) pairB.d()).booleanValue()) {
                    i4 = -1;
                } else {
                    i4 = 0;
                }
                linkedHashMap.put("pic", new G(bitmap5, null, null, null, null, null, i4, 2, i9, i10, f3, null, null, null, null, 30750));
            }
            if (pair5 != null) {
                if (num3 == null) {
                    if (r38 != 0) {
                        numValueOf = Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.mini_card_app_icon_size));
                    } else {
                        numValueOf = Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.call_card_template_app_icon_size));
                    }
                    num3 = numValueOf;
                }
                Bitmap bitmap6 = (Bitmap) pair5.c();
                if (((Boolean) pair5.d()).booleanValue()) {
                    i3 = -1;
                } else {
                    i3 = 0;
                }
                linkedHashMap.put("mark", new G(bitmap6, null, null, null, null, null, i3, 2, num3.intValue(), num3.intValue(), context.getResources().getDimensionPixelSize(R.dimen.card_app_icon_radius), null, null, null, null, 30750));
            }
            return new com.oplus.systemui.plugins.shared.data.model.e(null, LACardSectionStyle.c, linkedHashMap, null, null, 25);
        }
        pair3 = pairJ;
        z2 = z4;
        string = charSequenceP;
        r38 = z2;
        if (string != null) {
            linkedHashMap.put("title", new C0860p(string, Integer.valueOf(color2), fValueOf, null, Integer.valueOf(i5), Integer.valueOf(i6), 3848));
        }
        if (r38 != 0) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        if (data.getNotification().when == 0) {
            if (charSequenceP2.length() != 0) {
                if (r38 != 0) {
                    fontWeight = FontWeight.b;
                } else {
                    fontWeight = null;
                }
                linkedHashMap.put("content", new C0860p(charSequenceP2, Integer.valueOf(color2), fValueOf, fontWeight, Integer.valueOf(i2), Integer.valueOf((int) r38), 3848));
            }
        } else if (charSequenceP2.length() != 0) {
            if (r38 != 0) {
                fontWeight = FontWeight.b;
            } else {
                fontWeight = null;
            }
            linkedHashMap.put("content", new C0860p(charSequenceP2, Integer.valueOf(color2), fValueOf, fontWeight, Integer.valueOf(i2), Integer.valueOf((int) r38), 3848));
        }
        if (r38 != 0) {
            if (r38 != 0) {
                pair4 = null;
                color = context.getResources().getColor(R.color.mini_card_text_color, null);
            } else {
                pair4 = null;
                color = context.getResources().getColor(R.color.card_content_text_color, null);
            }
            if (r38 != 0) {
                obj = FontWeight.b;
            } else {
                obj = pair4;
            }
            linkedHashMap.put("subContent", new C0860p(charSequenceP3, Integer.valueOf(color), fValueOf, obj, Integer.valueOf(i2), Integer.valueOf((int) r38), 3848));
        } else {
            if (r38 != 0) {
                pair4 = null;
                color = context.getResources().getColor(R.color.mini_card_text_color, null);
            } else {
                pair4 = null;
                color = context.getResources().getColor(R.color.card_content_text_color, null);
            }
            if (r38 != 0) {
                obj = FontWeight.b;
            } else {
                obj = pair4;
            }
            linkedHashMap.put("subContent", new C0860p(charSequenceP3, Integer.valueOf(color), fValueOf, obj, Integer.valueOf(i2), Integer.valueOf((int) r38), 3848));
        }
        if (pairB2 == null) {
            pairB = pairB2;
        } else {
            pairB = pairB2;
        }
        if (pairB != null) {
            Bitmap bitmap7 = (Bitmap) pairB.c();
            Intrinsics.checkNotNullParameter(bitmap7, "bitmap");
            dataRepo.put("primaryColor", Integer.valueOf(com.heytap.log.core.bean.b.s(bitmap7)));
            Bitmap bitmap8 = (Bitmap) pairB.c();
            if (r38 != 0) {
                iIntValue = ((Number) pair3.d()).intValue();
            } else {
                iIntValue = numValueOf2.intValue();
            }
            int i11 = iIntValue;
            if (r38 != 0) {
                iIntValue2 = ((Number) pair3.c()).intValue();
            } else {
                iIntValue2 = numValueOf2.intValue();
            }
            int i12 = iIntValue2;
            if (r38 != 0) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mini_card_large_icon_radius);
            } else {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.card_template_large_icon_radius);
            }
            float f4 = dimensionPixelSize;
            if (((Boolean) pairB.d()).booleanValue()) {
                i4 = -1;
            } else {
                i4 = 0;
            }
            linkedHashMap.put("pic", new G(bitmap8, null, null, null, null, null, i4, 2, i11, i12, f4, null, null, null, null, 30750));
        }
        if (pair5 != null) {
            if (num3 == null) {
                if (r38 != 0) {
                    numValueOf = Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.mini_card_app_icon_size));
                } else {
                    numValueOf = Integer.valueOf(context.getResources().getDimensionPixelSize(R.dimen.call_card_template_app_icon_size));
                }
                num3 = numValueOf;
            }
            Bitmap bitmap9 = (Bitmap) pair5.c();
            if (((Boolean) pair5.d()).booleanValue()) {
                i3 = -1;
            } else {
                i3 = 0;
            }
            linkedHashMap.put("mark", new G(bitmap9, null, null, null, null, null, i3, 2, num3.intValue(), num3.intValue(), context.getResources().getDimensionPixelSize(R.dimen.card_app_icon_radius), null, null, null, null, 30750));
        }
        return new com.oplus.systemui.plugins.shared.data.model.e(null, LACardSectionStyle.c, linkedHashMap, null, null, 25);
    }

    public static List n(Notification notification, Integer num) {
        RemoteInput[] remoteInputs;
        Intrinsics.checkNotNullParameter(notification, "notification");
        Notification.Action[] actions = notification.actions;
        if (actions != null) {
            Intrinsics.checkNotNullExpressionValue(actions, "actions");
            if (actions.length != 0) {
                ArrayList arrayList = new ArrayList();
                Notification.Action[] actions2 = notification.actions;
                Intrinsics.checkNotNullExpressionValue(actions2, "actions");
                for (Notification.Action action : actions2) {
                    if ((num == null || arrayList.size() < num.intValue()) && !action.isContextual()) {
                        Intrinsics.checkNotNull(action);
                        if (!action.getExtras().getBoolean("key_action_priority", false)) {
                            if (TextUtils.isEmpty(action.title) || action.actionIntent == null || (remoteInputs = action.getRemoteInputs()) == null) {
                                arrayList.add(action);
                                break;
                            }
                            int length = remoteInputs.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    arrayList.add(action);
                                    break;
                                    break;
                                }
                                RemoteInput remoteInput = remoteInputs[i];
                                CharSequence[] choices = remoteInput.getChoices();
                                if (remoteInput.getAllowFreeFormInput() || !(choices == null || choices.length == 0)) {
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                }
                return arrayList;
            }
        }
        return EmptyList.b;
    }

    public static C0858n o(s sVar, Notification.Action action, boolean z, boolean z2, String str, int i) {
        G g;
        sVar.getClass();
        CharSequence charSequence = action.title;
        if (charSequence == null) {
            charSequence = "";
        }
        CharSequence charSequenceP = sVar.p(charSequence);
        Context context = sVar.a;
        Integer numValueOf = Integer.valueOf(context.getResources().getColor(R.color.card_content_title_color, null));
        int color = context.getResources().getColor(R.color.default_btn_background_color);
        Drawable drawableL = z2 ? null : sVar.l(str, action, i);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.capsule_icon_size);
        if (drawableL != null) {
            Bitmap bitmapD = com.heytap.log.strategy.f.d(drawableL, drawableL.getIntrinsicWidth(), drawableL.getIntrinsicHeight());
            Intrinsics.checkNotNullExpressionValue(bitmapD, "buildScaledBitmap(...)");
            g = new G(bitmapD, action.getIcon(), null, null, null, null, 0, 1, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize / 2.0f, null, null, null, null, 30748);
        } else {
            g = null;
        }
        return new C0858n(null, new com.oplus.systemui.plugins.shared.template.component.model.w((com.oplus.systemui.plugins.shared.template.component.model.r) new C0860p(z ? "" : charSequenceP, numValueOf, null, null, 1, 1, 3848), (L) g, (InterfaceC0856l) new C0854j(color), LabelType.g, true, com.oplus.systemui.plugins.common.util.o.g(context, 26), (IconLabelView.IconPosition) null, IconLabelView.Shape.d, (Integer) null, (Pair) null, 0, (Intent) null, action.actionIntent, charSequenceP.toString(), 3200), null, null, null, null, null, null, null, null, 1021);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public com.oplus.systemui.plugins.shared.data.model.c b(StatusBarNotification data, Map dataRepo) {
        Drawable drawable;
        Icon smallIcon;
        G g;
        C0845a c0845a;
        Bundle bundle;
        String string;
        Drawable drawableLoadDrawable;
        Bundle bundle2;
        Bundle bundle3;
        Icon icon;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        Notification notification = data.getNotification();
        Context context = this.a;
        if (notification == null || (bundle3 = notification.extras) == null || (icon = (Icon) bundle3.getParcelable("oplus.substAppIcon", Icon.class)) == null || (drawable = icon.loadDrawable(context)) == null) {
            String packageName = data.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            int userId = data.getUserId();
            Context context2 = this.b;
            try {
                drawable = context2.getPackageManager().getResourcesForApplication(packageName).getDrawable(new com.oplus.wrapper.content.pm.PackageManager(context2.getPackageManager()).getApplicationInfoAsUser(packageName, 0, UserHandle.of(userId)).icon, null);
            } catch (PackageManager.NameNotFoundException e) {
                com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "NotificationStyleDataConverter", "getAppIcon: " + e, 8);
                drawable = null;
            } catch (Resources.NotFoundException e2) {
                com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "NotificationStyleDataConverter", "getDrawable: " + e2, 8);
                drawable = null;
            }
        }
        Notification notification2 = data.getNotification();
        if (notification2 == null || (bundle2 = notification2.extras) == null || (smallIcon = (Icon) bundle2.getParcelable("oplus_small_icon", Icon.class)) == null) {
            Notification notification3 = data.getNotification();
            smallIcon = notification3 != null ? notification3.getSmallIcon() : null;
        }
        if (smallIcon != null && (drawableLoadDrawable = smallIcon.loadDrawable(context)) != null) {
            drawable = drawableLoadDrawable;
        }
        if (drawable != null) {
            Pair pairB = com.heytap.log.core.bean.b.b(context, drawable, context.getResources().getDimensionPixelSize(R.dimen.capsule_bubble_size));
            Bitmap bitmap = (Bitmap) pairB.a();
            Boolean bool = (Boolean) pairB.b();
            boolean zBooleanValue = bool.booleanValue();
            dataRepo.put("oplus.smallIcon", new Pair(bitmap, bool));
            Notification notification4 = data.getNotification();
            if (notification4 == null || (bundle = notification4.extras) == null || (string = bundle.getString("lottieRes")) == null) {
                c0845a = null;
            } else {
                if (StringsKt.isBlank(string)) {
                    string = null;
                }
                if (string != null) {
                    c0845a = new C0845a(string, 1);
                } else {
                    c0845a = null;
                }
            }
            g = new G(bitmap, null, null, null, null, c0845a, zBooleanValue ? -1 : 0, 1, context.getResources().getDimensionPixelSize(R.dimen.capsule_icon_size), context.getResources().getDimensionPixelSize(R.dimen.capsule_icon_size), context.getResources().getDimensionPixelSize(R.dimen.capsule_icon_size) / 2.0f, null, null, null, null, 30750);
        } else {
            g = null;
        }
        com.oplus.systemui.plugins.shared.data.model.d dVar = new com.oplus.systemui.plugins.shared.data.model.d(LACapsuleSectionStyle.c, kotlin.collections.a.I(new Pair("pic", g)));
        LACapsuleSectionStyle lACapsuleSectionStyle = LACapsuleSectionStyle.d;
        Notification notification5 = data.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification5, "getNotification(...)");
        com.oplus.systemui.plugins.shared.data.model.d dVar2 = new com.oplus.systemui.plugins.shared.data.model.d(lACapsuleSectionStyle, kotlin.collections.a.I(new Pair("title", i(notification5))));
        C0854j c0854j = new C0854j(0);
        int color = context.getResources().getColor(R.color.card_default_primary_color, null);
        Object obj = ((LinkedHashMap) dataRepo).get("oplus.smallIcon");
        Pair pair = obj instanceof Pair ? (Pair) obj : null;
        return new com.oplus.systemui.plugins.shared.data.media.parse.b(AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(c0854j, 0, color, pair != null ? (Bitmap) pair.c() : null, kotlin.collections.a.J(new Pair("left", dVar), new Pair("right", dVar2)), null, null, 466)), 1);
    }

    public final C0857m h(StatusBarNotification data, Map dataRepo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        Notification notification = data.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
        List listN = n(notification, 3);
        ArrayList arrayList = new ArrayList();
        int size = listN.size();
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            z2 = z2 || ((Notification.Action) listN.get(i2)).getIcon() == null;
            z = z || TextUtils.isEmpty(((Notification.Action) listN.get(i2)).title);
        }
        boolean z3 = z && !z2;
        boolean z4 = !z && z2;
        int size2 = listN.size();
        while (i < size2) {
            Notification.Action action = (Notification.Action) listN.get(i);
            String packageName = data.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            s sVar = this;
            arrayList.add(o(sVar, action, z3, z4, packageName, data.getUserId()));
            i++;
            this = sVar;
        }
        return new C0857m(arrayList, ButtonListModel$LayoutMode.c, 12);
    }

    public com.oplus.systemui.plugins.shared.template.component.model.r i(Notification notification) {
        Bundle bundle;
        Bundle bundle2;
        String shortCriticalText;
        Intrinsics.checkNotNullParameter(notification, "notification");
        long j = notification.when;
        String str = "";
        if (Build.VERSION.SDK_INT >= 36 && (shortCriticalText = notification.getShortCriticalText()) != null) {
            str = shortCriticalText;
        }
        CharSequence charSequenceM = m(notification);
        boolean z = (j == 0 || (bundle2 = notification.extras) == null || !bundle2.getBoolean("android.showWhen")) ? false : true;
        boolean z2 = (j == 0 || (bundle = notification.extras) == null || !bundle.getBoolean("android.showChronometer")) ? false : true;
        Bundle bundle3 = notification.extras;
        boolean z3 = bundle3 != null && bundle3.getBoolean("android.chronometerCountDown", false);
        int color = this.a.getResources().getColor(R.color.capsule_default_text_color, null);
        Bundle bundle4 = notification.extras;
        if (bundle4 != null) {
            color = bundle4.getInt("oplus.shortCriticalTextColor", color);
        }
        int iM = com.heytap.log.core.bean.b.M(color);
        if (str.length() > 0) {
            return new C0860p(p(str), Integer.valueOf(iM), null, null, 1, 0, 3848);
        }
        if (z2) {
            InterfaceC0206ge interfaceC0206ge = f.a;
            return new C0861q(f.n(j, z3), null, z3, true, false, false, null, Integer.valueOf(iM), null, null, null, 0, null, null, 0, 0, 62066);
        }
        if (!z || j - System.currentTimeMillis() <= 60000) {
            return new C0860p(p(charSequenceM), Integer.valueOf(iM), null, null, 1, 0, 3848);
        }
        InterfaceC0206ge interfaceC0206ge2 = f.a;
        return new C0861q(f.n(j, true), null, true, true, false, true, null, Integer.valueOf(iM), null, null, null, 0, null, null, 0, 0, 62034);
    }

    public final com.oplus.systemui.plugins.shared.data.model.e j(StatusBarNotification data, LinkedHashMap dataRepo) {
        Object next;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        Notification notification = data.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
        Iterator it = n(notification, null).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Notification.Action action = (Notification.Action) next;
            Intrinsics.checkNotNullParameter(action, "action");
            Bundle extras = action.getExtras();
            int i = extras != null ? extras.getInt("oplus_key_action_type", -1) : -1;
            Intrinsics.checkNotNullParameter(action, "action");
            Bundle extras2 = action.getExtras();
            String string = extras2 != null ? extras2.getString("oplus_key_action_config") : null;
            JSONObject jSONObject = string != null ? new JSONObject(string) : null;
            Integer numValueOf = jSONObject != null ? Integer.valueOf(jSONObject.optInt("oplus_lock_mini_state")) : null;
            Icon icon = action.getIcon();
            if (i == 1 && numValueOf != null && numValueOf.intValue() == 1 && icon != null) {
                break;
            }
        }
        Notification.Action action2 = (Notification.Action) next;
        if (action2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String packageName = data.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        arrayList.add(o(this, action2, true, false, packageName, data.getUserId()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("buttonList", new C0857m(arrayList, null, 14));
        return new com.oplus.systemui.plugins.shared.data.model.e(LayoutAlign.c, LACardSectionStyle.f, linkedHashMap, null, null, 24);
    }

    public final Drawable l(String pkg, Notification.Action action, int i) {
        Object objA;
        Context context = this.b;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            Icon icon = action.getIcon();
            if (icon == null) {
                objA = null;
            } else if (icon.getType() != 2) {
                objA = icon.loadDrawable(this.a);
            } else {
                Resources resourcesForApplication = new com.oplus.wrapper.content.Context(context).createPackageContextAsUser(context.getPackageName(), 4, UserHandle.of(i)).getPackageManager().getResourcesForApplication(pkg);
                int resId = icon.getResId();
                ThreadLocal threadLocal = Tj.a;
                objA = Pj.a(resourcesForApplication, resId, null);
            }
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "NotificationStyleDataConverter", "getAppCustomIcon: " + thA + ", pkg=" + pkg, 8);
        }
        return (Drawable) (objA instanceof Result.Failure ? null : objA);
    }

    public CharSequence m(Notification notification) {
        String str;
        CharSequence charSequence;
        String shortCriticalText;
        Intrinsics.checkNotNullParameter(notification, "notification");
        CharSequence charSequence2 = "";
        if (Build.VERSION.SDK_INT < 36 || (shortCriticalText = notification.getShortCriticalText()) == null) {
            str = shortCriticalText;
            str = "";
        }
        str = shortCriticalText;
        int length = str.length();
        CharSequence charSequence3 = str;
        if (length == 0) {
            Bundle bundle = notification.extras;
            if (bundle != null && (charSequence = bundle.getCharSequence("android.title")) != null) {
                charSequence2 = charSequence;
            }
            charSequence3 = charSequence2;
        }
        return p(charSequence3);
    }

    public final CharSequence p(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return charSequence == null ? "" : charSequence;
        }
        InterfaceC0206ge interfaceC0206ge = f.a;
        return f.a(this.b, this.a, charSequence);
    }
}
