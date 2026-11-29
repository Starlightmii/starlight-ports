package com.oplus.systemui.plugins.shared.data.media.parse;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.service.notification.StatusBarNotification;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.Ae;
import com.oplus.systemui.plugins.r8.I6;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.shared.data.media.model.A;
import com.oplus.systemui.plugins.shared.data.media.model.C0844a;
import com.oplus.systemui.plugins.shared.data.media.model.i;
import com.oplus.systemui.plugins.shared.data.media.model.j;
import com.oplus.systemui.plugins.shared.data.media.model.k;
import com.oplus.systemui.plugins.shared.data.media.model.l;
import com.oplus.systemui.plugins.shared.data.media.model.m;
import com.oplus.systemui.plugins.shared.data.media.model.p;
import com.oplus.systemui.plugins.shared.data.media.model.t;
import com.oplus.systemui.plugins.shared.data.media.model.u;
import com.oplus.systemui.plugins.shared.data.media.model.v;
import com.oplus.systemui.plugins.shared.data.media.model.x;
import com.oplus.systemui.plugins.shared.data.media.model.y;
import com.oplus.systemui.plugins.shared.data.media.model.z;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.data.parse.s;
import com.oplus.systemui.plugins.shared.template.component.model.C0854j;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f extends s {
    public final Context c;
    public final Context d;
    public final int e;
    public Object f;
    public String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, Context hostContext) {
        super(context, hostContext);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.c = context;
        this.d = hostContext;
        this.e = com.oplus.systemui.plugins.common.config.a.b() ? R.raw.voice_print_dark_15hz : R.raw.voice_print_dark;
        this.f = EmptySet.b;
    }

    public static List r(LinkedHashMap linkedHashMap) {
        Object obj = linkedHashMap.get("playerArr");
        ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
        if (arrayList == null) {
            return EmptyList.b;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (obj2 instanceof p) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public static A s(Icon icon, int i, Context context) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            objA = icon.loadDrawable(context);
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            o.d("Template", "IconModel", "load drawable failed, " + thA, null, 8);
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        Drawable drawable = (Drawable) objA;
        return new A(drawable, com.heytap.log.strategy.f.d(drawable, i, i));
    }

    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c c(StatusBarNotification data, LinkedHashMap dataRepo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        Object obj = dataRepo.get("oplus.mediaData");
        k kVar = obj instanceof k ? (k) obj : null;
        ArrayList arrayList = new ArrayList();
        if (kVar != null) {
            arrayList.add(new com.oplus.systemui.plugins.shared.data.model.b(new C0854j(0), 0, 0, null, kotlin.collections.a.I(new Pair(UTraceSQLiteHelperKt.COL_INFO, new com.oplus.systemui.plugins.shared.data.model.e(null, LACardSectionStyle.m, kotlin.collections.a.I(new Pair("mpModule", kVar)), null, null, 25))), null, null, 350));
        }
        boolean zIsEmpty = arrayList.isEmpty();
        List listB = arrayList;
        if (zIsEmpty) {
            listB = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.data.model.b(new C0854j(0), 0, 0, null, kotlin.collections.a.I(new Pair(UTraceSQLiteHelperKt.COL_INFO, new com.oplus.systemui.plugins.shared.data.model.e(null, LACardSectionStyle.m, kotlin.collections.a.E(), null, null, 25))), null, null, 350));
        }
        return new c(listB);
    }

    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c e(StatusBarNotification data, LinkedHashMap dataRepo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = dataRepo.get("oplus.mediaData");
        com.oplus.systemui.plugins.shared.data.model.e eVar = null;
        k kVar = obj instanceof k ? (k) obj : null;
        if (kVar != null) {
            Intrinsics.checkNotNullParameter("", "contentText");
            eVar = new com.oplus.systemui.plugins.shared.data.model.e(null, LACardSectionStyle.p, kotlin.collections.a.I(new Pair("mpModule", new l(new j(), kVar))), null, null, 25);
        }
        if (eVar != null) {
        }
        return new d(dataRepo, linkedHashMap);
    }

    @Override // com.oplus.systemui.plugins.shared.data.parse.v
    public final com.oplus.systemui.plugins.shared.data.model.c f(StatusBarNotification data, LinkedHashMap dataRepo) {
        i iVar;
        Integer numB;
        A a;
        com.oplus.systemui.plugins.shared.data.media.model.b bVar;
        A a2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = dataRepo.get("oplus.mediaData");
        com.oplus.systemui.plugins.shared.data.model.e eVar = null;
        k kVar = obj instanceof k ? (k) obj : null;
        if (kVar != null) {
            ListBuilder listBuilder = new ListBuilder(10);
            listBuilder.add(kVar);
            ArrayList arrayList = kVar.d;
            if (arrayList != null) {
                listBuilder.addAll(arrayList);
            }
            ListBuilder listBuilderH = AbstractC0324kl.h(listBuilder);
            ArrayList arrayList2 = new ArrayList(I6.W(listBuilderH));
            int iIntValue = 0;
            ListIterator listIterator = listBuilderH.listIterator(0);
            while (true) {
                Ae ae = (Ae) listIterator;
                if (!ae.hasNext()) {
                    break;
                }
                u uVar = ((k) ae.next()).c;
                t tVar = uVar.a;
                String str = tVar.m;
                y yVar = tVar.d;
                i iVar2 = (yVar == null || (a2 = yVar.a) == null) ? null : a2.c;
                String str2 = tVar.h;
                if (str2 == null) {
                    str2 = "";
                }
                List list = tVar.n;
                com.oplus.systemui.plugins.shared.data.media.model.o oVar = list != null ? (com.oplus.systemui.plugins.shared.data.media.model.o) L6.d0(list, 1) : null;
                v vVar = uVar.b;
                y yVar2 = tVar.d;
                arrayList2.add(new x(tVar.a, str, iVar2, str2, tVar.i, tVar.c, oVar, vVar.d, (yVar2 == null || (a = yVar2.a) == null || (bVar = a.e) == null) ? new C0844a(0, 0, 0, 0, 0, 0, 0) : bVar.b));
            }
            m mVar = new m(arrayList2);
            x xVar = (x) L6.c0(arrayList2);
            if (xVar != null && (iVar = xVar.c) != null && (numB = iVar.b()) != null) {
                iIntValue = numB.intValue();
            }
            dataRepo.put("primaryColor", Integer.valueOf(iIntValue));
            eVar = new com.oplus.systemui.plugins.shared.data.model.e(null, LACardSectionStyle.o, kotlin.collections.a.I(new Pair("mpModule", mVar)), null, null, 25);
        }
        if (eVar != null) {
        }
        return new e(dataRepo, linkedHashMap, 0);
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    @Override // com.oplus.systemui.plugins.shared.data.parse.s, com.oplus.systemui.plugins.shared.data.parse.v
    /* JADX INFO: renamed from: g */
    public final com.oplus.systemui.plugins.shared.data.model.c b(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r59v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    public final Pair q(String str, com.oplus.systemui.plugins.shared.data.media.model.d dVar) {
        z zVar = dVar.b;
        Icon icon = (Icon) o.q(zVar != null ? zVar.b : null, "picture", Icon.class);
        if (icon == null) {
            return null;
        }
        return (Pair) com.oplus.systemui.plugins.shared.utils.f.c(str, com.heytap.log.a.j(new StringBuilder(), dVar.a, "#picture"), icon, new MediaStyleDataConverter$getAlbumArtCache$1(2, com.oplus.systemui.plugins.shared.utils.b.a, com.oplus.systemui.plugins.shared.utils.b.class, "isSameIcon", "isSameIcon(Landroid/graphics/drawable/Icon;Landroid/graphics/drawable/Icon;)Z", 0), new a(icon, this));
    }
}
