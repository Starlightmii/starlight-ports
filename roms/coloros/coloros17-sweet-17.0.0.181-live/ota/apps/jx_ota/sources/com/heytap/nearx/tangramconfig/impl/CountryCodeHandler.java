package com.heytap.nearx.tangramconfig.impl;

import android.content.Context;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.AreaHostServiceKt;
import com.heytap.nearx.tangramconfig.DynamicAreaHost;
import com.heytap.nearx.tangramconfig.TangramConfigCtrl;
import com.heytap.nearx.tangramconfig.annotation.CountryCode;
import com.heytap.nearx.tangramconfig.anotation.AnnotationParser;
import com.heytap.nearx.tangramconfig.bean.EntityQueryParams;
import com.heytap.nearx.tangramconfig.device.SystemPropertyReflect;
import com.heytap.nearx.tangramconfig.proxy.ParameterHandler;
import com.heytap.nearx.tangramconfig.util.UtilsKt;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001c*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u001cB'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/CountryCodeHandler;", "T", "Lcom/heytap/nearx/tangramconfig/proxy/ParameterHandler;", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "cloudConfigCtrl", "Ljava/lang/reflect/Method;", Constants.MessagerConstants.METHOD_KEY, "", "p", "", "methodName", "<init>", "(Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;Ljava/lang/reflect/Method;ILjava/lang/String;)V", "Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;", "params", "value", "Lkotlin/n;", "apply", "(Lcom/heytap/nearx/tangramconfig/bean/EntityQueryParams;Ljava/lang/Object;)V", "Lcom/heytap/nearx/tangramconfig/TangramConfigCtrl;", "Ljava/lang/reflect/Method;", "I", "Ljava/lang/String;", "countryCode$delegate", "Lkotlin/Lazy;", "getCountryCode", "()Ljava/lang/String;", AreaHostServiceKt.COUNTRY_CODE, "Companion", "tangramconfig-area_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CountryCodeHandler<T> extends ParameterHandler<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AnnotationParser DEFAULT_PARSER = new AnnotationParser() { // from class: com.heytap.nearx.tangramconfig.impl.CountryCodeHandler$Companion$DEFAULT_PARSER$1
        @Override // com.heytap.nearx.tangramconfig.anotation.AnnotationParser
        public boolean isSupport(Annotation annotation) {
            j.g(annotation, "annotation");
            return annotation instanceof CountryCode;
        }

        @Override // com.heytap.nearx.tangramconfig.anotation.AnnotationParser
        public <T> ParameterHandler<T> parseParamAnnotationHandler(TangramConfigCtrl cloudConfigCtrl, Method method, int p6, Type type, Annotation[] annotations, Annotation annotation) {
            j.g(cloudConfigCtrl, "cloudConfigCtrl");
            j.g(method, "method");
            j.g(type, "type");
            j.g(annotations, "annotations");
            j.g(annotation, "annotation");
            if (UtilsKt.hasUnresolvableType(type)) {
                throw UtilsKt.parameterError(method, p6, "Parameter type must not include a type variable or wildcard: %s", type);
            }
            if (annotation instanceof CountryCode) {
                return new CountryCodeHandler(cloudConfigCtrl, method, p6, ((CountryCode) annotation).fieldName());
            }
            throw UtilsKt.parameterError(method, p6, "Parameter <areaHost> must not be null or empty", type);
        }
    };
    public static Object countryCode;
    private final TangramConfigCtrl cloudConfigCtrl;

    /* JADX INFO: renamed from: countryCode$delegate, reason: from kotlin metadata */
    private final Lazy countryCode;
    private final Method method;
    private final String methodName;
    private final int p;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u0001X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/heytap/nearx/tangramconfig/impl/CountryCodeHandler$Companion;", "", "()V", "DEFAULT_PARSER", "Lcom/heytap/nearx/tangramconfig/anotation/AnnotationParser;", "getDEFAULT_PARSER", "()Lcom/heytap/nearx/tangramconfig/anotation/AnnotationParser;", AreaHostServiceKt.COUNTRY_CODE, "getCountryCode", "()Ljava/lang/Object;", "setCountryCode", "(Ljava/lang/Object;)V", "", "context", "Landroid/content/Context;", "logger", "Lcom/heytap/common/Logger;", "tangramconfig-area_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public static /* synthetic */ String getCountryCode$default(Companion companion, Context context, Logger logger, int i9, Object obj) {
            if ((i9 & 2) != 0) {
                logger = null;
            }
            return companion.getCountryCode(context, logger);
        }

        public final Object getCountryCode() {
            Object obj = CountryCodeHandler.countryCode;
            if (obj != null) {
                return obj;
            }
            j.n(AreaHostServiceKt.COUNTRY_CODE);
            throw null;
        }

        public final AnnotationParser getDEFAULT_PARSER() {
            return CountryCodeHandler.DEFAULT_PARSER;
        }

        public final void setCountryCode(Object obj) {
            j.g(obj, "<set-?>");
            CountryCodeHandler.countryCode = obj;
        }

        private Companion() {
        }

        public final String getCountryCode(Context context, Logger logger) {
            j.g(context, "context");
            try {
                SystemPropertyReflect systemPropertyReflect = SystemPropertyReflect.INSTANCE;
                String str = systemPropertyReflect.get("persist.sys.oplus.region", "");
                if (str.length() > 0) {
                    if (logger == null) {
                        return str;
                    }
                    Logger.v$default(logger, DynamicAreaHost.TAG, "==== getOplusCountryCode【" + str + "】 from UserRegionCode", null, null, 12, null);
                    return str;
                }
                String str2 = systemPropertyReflect.get("persist.sys.oppo.region", "");
                if (str2.length() > 0) {
                    if (logger != null) {
                        Logger.v$default(logger, DynamicAreaHost.TAG, "==== getOplusCountryCode【" + str2 + "】 from UserRegionCode", null, null, 12, null);
                    }
                    return str2;
                }
                try {
                    String str3 = SystemPropertyReflect.INSTANCE.get(DynamicAreaHost.INSTANCE.getUSER_REGION$tangramconfig_area_release(), "");
                    if (str3 != null && str3.length() != 0) {
                        if (logger != null) {
                            Logger.v$default(logger, DynamicAreaHost.TAG, "==== getCountryCode【" + str3 + "】 from UserRegionCode", null, null, 12, null);
                        }
                        return str3;
                    }
                } catch (Exception e3) {
                    if (logger != null) {
                        String message = e3.getMessage();
                        Logger.e$default(logger, DynamicAreaHost.TAG, message == null ? "getUserRegionError" : message, e3, null, 8, null);
                    }
                }
                try {
                    String str4 = SystemPropertyReflect.INSTANCE.get("ro.oplus.pipeline.region", "");
                    if (str4.length() > 0) {
                        if (logger != null) {
                            Logger.v$default(logger, DynamicAreaHost.TAG, "==== getPICountryCode【" + str4 + "】 from TrackRegionCode", null, null, 12, null);
                        }
                        return str4;
                    }
                } catch (Exception e10) {
                    if (logger != null) {
                        String message2 = e10.getMessage();
                        Logger.e$default(logger, DynamicAreaHost.TAG, message2 == null ? "getTrackRegionError" : message2, e10, null, 8, null);
                    }
                }
                try {
                    String str5 = SystemPropertyReflect.INSTANCE.get(DynamicAreaHost.INSTANCE.getTRACK_REGION$tangramconfig_area_release(), "");
                    if (str5 != null && str5.length() != 0) {
                        if (logger != null) {
                            Logger.v$default(logger, DynamicAreaHost.TAG, "==== getCountryCode【" + str5 + "】 from TrackRegionCode", null, null, 12, null);
                        }
                        return str5;
                    }
                } catch (Exception e11) {
                    if (logger != null) {
                        String message3 = e11.getMessage();
                        Logger.e$default(logger, DynamicAreaHost.TAG, message3 == null ? "getTrackRegionError" : message3, e11, null, 8, null);
                    }
                }
                try {
                    SystemPropertyReflect systemPropertyReflect2 = SystemPropertyReflect.INSTANCE;
                    String str6 = systemPropertyReflect2.get("ro.vendor.oplus.regionmark", "");
                    if (str6 != null && str6.length() != 0) {
                        if (logger != null) {
                            Logger.v$default(logger, DynamicAreaHost.TAG, "==== getCountryCode【" + str6 + "】 from TrackRegionCode", null, null, 12, null);
                        }
                        return str6;
                    }
                    String str7 = systemPropertyReflect2.get("ro.boot.regionmark", "");
                    if (str7 != null && str7.length() != 0) {
                        if (logger != null) {
                            Logger.v$default(logger, DynamicAreaHost.TAG, "==== getCountryCode【" + str7 + "】 from TrackRegionCode", null, null, 12, null);
                        }
                        return str7;
                    }
                } catch (Exception e12) {
                    if (logger != null) {
                        String message4 = e12.getMessage();
                        Logger.e$default(logger, DynamicAreaHost.TAG, message4 == null ? "getTrackRegionError" : message4, e12, null, 8, null);
                    }
                }
                try {
                    String settingCountryCode = context.getResources().getConfiguration().locale.getCountry();
                    if (settingCountryCode != null && settingCountryCode.length() != 0) {
                        if (logger != null) {
                            Logger.v$default(logger, DynamicAreaHost.TAG, "==== getCountryCode【" + settingCountryCode + "】 from SettingRegionCode", null, null, 12, null);
                        }
                        j.f(settingCountryCode, "settingCountryCode");
                        return settingCountryCode;
                    }
                } catch (Exception e13) {
                    if (logger != null) {
                        String message5 = e13.getMessage();
                        if (message5 == null) {
                            message5 = "getSettingRegionError";
                        }
                        Logger.e$default(logger, DynamicAreaHost.TAG, message5, e13, null, 8, null);
                    }
                }
                return "";
            } catch (Exception e14) {
                if (logger != null) {
                    String message6 = e14.getMessage();
                    Logger.e$default(logger, DynamicAreaHost.TAG, message6 == null ? "getUserRegionError" : message6, e14, null, 8, null);
                }
            }
        }
    }

    public CountryCodeHandler(TangramConfigCtrl cloudConfigCtrl, Method method, int i9, String methodName) {
        j.g(cloudConfigCtrl, "cloudConfigCtrl");
        j.g(method, "method");
        j.g(methodName, "methodName");
        this.cloudConfigCtrl = cloudConfigCtrl;
        this.method = method;
        this.p = i9;
        this.methodName = methodName;
        this.countryCode = LazyKt.lazy(new sf.a(this) { // from class: com.heytap.nearx.tangramconfig.impl.CountryCodeHandler$countryCode$2
            final /* synthetic */ CountryCodeHandler<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // sf.a
            /* JADX INFO: renamed from: invoke */
            public final String mo43invoke() {
                String strRegionCode = ((CountryCodeHandler) this.this$0).cloudConfigCtrl.regionCode();
                CountryCodeHandler<T> countryCodeHandler = this.this$0;
                return strRegionCode.length() == 0 ? CountryCodeHandler.INSTANCE.getCountryCode(((CountryCodeHandler) countryCodeHandler).cloudConfigCtrl.getContext(), ((CountryCodeHandler) countryCodeHandler).cloudConfigCtrl.getLogger()) : strRegionCode;
            }
        });
    }

    public static final String getCountryCode(Context context, Logger logger) {
        return INSTANCE.getCountryCode(context, logger);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.nearx.tangramconfig.proxy.ParameterHandler
    public void apply(EntityQueryParams params, T value) {
        j.g(params, "params");
        String upperCase = ((value == null || value.toString().length() == 0) ? getCountryCode() : value.toString()).toUpperCase();
        j.f(upperCase, "this as java.lang.String).toUpperCase()");
        if (AreaHostServiceKt.OC.equals(upperCase)) {
            upperCase = "CN";
        }
        Map<String, String> queryLike = params.getQueryLike();
        Pair pair = new Pair(this.methodName, upperCase);
        queryLike.put(pair.getFirst(), pair.getSecond());
        params.extParam(AreaHostServiceKt.COUNTRY_CODE, upperCase);
        params.extParam(AreaHostServiceKt.AREA_HOST, params.getConfigCode());
    }

    private final String getCountryCode() {
        return (String) this.countryCode.getValue();
    }
}
