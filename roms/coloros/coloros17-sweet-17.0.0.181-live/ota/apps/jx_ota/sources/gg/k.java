package gg;

import java.io.IOException;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements sf.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f9270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f9271b;

    public k(q qVar, u uVar) {
        this.f9271b = qVar;
        this.f9270a = uVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v7 */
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
    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public final Object mo43invoke() throws Throwable {
        q qVar = this.f9271b;
        u uVar = this.f9270a;
        ErrorCode errorCode = ErrorCode.INTERNAL_ERROR;
        IOException e3 = null;
        try {
            try {
                uVar.b(this);
                while (uVar.a(false, this)) {
                }
                ErrorCode errorCode2 = ErrorCode.NO_ERROR;
                try {
                    errorCode = ErrorCode.CANCEL;
                    qVar.a(errorCode2, errorCode, null);
                    this = errorCode2;
                } catch (IOException e10) {
                    e3 = e10;
                    ErrorCode errorCode3 = ErrorCode.PROTOCOL_ERROR;
                    qVar.a(errorCode3, errorCode3, e3);
                    this = errorCode3;
                }
            } catch (Throwable th) {
                th = th;
                qVar.a(this, errorCode, e3);
                cg.b.d(uVar);
                throw th;
            }
        } catch (IOException e11) {
            e3 = e11;
        } catch (Throwable th2) {
            th = th2;
            this = errorCode;
            qVar.a(this, errorCode, e3);
            cg.b.d(uVar);
            throw th;
        }
        cg.b.d(uVar);
        return kotlin.n.f10928a;
    }
}
