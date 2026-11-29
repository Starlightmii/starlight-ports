package com.oplus.systemui.plugins.shared.template.component.module;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.AbstractC0743zl;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Oc;
import com.oplus.systemui.plugins.r8.Qc;
import com.oplus.systemui.plugins.shared.template.component.model.ButtonListModel$LayoutMode;
import com.oplus.systemui.plugins.shared.template.component.model.ButtonState;
import com.oplus.systemui.plugins.shared.template.component.model.C0857m;
import com.oplus.systemui.plugins.shared.template.component.model.C0858n;
import com.oplus.systemui.plugins.shared.template.component.model.K;
import com.oplus.systemui.plugins.shared.template.component.view.ButtonListView;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractC0863a {
    public final Context c;
    public final com.oplus.systemui.plugins.shared.template.action.a d;
    public final ButtonListView e;
    public final int f;
    public final String g;
    public final com.oplus.systemui.plugins.shared.template.page.entity.t h;
    public final ArrayList i;
    public List j;
    public Set k;
    public boolean l;
    public C0857m m;
    public final Animation n;
    public final Animation o;
    public final Class p;

    public c(Context context, com.oplus.systemui.plugins.shared.template.action.a aVar, ButtonListView buttonListView, int i, String name, com.oplus.systemui.plugins.shared.template.page.entity.t tVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buttonListView, "buttonListView");
        Intrinsics.checkNotNullParameter(name, "name");
        this.c = context;
        this.d = aVar;
        this.e = buttonListView;
        this.f = i;
        this.g = name;
        this.h = tVar;
        this.i = new ArrayList();
        this.k = EmptySet.b;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_out_with_scale);
        this.n = animationLoadAnimation;
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.fade_in_with_scale);
        this.o = animationLoadAnimation2;
        this.p = C0857m.class;
        AnimationAnimationListenerC0864b animationAnimationListenerC0864b = new AnimationAnimationListenerC0864b(0, this);
        animationLoadAnimation.setAnimationListener(animationAnimationListenerC0864b);
        animationLoadAnimation2.setStartOffset(100L);
        animationLoadAnimation2.setAnimationListener(animationAnimationListenerC0864b);
        buttonListView.setMaxNum(i);
        for (int i2 = 0; i2 < i; i2++) {
            IconLabelView iconLabelView = new IconLabelView(this.c, null, 6);
            iconLabelView.setLayoutParams(new LinearLayout.LayoutParams(0, -2));
            iconLabelView.setIconLabelViewClickable(true);
            iconLabelView.setVisibility(8);
            this.i.add(new g(this.c, this.d, this.e, iconLabelView, this.g + "_btn_" + i2, this.h));
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void b(com.oplus.systemui.plugins.shared.template.component.model.v vVar) {
        C0857m data = (C0857m) vVar;
        Intrinsics.checkNotNullParameter(data, "data");
        List listO0 = L6.o0(data.a, this.f);
        List list = this.j;
        int size = list != null ? list.size() : 0;
        int size2 = listO0.size();
        this.j = L6.r0(listO0);
        if (this.l) {
            this.m = data;
            return;
        }
        Animation animation = this.n;
        animation.setAnimationListener(null);
        this.l = false;
        this.m = null;
        ButtonListView buttonListView = this.e;
        buttonListView.clearAnimation();
        if (listO0.isEmpty()) {
            l();
            return;
        }
        if (size == size2 || size <= 0 || !buttonListView.isShown() || !this.a) {
            p(data, listO0);
            return;
        }
        this.m = data;
        this.l = true;
        animation.setAnimationListener(new AnimationAnimationListenerC0864b(1, this));
        buttonListView.startAnimation(animation);
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void f(boolean z) {
        this.a = z;
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g) obj).f(z);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void h(boolean z) {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g) obj).h(z);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final Class j() {
        return this.p;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final String k() {
        return this.g;
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void l() {
        this.n.setAnimationListener(null);
        int i = 0;
        this.l = false;
        this.m = null;
        ButtonListView buttonListView = this.e;
        buttonListView.clearAnimation();
        o();
        buttonListView.removeAllViews();
        buttonListView.d = null;
        buttonListView.setVisibility(8);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g) obj).l();
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void m(boolean z) {
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g) obj).m(z);
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.component.module.AbstractC0863a
    public final void n() {
        int i = 0;
        this.e.setVisibility(0);
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g) obj).n();
        }
    }

    public final void o() {
        com.oplus.systemui.plugins.shared.template.page.entity.t tVar;
        ArrayList arrayList = this.i;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = ((g) obj).k;
            if (str != null) {
                arrayList2.add(str);
            }
        }
        Set setU0 = L6.u0(arrayList2);
        if (!setU0.isEmpty() && (tVar = this.h) != null) {
            int iH = kotlin.collections.a.H(I6.W(setU0));
            if (iH < 16) {
                iH = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
            for (Object obj2 : setU0) {
                linkedHashMap.put(obj2, Boolean.FALSE);
            }
            tVar.p(linkedHashMap);
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList.get(i2);
            i2++;
            ((g) obj3).p(false);
        }
        this.k = EmptySet.b;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0222  */
    /* JADX WARN: Code duplicated, block: B:147:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00be  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00de  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x0101  */
    /* JADX WARN: Code duplicated, block: B:54:0x0107  */
    /* JADX WARN: Code duplicated, block: B:55:0x010b  */
    public final void p(C0857m model, List list) {
        int i;
        boolean z;
        int iOrdinal;
        int size;
        ViewParent parent;
        ViewGroup viewGroup;
        ArrayList arrayList = this.i;
        ArrayList views = new ArrayList(I6.W(arrayList));
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            views.add(((g) obj).e);
        }
        ButtonListView buttonListView = this.e;
        buttonListView.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(views, "views");
        List list2 = model.a;
        if (list2.size() <= buttonListView.b && !list2.isEmpty()) {
            int i3 = model.d;
            if (i3 <= 0) {
                i3 = buttonListView.c;
            }
            buttonListView.c = i3;
            int size3 = list2.size();
            int i4 = buttonListView.c;
            StringBuilder sb = new StringBuilder();
            ButtonListModel$LayoutMode buttonListModel$LayoutMode = model.b;
            sb.append(buttonListModel$LayoutMode);
            sb.append("_");
            sb.append(size3);
            sb.append("_");
            String str = model.c;
            sb.append(str);
            sb.append("_");
            sb.append(i4);
            String string = sb.toString();
            List<IconLabelView> listO0 = L6.o0(views, list2.size());
            if (!Intrinsics.areEqual(string, buttonListView.d)) {
                buttonListView.d = string;
                buttonListView.removeAllViews();
                for (IconLabelView iconLabelView : listO0) {
                    parent = iconLabelView.getParent();
                    if (parent instanceof ViewGroup) {
                        viewGroup = (ViewGroup) parent;
                    } else {
                        viewGroup = null;
                    }
                    if (viewGroup != null) {
                        viewGroup.removeView(iconLabelView);
                    }
                }
                iOrdinal = buttonListModel$LayoutMode.ordinal();
                if (iOrdinal != 0) {
                    buttonListView.b(list2, views);
                } else if (iOrdinal != 1) {
                    buttonListView.c(list2, views);
                } else if (iOrdinal != 2) {
                    size = list2.size();
                    if (size != 2) {
                        buttonListView.a(list2, "15", views);
                    } else if (size != 4) {
                        buttonListView.b(list2, views);
                    } else {
                        buttonListView.a(list2, "1245", views);
                    }
                } else {
                    if (iOrdinal == 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    buttonListView.a(list2, str, views);
                }
            } else if (listO0 == null || !listO0.isEmpty()) {
                Iterator it = listO0.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ViewParent parent2 = ((IconLabelView) it.next()).getParent();
                        while (true) {
                            if (parent2 == null) {
                                buttonListView.d = string;
                                buttonListView.removeAllViews();
                                while (r5.hasNext()) {
                                    parent = iconLabelView.getParent();
                                    if (parent instanceof ViewGroup) {
                                        viewGroup = (ViewGroup) parent;
                                    } else {
                                        viewGroup = null;
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.removeView(iconLabelView);
                                    }
                                }
                                iOrdinal = buttonListModel$LayoutMode.ordinal();
                                if (iOrdinal != 0) {
                                    buttonListView.b(list2, views);
                                } else if (iOrdinal != 1) {
                                    buttonListView.c(list2, views);
                                } else if (iOrdinal != 2) {
                                    size = list2.size();
                                    if (size != 2) {
                                        buttonListView.a(list2, "15", views);
                                    } else if (size != 4) {
                                        buttonListView.b(list2, views);
                                    } else {
                                        buttonListView.a(list2, "1245", views);
                                    }
                                } else {
                                    if (iOrdinal == 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    buttonListView.a(list2, str, views);
                                }
                            } else if (parent2 != buttonListView) {
                                parent2 = parent2.getParent();
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            String str2 = ((C0858n) obj2).i;
            if (str2 != null && !StringsKt.isBlank(str2)) {
                arrayList2.add(obj2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size4 = arrayList2.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            String str3 = ((C0858n) obj3).i;
            if (str3 == null) {
                str3 = "";
            }
            Object arrayList3 = linkedHashMap.get(str3);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(str3, arrayList3);
            }
            ((List) arrayList3).add(obj3);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.a.H(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List list3 = (List) entry.getValue();
            if (list3 != null && list3.isEmpty()) {
                z = false;
                break;
                break;
            }
            Iterator it2 = list3.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((C0858n) it2.next()).a == ButtonState.b) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            linkedHashMap2.put(key, Boolean.valueOf(z));
        }
        Set setL = AbstractC0743zl.L(this.k, linkedHashMap2.keySet());
        int iH = kotlin.collections.a.H(I6.W(setL));
        if (iH < 16) {
            iH = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iH);
        for (Object obj4 : setL) {
            linkedHashMap3.put(obj4, Boolean.FALSE);
        }
        LinkedHashMap linkedHashMapL = kotlin.collections.a.L(linkedHashMap2, linkedHashMap3);
        com.oplus.systemui.plugins.shared.template.page.entity.t tVar = this.h;
        if (tVar != null) {
            tVar.p(linkedHashMapL);
        }
        this.k = linkedHashMap2.keySet();
        int size5 = list.size();
        int i6 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            i = this.f;
            if (i6 >= size5 || i6 >= i) {
                break;
            }
            C0858n c0858n = (C0858n) list.get(i6);
            ((g) arrayList.get(i6)).b(c0858n);
            com.oplus.systemui.plugins.shared.template.component.model.w wVar = c0858n.b;
            if ((wVar != null ? wVar.i : null) == IconLabelView.Shape.c) {
                z2 = true;
            } else if ((wVar != null ? wVar.b : null) instanceof K) {
                z2 = true;
            } else {
                z3 = true;
            }
            i6++;
        }
        if (z2 && z3) {
            int dimensionPixelSize = this.c.getResources().getDimensionPixelSize(R.dimen.button_combine_min_width);
            int size6 = list.size();
            for (int i7 = 0; i7 < size6 && i7 < i; i7++) {
                C0858n c0858n2 = (C0858n) list.get(i7);
                if (c0858n2.j == null) {
                    com.oplus.systemui.plugins.shared.template.component.model.w wVar2 = c0858n2.b;
                    if ((wVar2 != null ? wVar2.i : null) != IconLabelView.Shape.c) {
                        if (!((wVar2 != null ? wVar2.b : null) instanceof K)) {
                            ((g) arrayList.get(i7)).e.setMinimumWidth(dimensionPixelSize);
                        }
                    }
                }
            }
        }
        Iterator it3 = AbstractC0594uc.I(list.size(), i).iterator();
        while (((Qc) it3).d) {
            ((g) arrayList.get(((Oc) it3).nextInt())).l();
        }
    }
}
