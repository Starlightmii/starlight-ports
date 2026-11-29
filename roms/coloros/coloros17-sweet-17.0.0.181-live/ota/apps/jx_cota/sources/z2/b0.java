package z2;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements x2.f {
    public static final s3.k j = new s3.k(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a3.g f10902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x2.f f10903c;
    public final x2.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class f10906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x2.i f10907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x2.m f10908i;

    public b0(a3.g gVar, x2.f fVar, x2.f fVar2, int i7, int i10, x2.m mVar, Class cls, x2.i iVar) {
        this.f10902b = gVar;
        this.f10903c = fVar;
        this.d = fVar2;
        this.f10904e = i7;
        this.f10905f = i10;
        this.f10908i = mVar;
        this.f10906g = cls;
        this.f10907h = iVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // x2.f
    public final void b(MessageDigest messageDigest) {
        Object objE;
        a3.g gVar = this.f10902b;
        synchronized (gVar) {
            a3.f fVar = gVar.f33b;
            a3.i iVarE = (a3.i) ((ArrayDeque) fVar.f23a).poll();
            if (iVarE == null) {
                iVarE = fVar.e();
            }
            a3.e eVar = (a3.e) iVarE;
            eVar.f29b = 8;
            eVar.f30c = byte[].class;
            objE = gVar.e(eVar, byte[].class);
        }
        byte[] bArr = (byte[]) objE;
        ByteBuffer.wrap(bArr).putInt(this.f10904e).putInt(this.f10905f).array();
        this.d.b(messageDigest);
        this.f10903c.b(messageDigest);
        messageDigest.update(bArr);
        x2.m mVar = this.f10908i;
        if (mVar != null) {
            mVar.b(messageDigest);
        }
        this.f10907h.b(messageDigest);
        s3.k kVar = j;
        Class cls = this.f10906g;
        byte[] bytes = (byte[]) kVar.a(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(x2.f.f10408a);
            kVar.d(cls, bytes);
        }
        messageDigest.update(bytes);
        this.f10902b.g(bArr);
    }

    @Override // x2.f
    public final boolean equals(Object obj) {
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (this.f10905f == b0Var.f10905f && this.f10904e == b0Var.f10904e && s3.o.b(this.f10908i, b0Var.f10908i) && this.f10906g.equals(b0Var.f10906g) && this.f10903c.equals(b0Var.f10903c) && this.d.equals(b0Var.d) && this.f10907h.equals(b0Var.f10907h)) {
                return true;
            }
        }
        return false;
    }

    @Override // x2.f
    public final int hashCode() {
        int iHashCode = ((((this.d.hashCode() + (this.f10903c.hashCode() * 31)) * 31) + this.f10904e) * 31) + this.f10905f;
        x2.m mVar = this.f10908i;
        if (mVar != null) {
            iHashCode = (iHashCode * 31) + mVar.hashCode();
        }
        int iHashCode2 = this.f10906g.hashCode();
        return this.f10907h.f10413b.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f10903c + ", signature=" + this.d + ", width=" + this.f10904e + ", height=" + this.f10905f + ", decodedResourceClass=" + this.f10906g + ", transformation='" + this.f10908i + "', options=" + this.f10907h + '}';
    }
}
