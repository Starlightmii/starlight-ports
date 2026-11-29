package com.oplus.systemui.livealert.classic.source;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.provider.Settings;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.seedling.data.config.n;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.shared.template.component.model.ButtonState;
import com.oplus.systemui.plugins.shared.template.component.model.C0858n;
import com.oplus.systemui.plugins.shared.template.component.model.S;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import com.oplus.utrace.hlog.HLogFilesCollector;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d(int i, Object obj, Object obj2) {
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() throws IOException {
        String string;
        Resources resources;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        Context context = (Context) this.c;
        com.oplus.systemui.plugins.seedling.data.config.g gVar = (com.oplus.systemui.plugins.seedling.data.config.g) this.d;
        Uri uri = com.oplus.systemui.plugins.seedling.data.config.h.a;
        Intrinsics.checkNotNullParameter(context, "context");
        for (String spName : AbstractC0324kl.B("sys_systemui_seeding_config_sp")) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(spName, "spName");
            SharedPreferences sharedPreferences = context.getSharedPreferences(spName, 0);
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorClear = editorEdit.clear()) != null) {
                editorClear.apply();
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
        context.getContentResolver().delete(Settings.Global.getUriFor("fluid_cloud_rus_content_key"), null, null);
        Pair pairA = com.oplus.systemui.plugins.seedling.data.config.h.a(context, com.oplus.systemui.plugins.common.config.a.b() ? "sys_systemui_seedling_package_config_lite" : "sys_systemui_seedling_package_config");
        String str = (String) pairA.a();
        long jLongValue = ((Number) pairA.b()).longValue();
        long jLongValue2 = ((Number) gVar.g.getValue()).longValue();
        o.d("EntryData", "RusDataManager", "savedVersion " + jLongValue + " xmlVersion " + jLongValue2, null, 8);
        if (jLongValue2 <= jLongValue && gVar.c(str)) {
            gVar.a(gVar.b, new com.oplus.systemui.plugins.seedling.data.config.f(gVar, 0));
            o.d("EntryData", "RusDataManager", " callback by init RUS data", null, 8);
            n nVar = gVar.a;
            if (nVar != null) {
                nVar.h(gVar.c);
            }
            gVar.f = jLongValue;
            return;
        }
        int i = com.oplus.systemui.plugins.common.config.a.b() ? R.raw.sys_systemui_seedling_package_config_lite : R.raw.sys_systemui_seedling_package_config;
        com.oplus.systemui.plugins.seedling.data.config.f fVar = new com.oplus.systemui.plugins.seedling.data.config.f(gVar, 1);
        Intrinsics.checkNotNullParameter(context, "context");
        Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
        InputStream inputStreamOpenRawResource = (pluginCtx == null || (resources = pluginCtx.getResources()) == null) ? null : resources.openRawResource(i);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource));
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append(System.getProperty("line.separator"));
            }
            string = sb.toString();
            bufferedReader.close();
            if (inputStreamOpenRawResource != null) {
                inputStreamOpenRawResource.close();
            }
        } catch (IOException unused) {
            string = "";
            bufferedReader.close();
            if (inputStreamOpenRawResource != null) {
            }
        } catch (Throwable th) {
            bufferedReader.close();
            if (inputStreamOpenRawResource != null) {
                inputStreamOpenRawResource.close();
            }
            throw th;
        }
        HashSet hashSetE = com.oplus.systemui.plugins.seedling.data.config.h.e(string, fVar);
        gVar.b = hashSetE;
        if (hashSetE != null) {
            gVar.a(hashSetE, null);
            o.d("EntryData", "RusDataManager", " callback by init from Local RAW", null, 8);
            n nVar2 = gVar.a;
            if (nVar2 != null) {
                nVar2.h(gVar.c);
            }
            gVar.f = jLongValue2;
        }
    }

    private final void b() {
        String message;
        String str;
        String string;
        Context context = (Context) this.d;
        n nVar = (n) this.c;
        ArrayList<? extends Parcelable> arrayList = nVar.f;
        o.t("EntryData", "WhiteListDataManager", "getCanDeleteData: deleteDataList:" + arrayList);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("whiteList", arrayList);
        int i = 0;
        try {
            Bundle bundleCall = context.getContentResolver().call(com.oplus.systemui.plugins.seedling.data.config.h.a, "la_white_list", (String) null, bundle);
            i = bundleCall != null ? bundleCall.getInt(HLogFilesCollector.KEY_UPLOAD_FILE_RESULT_RESULT_CODE) : 0;
            o.t("EntryData", "WhiteListDataManager", "callSecondaryHomeProvider result:" + i);
        } catch (RemoteException e) {
            message = e.getMessage();
            str = "call RemoteException: ";
            com.heytap.log.a.q(8, str, message, "EntryData", "WhiteListDataManager");
        } catch (IllegalArgumentException e2) {
            message = e2.getMessage();
            str = "call IllegalArgumentException: ";
            com.heytap.log.a.q(8, str, message, "EntryData", "WhiteListDataManager");
        }
        if (i == -1) {
            o.t("EntryData", "WhiteListDataManager", "remove rus Setting Data");
            Uri uri = com.oplus.systemui.plugins.seedling.data.config.h.a;
            Intrinsics.checkNotNullParameter(context, "context");
            context.getContentResolver().delete(Settings.Global.getUriFor("fluid_cloud_rus_content_key"), null, null);
            return;
        }
        o.t("EntryData", "WhiteListDataManager", "set rus Setting Data");
        com.oplus.systemui.plugins.seedling.data.config.g gVar = (com.oplus.systemui.plugins.seedling.data.config.g) nVar.g();
        gVar.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        ContentResolver contentResolver = context.getContentResolver();
        HashSet hashSet = gVar.b;
        Uri uri2 = com.oplus.systemui.plugins.seedling.data.config.h.a;
        if (hashSet == null || !hashSet.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            if (hashSet != null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next());
                    sb.append("#");
                }
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            o.t("EntryData", "RusUtils", "whitelist stringSet is :" + ((Object) sb));
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            o.t("EntryData", "RusUtils", "whitelist set is empty");
            string = "";
        }
        Settings.Global.putString(contentResolver, "fluid_cloud_rus_content_key", string);
    }

    private final void c() {
        com.oplus.systemui.plugins.shared.template.component.module.g gVar = (com.oplus.systemui.plugins.shared.template.component.module.g) this.c;
        gVar.m = null;
        C0858n c0858n = (C0858n) this.d;
        S s = c0858n.j;
        boolean z = true;
        ButtonState buttonState = c0858n.a;
        if (s != null) {
            if (buttonState != ButtonState.b && buttonState != ButtonState.e) {
                z = false;
            }
            com.oplus.systemui.plugins.shared.template.common.c cVar = gVar.i;
            if (cVar != null) {
                cVar.f(z);
            }
        } else {
            gVar.r(c0858n);
            gVar.s(c0858n, buttonState, true);
            Map map = c0858n.g;
            gVar.t(c0858n, buttonState, map != null && (map.isEmpty() ^ true));
            com.oplus.systemui.plugins.shared.template.common.c cVar2 = gVar.j;
            if (cVar2 != null) {
                cVar2.c(gVar.e.getCurrentState() == IconLabelView.State.b);
            }
        }
        o.d("Template", "ButtonModule", "delayResetState: reset state to " + buttonState, null, 8);
    }

    /* JADX WARN: Code duplicated, block: B:202:0x061f  */
    /* JADX WARN: Code duplicated, block: B:297:0x0999  */
    /* JADX WARN: Code duplicated, block: B:299:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:300:0x09bc  */
    /* JADX WARN: Code duplicated, block: B:303:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:309:0x0a95  */
    /* JADX WARN: Code duplicated, block: B:310:0x0aa1  */
    /* JADX WARN: Code duplicated, block: B:358:0x0c02  */
    /* JADX WARN: Code duplicated, block: B:359:0x0c19  */
    /* JADX WARN: Code duplicated, block: B:363:0x0c3f  */
    /* JADX WARN: Code duplicated, block: B:368:0x0c63  */
    /* JADX WARN: Code duplicated, block: B:369:0x0c7c  */
    /* JADX WARN: Code duplicated, block: B:372:0x0ca9  */
    /* JADX WARN: Code duplicated, block: B:375:0x0cb3 A[LOOP:10: B:373:0x0cad->B:375:0x0cb3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:378:0x0ccb  */
    /* JADX WARN: Code duplicated, block: B:381:0x0cd5 A[LOOP:11: B:379:0x0ccf->B:381:0x0cd5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:424:0x0c5f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x0c5c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:? A[LOOP:9: B:361:0x0c39->B:426:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v8 java.lang.Object, still in use, count: 2, list:
          (r3v8 java.lang.Object) from 0x0bfe: PHI (r3 I:??) = (r3v4 java.lang.Object), (r3v8 java.lang.Object) binds: [B:355:0x0bfd, B:421:0x0bfe] A[DONT_GENERATE, DONT_INLINE]
          (r3v8 java.lang.Object) from 0x0be4: CHECK_CAST (com.oplus.systemui.livealert.classic.origin.e) (r3v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            Method dump skipped, instruction units count: 3366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.livealert.classic.source.d.run():void");
    }
}
