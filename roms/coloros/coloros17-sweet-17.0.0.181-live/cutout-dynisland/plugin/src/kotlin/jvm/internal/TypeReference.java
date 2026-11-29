package kotlin.jvm.internal;

import com.heytap.log.a;
import com.oplus.systemui.livealert.seedling.source.g;
import com.oplus.systemui.plugins.r8.InterfaceC0679xd;
import com.oplus.systemui.plugins.r8.InterfaceC0707yd;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.r8.Qd;
import com.oplus.systemui.plugins.r8.Sd;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: classes2.dex */
public final class TypeReference implements Qd {
    public static final Companion Companion = new Companion(null);
    public static final int IS_MARKED_NULLABLE = 1;
    public static final int IS_MUTABLE_COLLECTION_TYPE = 2;
    public static final int IS_NOTHING_TYPE = 4;
    private final List<Sd> arguments;
    private final InterfaceC0707yd classifier;
    private final int flags;
    private final Qd platformTypeUpperBound;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                KVariance[] kVarianceArr = KVariance.b;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                KVariance[] kVarianceArr2 = KVariance.b;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                KVariance[] kVarianceArr3 = KVariance.b;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TypeReference(InterfaceC0707yd classifier, List<Sd> arguments, Qd qd, int i) {
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.classifier = classifier;
        this.arguments = arguments;
        this.platformTypeUpperBound = qd;
        this.flags = i;
    }

    private final String asString(boolean z) {
        String name;
        InterfaceC0707yd classifier = getClassifier();
        InterfaceC0679xd interfaceC0679xd = classifier instanceof InterfaceC0679xd ? (InterfaceC0679xd) classifier : null;
        Class<?> javaClass = interfaceC0679xd != null ? JvmClassMappingKt.getJavaClass(interfaceC0679xd) : null;
        if (javaClass == null) {
            name = getClassifier().toString();
        } else if ((this.flags & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (javaClass.isArray()) {
            name = getArrayClassName(javaClass);
        } else if (z && javaClass.isPrimitive()) {
            InterfaceC0707yd classifier2 = getClassifier();
            Intrinsics.checkNotNull(classifier2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = JvmClassMappingKt.getJavaObjectType((InterfaceC0679xd) classifier2).getName();
        } else {
            name = javaClass.getName();
        }
        String strG = a.g(name, getArguments().isEmpty() ? "" : L6.g0(getArguments(), ", ", "<", ">", new g(3, this), 24), isMarkedNullable() ? "?" : "");
        Qd qd = this.platformTypeUpperBound;
        if (qd instanceof TypeReference) {
            String strAsString = ((TypeReference) qd).asString(true);
            if (!Intrinsics.areEqual(strAsString, strG)) {
                if (Intrinsics.areEqual(strAsString, strG + '?')) {
                    return strG + '!';
                }
                return "(" + strG + ".." + strAsString + ')';
            }
        }
        return strG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence asString$lambda$0(TypeReference typeReference, Sd it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return typeReference.asString(it);
    }

    private final String getArrayClassName(Class<?> cls) {
        if (Intrinsics.areEqual(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (Intrinsics.areEqual(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (Intrinsics.areEqual(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (Intrinsics.areEqual(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (Intrinsics.areEqual(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (Intrinsics.areEqual(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (Intrinsics.areEqual(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        return Intrinsics.areEqual(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    public static /* synthetic */ void getFlags$kotlin_stdlib$annotations() {
    }

    public static /* synthetic */ void getPlatformTypeUpperBound$kotlin_stdlib$annotations() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TypeReference)) {
            return false;
        }
        TypeReference typeReference = (TypeReference) obj;
        return Intrinsics.areEqual(getClassifier(), typeReference.getClassifier()) && Intrinsics.areEqual(getArguments(), typeReference.getArguments()) && Intrinsics.areEqual(this.platformTypeUpperBound, typeReference.platformTypeUpperBound) && this.flags == typeReference.flags;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0623vd
    public List<Annotation> getAnnotations() {
        return EmptyList.b;
    }

    @Override // com.oplus.systemui.plugins.r8.Qd
    public List<Sd> getArguments() {
        return this.arguments;
    }

    @Override // com.oplus.systemui.plugins.r8.Qd
    public InterfaceC0707yd getClassifier() {
        return this.classifier;
    }

    public final int getFlags$kotlin_stdlib() {
        return this.flags;
    }

    public final Qd getPlatformTypeUpperBound$kotlin_stdlib() {
        return this.platformTypeUpperBound;
    }

    public int hashCode() {
        return Integer.hashCode(this.flags) + ((getArguments().hashCode() + (getClassifier().hashCode() * 31)) * 31);
    }

    public boolean isMarkedNullable() {
        return (this.flags & 1) != 0;
    }

    public String toString() {
        return a.j(new StringBuilder(), asString(false), " (Kotlin reflection is not available)");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeReference(InterfaceC0707yd classifier, List<Sd> arguments, boolean z) {
        this(classifier, arguments, null, z ? 1 : 0);
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
    }

    private final String asString(Sd sd) {
        throw null;
    }
}
