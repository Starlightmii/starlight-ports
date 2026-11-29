package com.oplus.systemui.plugins.shared.data.parse;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Rc;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.data.model.LayoutAlign;
import com.oplus.systemui.plugins.shared.template.component.model.ButtonListModel$LayoutMode;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.systemui.plugins.shared.template.component.model.C0857m;
import com.oplus.systemui.plugins.shared.template.component.model.C0858n;
import com.oplus.systemui.plugins.shared.template.component.model.C0860p;
import com.oplus.systemui.plugins.shared.template.component.model.G;
import com.oplus.systemui.plugins.shared.template.component.model.I;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0856l;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.model.LabelType;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import com.oplus.wrapper.content.pm.PackageManager;
import com.oplus.wrapper.os.UserHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c extends s {
    public final Context c;
    public final Context d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, Context hostContext) {
        super(context, hostContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.c = context;
        this.d = hostContext;
    }

    public static G q(String str, final Drawable drawable, final int i, final float f, final Integer num, String str2, final Icon icon, final Icon icon2) {
        if (drawable == null) {
            return null;
        }
        if (str2 == null && icon == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("call_btn|");
        sb.append(i);
        sb.append('|');
        sb.append(f);
        sb.append('|');
        sb.append(num == null ? "null" : num);
        sb.append('|');
        sb.append(drawable.getAlpha());
        sb.append("|1|");
        if (str2 == null) {
            str2 = "icon";
        }
        sb.append(str2);
        final I i2 = new I(icon, sb.toString());
        InterfaceC0206ge interfaceC0206ge = f.a;
        L lK = f.k(str, i2, new Function0() { // from class: com.oplus.systemui.plugins.shared.data.parse.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Drawable drawable2 = drawable;
                Drawable drawableMutate = drawable2.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                Integer num2 = num;
                if (num2 != null) {
                    drawableMutate.setTint(num2.intValue());
                    drawableMutate.setTintBlendMode(BlendMode.SRC_IN);
                }
                int i3 = i;
                Bitmap bitmapD = com.heytap.log.strategy.f.d(drawableMutate, i3, i3);
                if (bitmapD == null) {
                    return null;
                }
                Icon icon3 = icon2;
                Icon icon4 = icon;
                if (icon3 != null) {
                    icon4 = icon3;
                }
                return new G(bitmapD, icon4, (icon3 == null && icon4 == null) ? drawable2 : null, null, num2, null, 0, 1, i3, i3, f, null, null, null, i2, 14408);
            }
        });
        if (lK instanceof G) {
            return (G) lK;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:168:0x040a  */
    /* JADX WARN: Code duplicated, block: B:180:0x043c  */
    /* JADX WARN: Code duplicated, block: B:181:0x0445  */
    /* JADX WARN: Code duplicated, block: B:184:0x044c  */
    /* JADX WARN: Code duplicated, block: B:186:0x045a  */
    /* JADX WARN: Code duplicated, block: B:189:0x0469  */
    /* JADX WARN: Code duplicated, block: B:190:0x046d  */
    /* JADX WARN: Code duplicated, block: B:192:0x047b  */
    /* JADX WARN: Code duplicated, block: B:193:0x047e  */
    /* JADX WARN: Code duplicated, block: B:198:0x0493  */
    /* JADX WARN: Code duplicated, block: B:202:0x049c  */
    /* JADX WARN: Code duplicated, block: B:205:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:208:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:268:0x040d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x016f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0228  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2, types: [com.oplus.systemui.plugins.shared.template.component.model.L] */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r36v0 */
    /* JADX WARN: Type inference failed for: r36v1, types: [android.app.PendingIntent] */
    /* JADX WARN: Type inference failed for: r36v2 */
    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c c(StatusBarNotification data, LinkedHashMap dataRepo) {
        boolean z;
        int i;
        com.oplus.systemui.plugins.shared.template.component.model.r rVar;
        Bundle bundle;
        boolean z2;
        Notification.Action action;
        boolean z3;
        boolean zIsEmpty;
        boolean z4;
        boolean z5;
        C0858n c0858nT;
        c cVar;
        C0858n c0858nS;
        C0858n c0858nT2;
        C0858n c0858nS2;
        InterfaceC0856l c0854j;
        ArrayList arrayList;
        boolean z6;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Pair pair;
        String str;
        int i2;
        C0858n c0858nU;
        boolean z7;
        boolean z8;
        String str2;
        String str3;
        C0858n c0858nT3;
        boolean z9;
        boolean z10;
        int i3;
        String str4;
        Object next;
        String str5;
        RemoteInput[] remoteInputs;
        Bundle bundle2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        Notification notification = data.getNotification();
        boolean z11 = (notification == null || (bundle2 = notification.extras) == null || !bundle2.getBoolean("android.colorized")) ? false : true;
        Notification notification2 = data.getNotification();
        int i4 = notification2 != null ? notification2.color : 0;
        Notification notification3 = data.getNotification();
        String key = data.getKey();
        Intrinsics.checkNotNull(notification3);
        int i5 = 3;
        List listN = s.n(notification3, 3);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Intrinsics.checkNotNullParameter(notification3, "notification");
        Bundle bundle3 = notification3.extras;
        int i6 = bundle3 != null ? bundle3.getInt("android.callType", 0) : 0;
        if (i6 == 1) {
            z = z11;
            i = i4;
            rVar = null;
            Intrinsics.checkNotNullParameter(notification3, "notification");
            bundle = notification3.extras;
            if (bundle != null) {
                z2 = bundle.getBoolean("android.callIsVideo", false);
            } else {
                z2 = false;
            }
            if (listN.isEmpty()) {
                Intrinsics.checkNotNull(key);
                c0858nT2 = t(notification3, key, true, false, false);
                if (c0858nT2 != null) {
                    arrayList4.add(c0858nT2);
                }
                c0858nS2 = s(notification3, key, true, false, z2, false);
                if (c0858nS2 != null) {
                    arrayList4.add(c0858nS2);
                }
                cVar = this;
            } else {
                action = (Notification.Action) listN.get(0);
                if (action.getIcon() == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zIsEmpty = TextUtils.isEmpty(((Notification.Action) listN.get(0)).title);
                if (zIsEmpty || z3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (zIsEmpty && z3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Intrinsics.checkNotNull(key);
                c0858nT = t(notification3, key, z4, z5, false);
                if (c0858nT != null) {
                    arrayList5.add(c0858nT);
                }
                boolean z12 = z4;
                boolean z13 = z5;
                String packageName = data.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                arrayList5.add(u(action, z12, z13, packageName, data.getUserId(), key));
                cVar = this;
                c0858nS = cVar.s(notification3, key, z12, z13, z2, false);
                if (c0858nS != null) {
                    arrayList5.add(c0858nS);
                }
            }
        } else {
            if (i6 == 2) {
                Notification.Action[] actions = notification3.actions;
                Intrinsics.checkNotNullExpressionValue(actions, "actions");
                ArrayList arrayList6 = new ArrayList();
                int length = actions.length;
                int i7 = 0;
                while (i7 < length) {
                    Notification.Action action2 = actions[i7];
                    if (!action2.isContextual()) {
                        Intrinsics.checkNotNull(action2);
                        if (TextUtils.isEmpty(action2.title) || action2.actionIntent == null || (remoteInputs = action2.getRemoteInputs()) == null) {
                            str5 = key;
                        } else {
                            str5 = key;
                            int length2 = remoteInputs.length;
                            int i8 = 0;
                            while (true) {
                                if (i8 < length2) {
                                    RemoteInput remoteInput = remoteInputs[i8];
                                    int i9 = i8;
                                    CharSequence[] choices = remoteInput.getChoices();
                                    if (remoteInput.getAllowFreeFormInput() || !(choices == null || choices.length == 0)) {
                                        break;
                                    }
                                    i8 = i9 + 1;
                                }
                            }
                        }
                        arrayList6.add(action2);
                        break;
                    } else {
                        str5 = key;
                    }
                    i7++;
                    key = str5;
                    i5 = 3;
                }
                String str6 = key;
                List listO0 = L6.o0(arrayList6, i5);
                int[] intArray = notification3.extras.getIntArray("oplus.actionsIndex");
                if (intArray != null) {
                    Intrinsics.checkNotNullParameter(intArray, "<this>");
                    arrayList = new ArrayList(intArray.length);
                    for (int i10 : intArray) {
                        arrayList.add(Integer.valueOf(i10));
                    }
                } else {
                    arrayList = null;
                }
                com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CallStyleDataConverter", "oplus action order: actionIndexList=" + arrayList + ", actionList.size=" + listO0.size());
                if (arrayList == null || arrayList.size() != listO0.size() || arrayList.size() > 3 || arrayList.isEmpty()) {
                    z6 = false;
                } else {
                    Integer num = (Integer) L6.j0(arrayList);
                    int size = listO0.size() - 1;
                    if (num != null && num.intValue() == size) {
                        Intrinsics.checkNotNullParameter(arrayList, "<this>");
                        Intrinsics.checkNotNullParameter(arrayList, "<this>");
                        if (L6.r0(new LinkedHashSet(arrayList)).size() == arrayList.size()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    } else {
                        z6 = false;
                    }
                }
                if (z6) {
                    Intrinsics.checkNotNullParameter(listO0, "<this>");
                    List listN0 = L6.n0(new Rc(0, listO0.size() - 1, 1), new com.heytap.log.uploader.b(18, arrayList));
                    ArrayList arrayList7 = new ArrayList(I6.W(listN0));
                    Iterator it = listN0.iterator();
                    while (it.hasNext()) {
                        arrayList7.add((Notification.Action) listO0.get(((Number) it.next()).intValue()));
                    }
                    listO0 = arrayList7;
                }
                Pair pair2 = new Pair(listO0, Boolean.valueOf(z6));
                List<Notification.Action> list = (List) pair2.a();
                boolean zBooleanValue = ((Boolean) pair2.b()).booleanValue();
                if (list.size() == 1) {
                    Intrinsics.checkNotNull(str6);
                    C0858n c0858nT4 = t(notification3, str6, true, false, false);
                    if (c0858nT4 != null) {
                        arrayList4.add(c0858nT4);
                    }
                } else {
                    String str7 = str6;
                    if (list.size() == 2) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            Iterator it3 = it2;
                            if (!((Notification.Action) next).getExtras().getBoolean("key_action_priority", false)) {
                                break;
                            }
                            it2 = it3;
                        }
                        Notification.Action action3 = (Notification.Action) next;
                        if ((action3 != null ? action3.getIcon() : null) != null) {
                            arrayList2 = arrayList4;
                        } else {
                            arrayList2 = arrayList5;
                        }
                    } else {
                        arrayList2 = arrayList5;
                    }
                    String packageName2 = data.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
                    int userId = data.getUserId();
                    Intrinsics.checkNotNull(str7);
                    int size2 = list.size();
                    ArrayList arrayList8 = arrayList2;
                    if (size2 == 2) {
                        zBooleanValue = zBooleanValue;
                        arrayList3 = arrayList8;
                        int i11 = userId;
                        z = z11;
                        i = i4;
                        rVar = null;
                        String str8 = packageName2;
                        C0858n c0858nT5 = t(notification3, str7, true, false, false);
                        ArrayList arrayList9 = new ArrayList();
                        for (Notification.Action action4 : list) {
                            if (action4.getExtras().getBoolean("key_action_priority", false)) {
                                str = str8;
                                c0858nU = c0858nT5;
                                i2 = i11;
                            } else {
                                if (action4.getIcon() != null) {
                                    str = str8;
                                    String str9 = str7;
                                    i2 = i11;
                                    c0858nU = u(action4, true, false, str, i2, str9);
                                    str7 = str9;
                                } else {
                                    str = str8;
                                    i2 = i11;
                                    String str10 = str7;
                                    c0858nU = u(action4, false, !TextUtils.isEmpty(action4.title), str, i2, str10);
                                    str7 = str10;
                                }
                                if (c0858nU != null) {
                                    arrayList9.add(c0858nU);
                                }
                                str8 = str;
                                i11 = i2;
                            }
                            if (c0858nU != null) {
                                arrayList9.add(c0858nU);
                            }
                            str8 = str;
                            i11 = i2;
                        }
                        pair = new Pair(arrayList9, c0858nT5);
                    } else if (size2 != 3) {
                        pair = new Pair(null, null);
                        zBooleanValue = zBooleanValue;
                        arrayList3 = arrayList8;
                        rVar = null;
                        z = z11;
                        i = i4;
                    } else {
                        ArrayList arrayList10 = new ArrayList();
                        ArrayList arrayList11 = new ArrayList();
                        for (Object obj : list) {
                            Notification notification4 = notification3;
                            String str11 = str7;
                            String str12 = packageName2;
                            if (((Notification.Action) obj).getExtras().getBoolean("key_action_priority", false)) {
                                arrayList10.add(obj);
                            } else {
                                arrayList11.add(obj);
                            }
                            notification3 = notification4;
                            packageName2 = str12;
                            str7 = str11;
                        }
                        Notification notification5 = notification3;
                        String str13 = str7;
                        String str14 = packageName2;
                        Pair pair3 = new Pair(arrayList10, arrayList11);
                        List list2 = (List) pair3.a();
                        List list3 = (List) pair3.b();
                        if (list3 != null && list3.isEmpty()) {
                            z7 = false;
                            break;
                        }
                        Iterator it4 = list3.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                z7 = false;
                                break;
                            }
                            if (((Notification.Action) it4.next()).getIcon() == null) {
                                z7 = true;
                                break;
                            }
                        }
                        if (list3 != null && list3.isEmpty()) {
                            z8 = false;
                            break;
                        }
                        Iterator it5 = list3.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                z8 = false;
                                break;
                            }
                            if (TextUtils.isEmpty(((Notification.Action) it5.next()).title)) {
                                z8 = true;
                                break;
                            }
                        }
                        boolean z14 = z8 && !z7;
                        boolean z15 = !z8 && z7;
                        if (((Notification.Action) L6.c0(list2)) != null) {
                            arrayList3 = arrayList8;
                            str2 = str13;
                            rVar = null;
                            str3 = "key_action_priority";
                            c0858nT3 = t(notification5, str2, true, false, false);
                        } else {
                            arrayList3 = arrayList8;
                            str2 = str13;
                            rVar = null;
                            str3 = "key_action_priority";
                            c0858nT3 = null;
                        }
                        ArrayList arrayList12 = new ArrayList();
                        for (Notification.Action action5 : list) {
                            if (action5.getExtras().getBoolean(str3, false)) {
                                i3 = userId;
                                z9 = z15;
                                z10 = z14;
                                str4 = str14;
                            } else {
                                int i12 = userId;
                                String str15 = str2;
                                boolean z16 = z14;
                                z9 = z15;
                                String str16 = str14;
                                C0858n c0858nU2 = u(action5, z16, z9, str16, i12, str15);
                                z10 = z16;
                                i3 = i12;
                                str2 = str15;
                                str4 = str16;
                                c0858nT3 = c0858nU2;
                            }
                            if (c0858nT3 != null) {
                                arrayList12.add(c0858nT3);
                            }
                            c0858nT3 = c0858nT3;
                            arrayList12 = arrayList12;
                            z11 = z11;
                            i4 = i4;
                            str14 = str4;
                            z14 = z10;
                            userId = i3;
                            z15 = z9;
                        }
                        z = z11;
                        i = i4;
                        pair = new Pair(arrayList12, c0858nT3);
                    }
                    List list4 = (List) pair.a();
                    C0858n c0858n = (C0858n) pair.b();
                    if (list4 != null) {
                        arrayList3.addAll(list4);
                    }
                    if (!zBooleanValue && c0858n != null) {
                        arrayList3.remove(c0858n);
                        arrayList3.add(c0858n);
                    }
                    cVar = this;
                }
            } else if (i6 == 3) {
                z = z11;
                i = i4;
                rVar = null;
                Intrinsics.checkNotNullParameter(notification3, "notification");
                bundle = notification3.extras;
                if (bundle != null) {
                    z2 = bundle.getBoolean("android.callIsVideo", false);
                } else {
                    z2 = false;
                }
                if (listN.isEmpty()) {
                    Intrinsics.checkNotNull(key);
                    c0858nT2 = t(notification3, key, true, false, false);
                    if (c0858nT2 != null) {
                        arrayList4.add(c0858nT2);
                    }
                    c0858nS2 = s(notification3, key, true, false, z2, false);
                    if (c0858nS2 != null) {
                        arrayList4.add(c0858nS2);
                    }
                    cVar = this;
                } else {
                    action = (Notification.Action) listN.get(0);
                    if (action.getIcon() == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zIsEmpty = TextUtils.isEmpty(((Notification.Action) listN.get(0)).title);
                    if (zIsEmpty) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    if (zIsEmpty) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    Intrinsics.checkNotNull(key);
                    c0858nT = t(notification3, key, z4, z5, false);
                    if (c0858nT != null) {
                        arrayList5.add(c0858nT);
                    }
                    boolean z17 = z4;
                    boolean z18 = z5;
                    String packageName3 = data.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName3, "getPackageName(...)");
                    arrayList5.add(u(action, z17, z18, packageName3, data.getUserId(), key));
                    cVar = this;
                    c0858nS = cVar.s(notification3, key, z17, z18, z2, false);
                    if (c0858nS != null) {
                        arrayList5.add(c0858nS);
                    }
                }
            }
            cVar = this;
            z = z11;
            i = i4;
            rVar = null;
        }
        Pair pair4 = new Pair(arrayList4, arrayList5);
        List list5 = (List) pair4.a();
        List list6 = (List) pair4.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(UTraceSQLiteHelperKt.COL_INFO, cVar.r(data, dataRepo, false));
        if (!list5.isEmpty()) {
            linkedHashMap.put("assist", new com.oplus.systemui.plugins.shared.data.model.e(LayoutAlign.c, LACardSectionStyle.f, kotlin.collections.a.K(new Pair("buttonList", new C0857m(list5, ButtonListModel$LayoutMode.b, 12))), null, null, 24));
        } else if (!list6.isEmpty()) {
            ArrayList arrayList13 = new ArrayList();
            Iterator it6 = list6.iterator();
            while (it6.hasNext()) {
                com.oplus.systemui.plugins.shared.template.component.model.w wVar = ((C0858n) it6.next()).b;
                com.oplus.systemui.plugins.shared.template.component.model.r rVar2 = wVar != null ? wVar.a : rVar;
                ?? r25 = wVar != null ? wVar.b : rVar;
                if (wVar == null || (c0854j = wVar.c) == null) {
                    c0854j = new C0854j(0);
                }
                arrayList13.add(new C0858n(null, new com.oplus.systemui.plugins.shared.template.component.model.w(rVar2, (L) r25, c0854j, LabelType.d, true, com.oplus.systemui.plugins.common.util.o.g(cVar.c, 26), (IconLabelView.IconPosition) null, IconLabelView.Shape.d, (Integer) null, (Pair) null, 0, (Intent) null, (PendingIntent) (wVar != null ? wVar.n : rVar), (String) null, 23688), null, null, null, null, null, null, null, null, 1021));
            }
            linkedHashMap.put("extension", new com.oplus.systemui.plugins.shared.data.model.e(LayoutAlign.c, LACardSectionStyle.f, kotlin.collections.a.K(new Pair("buttonList", new C0857m(arrayList13, ButtonListModel$LayoutMode.c, 12))), null, null, 24));
        }
        com.oplus.systemui.plugins.common.util.o.t("Template", "CallStyleDataConverter", "createButtons, required:" + list5 + ", optional:" + list6);
        return new com.oplus.systemui.plugins.shared.data.media.parse.c(z, i, cVar, linkedHashMap);
    }

    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c e(StatusBarNotification data, LinkedHashMap dataRepo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    /* JADX WARN: Code duplicated, block: B:16:0x006b  */
    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c f(StatusBarNotification data, LinkedHashMap dataRepo) {
        C0858n c0858nS;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(UTraceSQLiteHelperKt.COL_INFO, r(data, dataRepo, true));
        ArrayList arrayList = new ArrayList();
        Notification notification = data.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
        Intrinsics.checkNotNullParameter(notification, "notification");
        Bundle bundle = notification.extras;
        int i = bundle != null ? bundle.getInt("android.callType", 0) : 0;
        if (i == 1) {
            Notification notification2 = data.getNotification();
            Intrinsics.checkNotNullExpressionValue(notification2, "getNotification(...)");
            Intrinsics.checkNotNullParameter(notification2, "notification");
            Bundle bundle2 = notification2.extras;
            boolean z = bundle2 != null ? bundle2.getBoolean("android.callIsVideo", false) : false;
            Notification notification3 = data.getNotification();
            Intrinsics.checkNotNullExpressionValue(notification3, "getNotification(...)");
            String key = data.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            c0858nS = s(notification3, key, true, false, z, true);
        } else if (i == 2) {
            Notification notification4 = data.getNotification();
            Intrinsics.checkNotNullExpressionValue(notification4, "getNotification(...)");
            String key2 = data.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
            c0858nS = t(notification4, key2, true, false, true);
        } else if (i != 3) {
            c0858nS = null;
        } else {
            Notification notification5 = data.getNotification();
            Intrinsics.checkNotNullExpressionValue(notification5, "getNotification(...)");
            Intrinsics.checkNotNullParameter(notification5, "notification");
            Bundle bundle3 = notification5.extras;
            if (bundle3 != null) {
            }
            Notification notification6 = data.getNotification();
            Intrinsics.checkNotNullExpressionValue(notification6, "getNotification(...)");
            String key3 = data.getKey();
            Intrinsics.checkNotNullExpressionValue(key3, "getKey(...)");
            c0858nS = s(notification6, key3, true, false, z, true);
        }
        if (c0858nS != null) {
            arrayList.add(c0858nS);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("buttonList", new C0857m(arrayList, null, 14));
        }
        return new com.oplus.systemui.plugins.shared.data.media.parse.e(dataRepo, linkedHashMap, 2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    @Override // com.oplus.systemui.plugins.shared.data.parse.s
    public final CharSequence m(Notification notification) {
        String str;
        Bundle bundle;
        CharSequence string;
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
            Intrinsics.checkNotNullParameter(notification, "notification");
            Bundle bundle2 = notification.extras;
            int i = bundle2 != null ? bundle2.getInt("android.callType", 0) : 0;
            Context context = this.c;
            if (i == 1) {
                Intrinsics.checkNotNullParameter(notification, "notification");
                bundle = notification.extras;
                if (bundle != null ? bundle.getBoolean("android.callIsVideo", false) : false) {
                    string = context.getResources().getString(R.string.capsule_video_call_text);
                } else {
                    string = context.getResources().getString(R.string.capsule_incoming_call_text);
                }
            } else if (i == 2) {
                string = context.getResources().getString(R.string.capsule_outgoing_call_text);
            } else if (i != 3) {
                string = "";
            } else {
                Intrinsics.checkNotNullParameter(notification, "notification");
                bundle = notification.extras;
                if (bundle != null ? bundle.getBoolean("android.callIsVideo", false) : false) {
                    string = context.getResources().getString(R.string.capsule_video_call_text);
                } else {
                    string = context.getResources().getString(R.string.capsule_incoming_call_text);
                }
            }
            if (string != null) {
                charSequence2 = string;
            } else {
                Bundle bundle3 = notification.extras;
                if (bundle3 != null && (charSequence = bundle3.getCharSequence("android.title")) != null) {
                    charSequence2 = charSequence;
                }
            }
            charSequence3 = charSequence2;
        }
        return p(charSequence3);
    }

    public final com.oplus.systemui.plugins.shared.data.model.e r(StatusBarNotification statusBarNotification, LinkedHashMap linkedHashMap, boolean z) {
        Icon largeIcon;
        Object objA;
        Drawable drawable;
        Icon icon;
        Person person;
        InterfaceC0206ge interfaceC0206ge = f.a;
        Context context = this.c;
        Pair pairJ = f.j(context, statusBarNotification);
        int iMax = z ? Math.max(((Number) pairJ.c()).intValue(), ((Number) pairJ.d()).intValue()) : context.getResources().getDimensionPixelSize(R.dimen.call_card_template_large_icon_size);
        int dimensionPixelSize = z ? context.getResources().getDimensionPixelSize(R.dimen.mini_card_app_icon_size) : context.getResources().getDimensionPixelSize(R.dimen.call_card_template_app_icon_size);
        Notification notification = statusBarNotification.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
        Bundle bundle = notification.extras;
        if ((bundle == null || (person = (Person) bundle.getParcelable("android.callPerson", Person.class)) == null || (largeIcon = person.getIcon()) == null) && (largeIcon = notification.getLargeIcon()) == null) {
            largeIcon = Icon.createWithResource(context, R.drawable.ic_call_default_person);
            Intrinsics.checkNotNullExpressionValue(largeIcon, "createWithResource(...)");
        }
        Drawable drawableLoadDrawable = largeIcon.loadDrawable(context);
        Pair pair = drawableLoadDrawable != null ? new Pair(com.heytap.log.strategy.f.d(drawableLoadDrawable, iMax, iMax), Boolean.FALSE) : null;
        Notification notification2 = statusBarNotification.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification2, "getNotification(...)");
        String packageName = statusBarNotification.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        int userId = statusBarNotification.getUserId();
        Context context2 = this.d;
        try {
            Bundle bundle2 = notification2.extras;
            if (bundle2 == null || (icon = (Icon) bundle2.getParcelable("oplus.substAppIcon")) == null || (drawable = icon.loadDrawable(context)) == null) {
                ApplicationInfo applicationInfoAsUser = new PackageManager(context2.getPackageManager()).getApplicationInfoAsUser(packageName, 0, UserHandle.of(userId));
                drawable = applicationInfoAsUser != null ? context2.getPackageManager().getResourcesForApplication(packageName).getDrawable(applicationInfoAsUser.icon) : null;
            }
            objA = drawable != null ? com.heytap.log.core.bean.b.b(context, drawable, dimensionPixelSize) : null;
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            com.oplus.systemui.plugins.common.util.o.B("Template", "CallStyleDataConverter", "getAppIconDrawable failure " + thA, 8);
        }
        return s.k(this, statusBarNotification, linkedHashMap, z, null, null, pair, Integer.valueOf(iMax), (Pair) (objA instanceof Result.Failure ? null : objA), Integer.valueOf(dimensionPixelSize), new com.oplus.systemui.plugins.shared.data.model.a(10), 56);
    }

    public final C0858n s(Notification notification, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        PendingIntent pendingIntent;
        C0860p c0860p;
        Pair pair = z3 ? new Pair(Integer.valueOf(R.string.call_notification_answer_video_action_text), Integer.valueOf(R.drawable.call_answer_video)) : new Pair(Integer.valueOf(R.string.call_notification_answer_action_text), Integer.valueOf(R.drawable.call_answer));
        Context context = this.c;
        int color = context.getResources().getColor(R.color.call_answer_color);
        int dimensionPixelSize = z4 ? context.getResources().getDimensionPixelSize(R.dimen.mini_card_butten_size) : context.getResources().getDimensionPixelSize(R.dimen.circle_button_size);
        int dimensionPixelSize2 = z4 ? context.getResources().getDimensionPixelSize(R.dimen.button_mini_icon_size) : context.getResources().getDimensionPixelSize(R.dimen.circle_button_icon_size);
        Bundle bundle = notification.extras;
        G gQ = null;
        if (bundle == null || (pendingIntent = (PendingIntent) bundle.getParcelable("android.answerIntent", PendingIntent.class)) == null) {
            return null;
        }
        if (z) {
            c0860p = null;
        } else {
            String string = context.getResources().getString(((Number) pair.c()).intValue());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c0860p = new C0860p(string, Integer.valueOf(context.getResources().getColor(R.color.button_default_text_color)), null, null, 1, null, 4060);
        }
        if (!z2) {
            gQ = q(str, context.getResources().getDrawable(((Number) pair.d()).intValue(), null), dimensionPixelSize2, 3.0f, null, "host/" + pair.d(), null, null);
        }
        return new C0858n(null, new com.oplus.systemui.plugins.shared.template.component.model.w((com.oplus.systemui.plugins.shared.template.component.model.r) c0860p, (L) gQ, (InterfaceC0856l) new C0854j(color), LabelType.c, true, 0.0f, (IconLabelView.IconPosition) null, IconLabelView.Shape.c, Integer.valueOf(dimensionPixelSize), (Pair) null, 0, (Intent) null, pendingIntent, (String) null, 23752), null, null, null, null, null, null, null, null, 1021);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0078  */
    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f9 A[RETURN] */
    public final C0858n t(Notification notification, String str, boolean z, boolean z2, boolean z3) {
        String str2;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        String string;
        int color;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        C0860p c0860p;
        Bundle bundle = notification.extras;
        Context context = this.c;
        if (bundle == null || (pendingIntent2 = (PendingIntent) bundle.getParcelable("android.declineIntent", PendingIntent.class)) == null) {
            Bundle bundle2 = notification.extras;
            if (bundle2 == null || (pendingIntent2 = (PendingIntent) bundle2.getParcelable("android.hangUpIntent", PendingIntent.class)) == null) {
                str2 = "";
                pendingIntent = null;
            } else {
                string = context.getResources().getString(R.string.call_notification_hang_up_action_text);
            }
            color = context.getResources().getColor(R.color.call_hangup_color);
            if (z3) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mini_card_butten_size);
            } else {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.circle_button_size);
            }
            if (z3) {
                dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.button_mini_icon_size);
            } else {
                dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.circle_button_icon_size);
            }
            if (pendingIntent != null) {
                return null;
            }
            if (z) {
                c0860p = null;
            } else {
                c0860p = new C0860p(str2, Integer.valueOf(context.getResources().getColor(R.color.button_default_text_color)), null, null, 1, null, 4060);
            }
            return new C0858n(null, new com.oplus.systemui.plugins.shared.template.component.model.w((com.oplus.systemui.plugins.shared.template.component.model.r) c0860p, (L) (z2 ? null : q(str, context.getResources().getDrawable(R.drawable.call_hangup, null), dimensionPixelSize2, 3.0f, null, "host/2131231217", null, null)), (InterfaceC0856l) new C0854j(color), LabelType.c, true, 0.0f, (IconLabelView.IconPosition) null, IconLabelView.Shape.c, Integer.valueOf(dimensionPixelSize), (Pair) null, 0, (Intent) null, pendingIntent, (String) null, 23752), null, null, null, null, null, null, null, null, 1021);
        }
        string = context.getResources().getString(R.string.call_notification_decline_action_text);
        str2 = string;
        pendingIntent = pendingIntent2;
        color = context.getResources().getColor(R.color.call_hangup_color);
        if (z3) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mini_card_butten_size);
        } else {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.circle_button_size);
        }
        if (z3) {
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.button_mini_icon_size);
        } else {
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.circle_button_icon_size);
        }
        if (pendingIntent != null) {
            return null;
        }
        if (z) {
            c0860p = null;
        } else {
            c0860p = new C0860p(str2, Integer.valueOf(context.getResources().getColor(R.color.button_default_text_color)), null, null, 1, null, 4060);
        }
        return new C0858n(null, new com.oplus.systemui.plugins.shared.template.component.model.w((com.oplus.systemui.plugins.shared.template.component.model.r) c0860p, (L) (z2 ? null : q(str, context.getResources().getDrawable(R.drawable.call_hangup, null), dimensionPixelSize2, 3.0f, null, "host/2131231217", null, null)), (InterfaceC0856l) new C0854j(color), LabelType.c, true, 0.0f, (IconLabelView.IconPosition) null, IconLabelView.Shape.c, Integer.valueOf(dimensionPixelSize), (Pair) null, 0, (Intent) null, pendingIntent, (String) null, 23752), null, null, null, null, null, null, null, null, 1021);
    }

    /* JADX WARN: Failed to calculate best type for var: r34v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r34v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r34v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r34v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r34v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v4 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public final com.oplus.systemui.plugins.shared.template.component.model.C0858n u(android.app.Notification.Action r35, boolean r36, boolean r37, java.lang.String r38, int r39, java.lang.String r40) {
        /*
            Method dump skipped, instruction units count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.shared.data.parse.c.u(android.app.Notification$Action, boolean, boolean, java.lang.String, int, java.lang.String):com.oplus.systemui.plugins.shared.template.component.model.n");
    }
}
