package com.heytap.nearx.tangramconfig.bean;

import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.common.Logger;
import com.heytap.mcssdk.mode.Message;
import com.heytap.nearx.tangramconfig.BuildConfig;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.anotation.Default;
import com.heytap.nearx.tangramconfig.anotation.Key;
import com.heytap.nearx.tangramconfig.anotation.QueryLike;
import com.heytap.nearx.tangramconfig.anotation.QueryMap;
import com.heytap.nearx.tangramconfig.anotation.QueryName;
import com.heytap.nearx.tangramconfig.proxy.ParameterHandler;
import com.heytap.nearx.tangramconfig.util.UtilsKt;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.i;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0011\u0012B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b\u0018\u00010\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/MethodParams;", "", "moduleId", "", Constants.MessagerConstants.METHOD_KEY, "Ljava/lang/reflect/Method;", "parameterHandlers", "", "Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "(Ljava/lang/String;Ljava/lang/reflect/Method;[Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;)V", "getMethod$com_heytap_nearx_tangramconfig", "()Ljava/lang/reflect/Method;", "getModuleId$com_heytap_nearx_tangramconfig", "()Ljava/lang/String;", "getParameterHandlers$com_heytap_nearx_tangramconfig", "()[Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "[Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "Builder", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MethodParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Method method;
    private final String moduleId;
    private final ParameterHandler<Object>[] parameterHandlers;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010 J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R&\u0010-\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0018\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/MethodParams$Builder;", "", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "ccfit", "Ljava/lang/reflect/Method;", Constants.MessagerConstants.METHOD_KEY, "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Ljava/lang/reflect/Method;)V", "Lkotlin/Pair;", "", "", "parseMethodAnnotation", "()Lkotlin/Pair;", "nonull", "Lkotlin/n;", "parseParameterHandlerAnnotation", "(Z)V", "", "p", "Ljava/lang/reflect/Type;", "parameterType", "", "", "annotations", "Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "parseParameter", "(ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", Message.TYPE, "annotation", "parseParameterAnnotation", "(ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "checkAnnotationParamenter", "(ILjava/lang/reflect/Type;)V", "validateResolvableType", "Lcom/heytap/nearx/tangramconfig/bean/MethodParams;", "build", "()Lcom/heytap/nearx/tangramconfig/bean/MethodParams;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Ljava/lang/reflect/Method;", "methodAnnotations", "[Ljava/lang/annotation/Annotation;", "parameterAnnotationsArray", "[[Ljava/lang/annotation/Annotation;", "parameterTypes", "[Ljava/lang/reflect/Type;", "parameterHandlers", "[Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {
        private final TangramConfigCtrl ccfit;
        private final Method method;
        private final Annotation[] methodAnnotations;
        private final Annotation[][] parameterAnnotationsArray;
        private ParameterHandler<Object>[] parameterHandlers;
        private final Type[] parameterTypes;

        public Builder(TangramConfigCtrl ccfit, Method method) {
            Type[] genericParameterTypes;
            j.g(ccfit, "ccfit");
            j.g(method, "method");
            this.ccfit = ccfit;
            this.method = method;
            Annotation[] annotations = method.getAnnotations();
            j.f(annotations, "method.annotations");
            this.methodAnnotations = annotations;
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            j.f(parameterAnnotations, "method.parameterAnnotations");
            this.parameterAnnotationsArray = parameterAnnotations;
            try {
                genericParameterTypes = method.getGenericParameterTypes();
                j.f(genericParameterTypes, "{\n            method.gen…cParameterTypes\n        }");
            } catch (Exception unused) {
                genericParameterTypes = new Type[0];
            }
            this.parameterTypes = genericParameterTypes;
        }

        private final void checkAnnotationParamenter(int p6, Type type) {
            validateResolvableType(p6, type);
            Class<?> rawType = UtilsKt.getRawType(type);
            if (!Map.class.isAssignableFrom(rawType)) {
                throw UtilsKt.parameterError(this.method, p6, "@QueryMap or @QueryLike parameter type must be Map.", new Object[0]);
            }
            Type supertype = Util.getSupertype(type, rawType, Map.class);
            ParameterizedType parameterizedType = supertype instanceof ParameterizedType ? (ParameterizedType) supertype : null;
            if (parameterizedType == null) {
                throw UtilsKt.parameterError(this.method, p6, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
            }
            Type parameterUpperBound = UtilsKt.getParameterUpperBound(0, parameterizedType);
            if (String.class.equals(parameterUpperBound)) {
                return;
            }
            throw UtilsKt.parameterError(this.method, p6, "@QueryMap or @QueryLike keys must be of type String: " + parameterUpperBound, new Object[0]);
        }

        private final Pair<String, Boolean> parseMethodAnnotation() {
            String first = "";
            boolean zNonull = false;
            int iIntValue = -1;
            for (Annotation annotation : this.methodAnnotations) {
                if (annotation instanceof Key) {
                    if (!o.h0(first)) {
                        UtilsKt.methodError(this.method, "unsupport duplicate Key annotation", new Object[0]);
                    }
                    Key key = (Key) annotation;
                    first = key.configId();
                    zNonull = key.nonull();
                    iIntValue = 0;
                }
            }
            if (o.h0(first)) {
                TangramConfigCtrl tangramConfigCtrl = this.ccfit;
                Class<?> declaringClass = this.method.getDeclaringClass();
                j.f(declaringClass, "method.declaringClass");
                first = tangramConfigCtrl.innerConfigInfo(declaringClass).getFirst();
            }
            if (o.h0(first)) {
                throw new IllegalArgumentException("Key method annotation is required.");
            }
            ConfigTrace configTraceTrace = this.ccfit.trace(first);
            if (iIntValue == -1) {
                TangramConfigCtrl tangramConfigCtrl2 = this.ccfit;
                Class<?> declaringClass2 = this.method.getDeclaringClass();
                j.f(declaringClass2, "method.declaringClass");
                iIntValue = tangramConfigCtrl2.innerConfigInfo(declaringClass2).getSecond().intValue();
            }
            if (configTraceTrace.getConfigType() == 0) {
                if (iIntValue > 0) {
                    configTraceTrace.setConfigType(iIntValue);
                } else {
                    configTraceTrace.setConfigType(1);
                    Logger.w$default(this.ccfit.getLogger(), "MethodParams", "ConfigType类型未设置!....请检查Type类型参数设置! ", null, null, 12, null);
                }
            } else if (configTraceTrace.getConfigType() != iIntValue) {
                Logger.w$default(this.ccfit.getLogger(), "MethodParams", "@Config注解设置Type与Trace中的type类型不一致.ConfigTrace configType：" + configTraceTrace.getConfigType() + "  Config configType：" + iIntValue, null, null, 12, null);
            }
            return new Pair<>(first, Boolean.valueOf(zNonull));
        }

        private final ParameterHandler<Object> parseParameter(int p6, Type parameterType, Annotation[] annotations) {
            ParameterHandler<Object> parameterHandler = null;
            if (annotations != null && annotations.length != 0) {
                i iVarK = j.k(annotations);
                while (iVarK.hasNext()) {
                    ParameterHandler<Object> parameterAnnotation = parseParameterAnnotation(p6, parameterType, annotations, (Annotation) iVarK.next());
                    if (parameterAnnotation != null) {
                        if (parameterHandler != null) {
                            throw UtilsKt.parameterError(this.method, p6, "Multiple annotations found, only one allowed.", new Object[0]);
                        }
                        parameterHandler = parameterAnnotation;
                    }
                }
            }
            return parameterHandler;
        }

        private final ParameterHandler<Object> parseParameterAnnotation(int p6, Type type, Annotation[] annotations, Annotation annotation) {
            if (annotation instanceof Default) {
                validateResolvableType(p6, type);
                return new ParameterHandler.DefaultValue(this.method, p6);
            }
            if (annotation instanceof QueryName) {
                validateResolvableType(p6, type);
                return new ParameterHandler.QueryName(this.method, p6, ((QueryName) annotation).fieldName());
            }
            if (annotation instanceof QueryMap) {
                checkAnnotationParamenter(p6, type);
                return new ParameterHandler.QueryMap(this.method, p6);
            }
            if (!(annotation instanceof QueryLike)) {
                return this.ccfit.parseParamsHandler$com_heytap_nearx_tangramconfig(this.method, p6, type, annotations, annotation);
            }
            checkAnnotationParamenter(p6, type);
            return new ParameterHandler.QueryLike(this.method, p6);
        }

        private final void parseParameterHandlerAnnotation(boolean nonull) {
            Type[] typeArr;
            int length = this.parameterAnnotationsArray.length;
            this.parameterHandlers = new ParameterHandler[length];
            ParameterHandler<Object> parameterHandler = null;
            for (int i9 = 0; i9 < length; i9++) {
                ParameterHandler<Object>[] parameterHandlerArr = this.parameterHandlers;
                if (parameterHandlerArr != null && (typeArr = this.parameterTypes) != null && typeArr.length != 0) {
                    ParameterHandler<Object> parameter = parseParameter(i9, typeArr[i9], this.parameterAnnotationsArray[i9]);
                    parameterHandlerArr[i9] = parameter;
                    if (parameter instanceof ParameterHandler.DefaultValue) {
                        if (parameterHandler != null) {
                            UtilsKt.methodError(this.method, "unspport duplicate default annotation", new Object[0]);
                        }
                        parameterHandler = parameterHandlerArr[i9];
                    }
                }
            }
            if (nonull && parameterHandler == null) {
                UtilsKt.methodError(this.method, "you must annotate at least one param with @Default if you want a default value", new Object[0]);
            }
        }

        private final void validateResolvableType(int p6, Type type) {
            if (UtilsKt.hasUnresolvableType(type)) {
                throw UtilsKt.parameterError(this.method, p6, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        public final MethodParams build() {
            Pair<String, Boolean> methodAnnotation = parseMethodAnnotation();
            String strComponent1 = methodAnnotation.component1();
            parseParameterHandlerAnnotation(methodAnnotation.component2().booleanValue());
            return new MethodParams(strComponent1, this.method, this.parameterHandlers, null);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/heytap/nearx/tangramconfig/bean/MethodParams$Companion;", "", "()V", "parseAnnotations", "Lcom/heytap/nearx/tangramconfig/bean/MethodParams;", "ccfit", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", Constants.MessagerConstants.METHOD_KEY, "Ljava/lang/reflect/Method;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final MethodParams parseAnnotations(TangramConfigCtrl ccfit, Method method) {
            j.g(ccfit, "ccfit");
            j.g(method, "method");
            return new Builder(ccfit, method).build();
        }

        private Companion() {
        }
    }

    public /* synthetic */ MethodParams(String str, Method method, ParameterHandler[] parameterHandlerArr, f fVar) {
        this(str, method, parameterHandlerArr);
    }

    /* JADX INFO: renamed from: getMethod$com_heytap_nearx_tangramconfig, reason: from getter */
    public final Method getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: getModuleId$com_heytap_nearx_tangramconfig, reason: from getter */
    public final String getModuleId() {
        return this.moduleId;
    }

    public final ParameterHandler<Object>[] getParameterHandlers$com_heytap_nearx_tangramconfig() {
        return this.parameterHandlers;
    }

    private MethodParams(String str, Method method, ParameterHandler<Object>[] parameterHandlerArr) {
        this.moduleId = str;
        this.method = method;
        this.parameterHandlers = parameterHandlerArr;
    }
}
