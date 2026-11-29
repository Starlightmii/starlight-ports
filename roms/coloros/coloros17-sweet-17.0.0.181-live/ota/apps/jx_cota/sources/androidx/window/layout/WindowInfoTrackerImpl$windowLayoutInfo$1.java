package androidx.window.layout;

import aa.f;
import android.app.Activity;
import ca.e;
import ca.i;
import h0.a;
import ja.p;
import r8.y;
import w9.k;

/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1", f = "WindowInfoTrackerImpl.kt", l = {54, 55}, m = "invokeSuspend")
final class WindowInfoTrackerImpl$windowLayoutInfo$1 extends i implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f2428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y f2429c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f2430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WindowInfoTrackerImpl f2431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Activity f2432g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowInfoTrackerImpl$windowLayoutInfo$1(WindowInfoTrackerImpl windowInfoTrackerImpl, Activity activity, f fVar) {
        super(fVar);
        this.f2431f = windowInfoTrackerImpl;
        this.f2432g = activity;
    }

    @Override // ca.a
    public final f create(Object obj, f fVar) {
        WindowInfoTrackerImpl$windowLayoutInfo$1 windowInfoTrackerImpl$windowLayoutInfo$1 = new WindowInfoTrackerImpl$windowLayoutInfo$1(this.f2431f, this.f2432g, fVar);
        windowInfoTrackerImpl$windowLayoutInfo$1.f2430e = obj;
        return windowInfoTrackerImpl$windowLayoutInfo$1;
    }

    @Override // ja.p
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowInfoTrackerImpl$windowLayoutInfo$1) create((wa.f) obj, (f) obj2)).invokeSuspend(k.f10214a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073 A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0058, B:22:0x006b, B:24:0x0073, B:26:0x0079, B:29:0x008c, B:30:0x0093, B:14:0x002f, B:17:0x0053), top: B:35:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0079 A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0058, B:22:0x006b, B:24:0x0073, B:26:0x0079, B:29:0x008c, B:30:0x0093, B:14:0x002f, B:17:0x0053), top: B:35:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x008c A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0058, B:22:0x006b, B:24:0x0073, B:26:0x0079, B:29:0x008c, B:30:0x0093, B:14:0x002f, B:17:0x0053), top: B:35:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0089, code lost:
    
        if (r6.emit((androidx.window.layout.WindowLayoutInfo) r11, r10) == r0) goto L28;
     */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0089 -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // ca.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            ba.a r0 = ba.a.f2642a
            int r1 = r10.d
            r2 = 2
            r3 = 1
            androidx.window.layout.WindowInfoTrackerImpl r4 = r10.f2431f
            if (r1 == 0) goto L33
            if (r1 == r3) goto L27
            if (r1 != r2) goto L1f
            r8.y r1 = r10.f2429c
            h0.a r5 = r10.f2428b
            java.lang.Object r6 = r10.f2430e
            wa.f r6 = (wa.f) r6
            ra.i.n(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r1
            goto L58
        L1c:
            r10 = move-exception
            goto L9c
        L1f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L27:
            r8.y r1 = r10.f2429c
            h0.a r5 = r10.f2428b
            java.lang.Object r6 = r10.f2430e
            wa.f r6 = (wa.f) r6
            ra.i.n(r11)     // Catch: java.lang.Throwable -> L1c
            goto L6b
        L33:
            ra.i.n(r11)
            java.lang.Object r11 = r10.f2430e
            wa.f r11 = (wa.f) r11
            va.f r1 = new va.f
            r5 = 10
            r1.<init>(r5, r2)
            androidx.fragment.app.z r5 = new androidx.fragment.app.z
            r6 = 2
            r5.<init>(r6, r1)
            androidx.window.layout.WindowBackend r6 = r4.f2427b
            y0.a r7 = new y0.a
            r7.<init>()
            android.app.Activity r8 = r10.f2432g
            r6.a(r8, r7, r5)
            r8.y r6 = new r8.y     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L1c
        L58:
            r10.f2430e = r11     // Catch: java.lang.Throwable -> L1c
            r10.f2428b = r5     // Catch: java.lang.Throwable -> L1c
            r10.f2429c = r6     // Catch: java.lang.Throwable -> L1c
            r10.d = r3     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r1 = r6.j(r10)     // Catch: java.lang.Throwable -> L1c
            if (r1 != r0) goto L67
            goto L8b
        L67:
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r9
        L6b:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L94
            java.lang.Object r11 = r1.f8692c     // Catch: java.lang.Throwable -> L1c
            n1.c r7 = va.c.d     // Catch: java.lang.Throwable -> L1c
            if (r11 == r7) goto L8c
            r1.f8692c = r7     // Catch: java.lang.Throwable -> L1c
            androidx.window.layout.WindowLayoutInfo r11 = (androidx.window.layout.WindowLayoutInfo) r11     // Catch: java.lang.Throwable -> L1c
            r10.f2430e = r6     // Catch: java.lang.Throwable -> L1c
            r10.f2428b = r5     // Catch: java.lang.Throwable -> L1c
            r10.f2429c = r1     // Catch: java.lang.Throwable -> L1c
            r10.d = r2     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.emit(r11, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r0) goto L19
        L8b:
            return r0
        L8c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L1c
            java.lang.String r11 = "'hasNext' should be called prior to 'next' invocation"
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            throw r10     // Catch: java.lang.Throwable -> L1c
        L94:
            androidx.window.layout.WindowBackend r10 = r4.f2427b
            r10.b(r5)
            w9.k r10 = w9.k.f10214a
            return r10
        L9c:
            androidx.window.layout.WindowBackend r11 = r4.f2427b
            r11.b(r5)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
