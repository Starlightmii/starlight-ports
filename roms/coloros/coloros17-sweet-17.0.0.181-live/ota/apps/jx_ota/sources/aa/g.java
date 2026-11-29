package aa;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteProgram;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Parcel;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.app.f0;
import androidx.appcompat.app.s;
import androidx.appcompat.view.menu.MenuWrapperICS;
import androidx.core.view.i0;
import androidx.core.view.t0;
import androidx.core.view.z0;
import androidx.emoji2.text.h;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.u;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.poplist.b1;
import com.coui.appcompat.poplist.p0;
import com.coui.appcompat.poplist.q0;
import com.coui.appcompat.poplist.s0;
import com.coui.appcompat.progressbar.o;
import com.google.android.gms.auth.managed.deviceposture.PrepareEnvironmentRequest;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.internal.amapi.zzvt;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.net.domain.DomainSelector$DomainLevel;
import com.oplus.drs.core.reconciliation.FlowControlReason;
import com.oplus.drs.core.reconciliation.ValidationReason;
import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;
import com.oplus.drs.core.upload.executor.UploadOutcome$AppErrorType;
import com.oplus.drs.core.upload.executor.UploadOutcome$Type;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.dispatch.IDispatcher;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import com.oppo.obus.common.configmetadata.core.entity.common.MinCommonConfig;
import com.oppo.obus.common.configmetadata.core.entity.host.MinHostConfig;
import com.oppo.obus.common.configmetadata.core.enums.Area;
import com.oppo.obus.common.report.core.entity.v32.Message;
import g4.i;
import hg.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.j;
import kotlin.reflect.w;
import okhttp3.k0;
import v8.l;

/* JADX INFO: loaded from: classes.dex */
public final class g implements com.google.android.datatransport.runtime.dagger.internal.b, i {
    public static volatile g d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f195b;
    public Object c;

    public /* synthetic */ g(int i9, Object obj, Object obj2) {
        this.f194a = i9;
        this.c = obj;
        this.f195b = obj2;
    }

    public static void b(k0.f fVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i9 = 0;
        while (i9 < length) {
            Object obj = objArr[i9];
            i9++;
            SQLiteProgram sQLiteProgram = fVar.f10589a;
            if (obj == null) {
                sQLiteProgram.bindNull(i9);
            } else if (obj instanceof byte[]) {
                sQLiteProgram.bindBlob(i9, (byte[]) obj);
            } else if (obj instanceof Float) {
                sQLiteProgram.bindDouble(i9, ((Float) obj).floatValue());
            } else if (obj instanceof Double) {
                sQLiteProgram.bindDouble(i9, ((Double) obj).doubleValue());
            } else if (obj instanceof Long) {
                sQLiteProgram.bindLong(i9, ((Long) obj).longValue());
            } else if (obj instanceof Integer) {
                sQLiteProgram.bindLong(i9, ((Integer) obj).intValue());
            } else if (obj instanceof Short) {
                sQLiteProgram.bindLong(i9, ((Short) obj).shortValue());
            } else if (obj instanceof Byte) {
                sQLiteProgram.bindLong(i9, ((Byte) obj).byteValue());
            } else if (obj instanceof String) {
                sQLiteProgram.bindString(i9, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i9 + " Supported types: null, byte[], float, double, long, int, short, byte, string");
                }
                sQLiteProgram.bindLong(i9, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:46:0x007e A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    public static la.d c(FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario, int i9, int i10, Throwable th, boolean z10, long j2) {
        UploadOutcome$AppErrorType uploadOutcome$AppErrorType;
        if (!re.c.G(failureScenarioClassifier$FailureScenario)) {
            FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario2 = FailureScenarioClassifier$FailureScenario.NO_NETWORK;
            if (failureScenarioClassifier$FailureScenario == failureScenarioClassifier$FailureScenario2) {
                v8.d.j("UploadExecutor", "execute ENV_ERROR (no network)");
                return new la.d(UploadOutcome$Type.ENV_ERROR, 5, 5, failureScenarioClassifier$FailureScenario2, null, "Network unavailable", null, null, false, 0L, 0);
            }
            v8.d.j("UploadExecutor", "execute ENV_ERROR: scenario=" + failureScenarioClassifier$FailureScenario);
            String string = "ENV_ERROR: " + failureScenarioClassifier$FailureScenario;
            if (th != null) {
                StringBuilder sbU = androidx.view.e.u(string, " (");
                sbU.append(th.getClass().getSimpleName());
                sbU.append(")");
                string = sbU.toString();
            }
            return new la.d(UploadOutcome$Type.ENV_ERROR, i9, i10, failureScenarioClassifier$FailureScenario, null, string, null, th, z10, 0L, 0);
        }
        v8.d.j("UploadExecutor", "execute APP_ERROR from scenario: " + failureScenarioClassifier$FailureScenario + ", code=" + i10);
        if (i9 == 2) {
            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.BAD_REQUEST;
        } else if (i9 == 200) {
            uploadOutcome$AppErrorType = z10 ? UploadOutcome$AppErrorType.BUSINESS_REJECT : UploadOutcome$AppErrorType.UNKNOWN_APP;
        } else if (i9 == 408) {
            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.SERVER_BUSY;
        } else if (i9 == 413) {
            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.PAYLOAD_TOO_LARGE;
        } else if (i9 == 503 || i9 == 507 || i9 == 509) {
            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.SERVER_BUSY;
        } else if (i9 == 400) {
            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.BAD_REQUEST;
        } else if (i9 == 401) {
            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.UNAUTHORIZED;
        } else if (i9 == 403) {
            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.FORBIDDEN;
        } else if (i9 == 404) {
            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.NOT_FOUND;
        } else if (i9 == 500 || i9 == 501) {
            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.SERVER_ERROR;
        } else if (i9 == 536) {
            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.UNKNOWN_APP;
        } else if (i9 != 537) {
            switch (i9) {
                case 429:
                    uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.RATE_LIMITED;
                    break;
                case 430:
                case 431:
                case 433:
                case 434:
                case 435:
                    uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.BUSINESS_REJECT;
                    break;
                case 432:
                    uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.UNKNOWN_APP;
                    break;
                default:
                    switch (i9) {
                        default:
                            switch (i9) {
                                case 450:
                                case 451:
                                case 452:
                                case 453:
                                case 454:
                                case 455:
                                    break;
                                default:
                                    switch (i9) {
                                        case 556:
                                        case 557:
                                        case 558:
                                            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.SERVER_BUSY;
                                            break;
                                        default:
                                            if (i9 >= 500 && i9 < 600) {
                                                uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.SERVER_BUSY;
                                            } else if (!z10) {
                                                uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.UNKNOWN_APP;
                                            } else {
                                                uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.BUSINESS_REJECT;
                                            }
                                            break;
                                    }
                                    break;
                            }
                        case 440:
                        case 441:
                        case 442:
                        case 443:
                        case 444:
                            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.BUSINESS_REJECT;
                            break;
                    }
                    break;
            }
        } else {
            uploadOutcome$AppErrorType = UploadOutcome$AppErrorType.SERVER_BUSY;
        }
        return la.d.b(failureScenarioClassifier$FailureScenario, i9, i10, uploadOutcome$AppErrorType, z10, j2);
    }

    public static g g(Context context, Uri uri) {
        g gVar = new g(5);
        gVar.f195b = context;
        gVar.c = uri;
        return gVar;
    }

    public static g h() {
        if (d == null) {
            synchronized (g.class) {
                try {
                    if (d == null) {
                        d = new g(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public static Rect i(Rect rect, Rect rect2) {
        return new Rect(rect.left - rect2.left, rect.top - rect2.top, rect.right + rect2.right, rect.bottom + rect2.bottom);
    }

    public static boolean j(String str) {
        return str == null || str.isEmpty();
    }

    public static String u(String str) {
        if (str.length() <= 30) {
            return str;
        }
        return str.substring(0, 27) + "...";
    }

    public void a(Object obj, String str) {
        int length = str.length();
        String strValueOf = String.valueOf(obj);
        ((ArrayList) this.f195b).add(androidx.view.e.q(new StringBuilder(length + 1 + strValueOf.length()), str, "=", strValueOf));
    }

    @Override // g4.i
    public void accept(Object obj, Object obj2) {
        PrepareEnvironmentRequest request = (PrepareEnvironmentRequest) this.f195b;
        j.g(request, "$request");
        w4.e eVar = new w4.e((a5.c) obj2, (zzvt) this.c);
        w4.d dVar = (w4.d) ((w4.c) obj).q();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.auth.managed.deviceposture.internal.IDeviceSecurityPostureService");
        int i9 = w4.b.f13521a;
        parcelObtain.writeInt(1);
        request.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(eVar.asBinder());
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            dVar.f13522a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    public Bundle d(Context context, String str, String str2, IBridgeTargetIdentify iBridgeTargetIdentify, int i9, Object[] objArr) {
        StringBuilder sbL = dc.a.l("dispatch:", str, ", targetClassName:", str2, ", methodId:");
        sbL.append(i9);
        ProcessBridgeLog.d("Dispatcher", sbL.toString());
        LruCache lruCache = (LruCache) this.f195b;
        IDispatcher iDispatcher = (IDispatcher) lruCache.get(str2);
        if (iDispatcher != null) {
            ProcessBridgeLog.e("Dispatcher", "getDispathcer");
            try {
                return iDispatcher.dispatch(context, str, iBridgeTargetIdentify, i9, objArr);
            } catch (Exception e3) {
                ProcessBridgeLog.e("Dispatcher", "dispatcher:".concat(iDispatcher.getClass().getName()), e3);
                he.b.f9711g.a(101008, str2, str, e3.getMessage());
                return BundleUtil.makeBundle(101008, "targetClassName:" + str2);
            }
        }
        ProcessBridgeLog.e("Dispatcher", "dispatcher:" + str2 + " not found");
        String str3 = "com.opos.process.bridge.dispatch." + str2.substring(str2.lastIndexOf(".") + 1) + "$Dispatcher";
        try {
            Class<?> cls = Class.forName(str3);
            if (!IDispatcher.class.isAssignableFrom(cls)) {
                return BundleUtil.makeBundle(101007, "dispatch");
            }
            IDispatcher iDispatcher2 = (IDispatcher) cls.newInstance();
            ProcessBridgeLog.e("Dispatcher", "Reflect");
            lruCache.put(str2, iDispatcher2);
            return iDispatcher2.dispatch(context, str, iBridgeTargetIdentify, i9, objArr);
        } catch (ClassNotFoundException e10) {
            ProcessBridgeLog.e("Dispatcher", "dispatcher:" + str3, e10);
            he.b.f9711g.a(102001, str2, str, e10.getMessage());
            return BundleUtil.makeBundle(102001, "targetClassName:".concat(str2));
        } catch (Exception e11) {
            ProcessBridgeLog.e("Dispatcher", "dispatcher:" + str3, e11);
            he.b.f9711g.a(101008, str2, str, e11.getMessage());
            return BundleUtil.makeBundle(101008, "targetClassName:".concat(str2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g e(b1 b1Var, s0 s0Var) {
        if (b1Var instanceof q0) {
            ((q0) b1Var).a(s0Var);
        } else if (b1Var instanceof p0) {
            o oVar = (o) this.f195b;
            p0 p0Var = (p0) b1Var;
            if (p0Var.getPopupMenuRuleEnabled()) {
                g gVar = (g) oVar.f4501b;
                if (((StringBuilder) gVar.c) == null) {
                    gVar.c = new StringBuilder();
                }
                int type = p0Var.getType();
                if (type == 0) {
                    ((StringBuilder) gVar.c).append("#TYPE_WINDOW: display frame: ");
                    ((StringBuilder) gVar.c).append(p0Var.getDisplayFrame());
                    ((StringBuilder) gVar.c).append(" rule: ");
                    ((StringBuilder) gVar.c).append(p0Var);
                    if (p0Var instanceof View) {
                        ((StringBuilder) gVar.c).append(" parent: ");
                        ((StringBuilder) gVar.c).append(((View) p0Var).getParent());
                    }
                    ((StringBuilder) gVar.c).append("\n");
                } else if (type == 1) {
                    ((StringBuilder) gVar.c).append("#TYPE_ANCHOR: display frame: ");
                    ((StringBuilder) gVar.c).append(p0Var.getDisplayFrame());
                    ((StringBuilder) gVar.c).append(" outsets: ");
                    ((StringBuilder) gVar.c).append(p0Var.getOutsets());
                    ((StringBuilder) gVar.c).append(" rule: ");
                    ((StringBuilder) gVar.c).append(p0Var);
                    if (p0Var instanceof View) {
                        ((StringBuilder) gVar.c).append(" parent: ");
                        ((StringBuilder) gVar.c).append(((View) p0Var).getParent());
                    }
                    ((StringBuilder) gVar.c).append("\n");
                } else if (type == 2) {
                    Rect rectI = i(p0Var.getDisplayFrame(), p0Var.getOutsets());
                    int barrierDirection = p0Var.getBarrierDirection();
                    if (barrierDirection == -1) {
                        ((StringBuilder) gVar.c).append("#BARRIER_GONE:");
                    } else if (barrierDirection == 0) {
                        ((StringBuilder) gVar.c).append("#BARRIER_FROM_LEFT:");
                    } else if (barrierDirection == 1) {
                        ((StringBuilder) gVar.c).append("#BARRIER_FROM_TOP:");
                    } else if (barrierDirection == 2) {
                        ((StringBuilder) gVar.c).append("#BARRIER_FROM_RIGHT:");
                    } else if (barrierDirection == 3) {
                        ((StringBuilder) gVar.c).append("#BARRIER_FROM_BOTTOM:");
                    } else if (barrierDirection == 4) {
                        ((StringBuilder) gVar.c).append("#BARRIER_WINDOW:");
                    }
                    ((StringBuilder) gVar.c).append("vertical rule enabled:");
                    ((StringBuilder) gVar.c).append(p0Var.getPopupMenuVerticalRuleEnabled());
                    ((StringBuilder) gVar.c).append(" old domain window barrier:");
                    ((StringBuilder) gVar.c).append(s0Var.f4120p);
                    ((StringBuilder) gVar.c).append(" barrier:");
                    ((StringBuilder) gVar.c).append(rectI);
                    ((StringBuilder) gVar.c).append(" domain window:");
                    ((StringBuilder) gVar.c).append(s0Var.f4112h);
                    ((StringBuilder) gVar.c).append(" rule: ");
                    ((StringBuilder) gVar.c).append(p0Var);
                    if (p0Var instanceof View) {
                        ((StringBuilder) gVar.c).append(" parent: ");
                        ((StringBuilder) gVar.c).append(((View) p0Var).getParent());
                    }
                    ((StringBuilder) gVar.c).append("\n");
                } else if (type == 3) {
                    ((StringBuilder) gVar.c).append("#TYPE_SUBMENU_ANCHOR: display frame: ");
                    ((StringBuilder) gVar.c).append(p0Var.getDisplayFrame());
                    ((StringBuilder) gVar.c).append(" rule: ");
                    ((StringBuilder) gVar.c).append(p0Var);
                    if (p0Var instanceof View) {
                        ((StringBuilder) gVar.c).append(" parent: ");
                        ((StringBuilder) gVar.c).append(((View) p0Var).getParent());
                    }
                    ((StringBuilder) gVar.c).append("\n");
                }
                int type2 = p0Var.getType();
                if (type2 == 0) {
                    s0Var.f4112h.set(p0Var.getDisplayFrame());
                } else if (type2 == 1) {
                    s0Var.f4113i.set(p0Var.getDisplayFrame());
                    s0Var.f4119o.set(p0Var.getOutsets());
                } else if (type2 == 2) {
                    Rect rectI2 = i(p0Var.getDisplayFrame(), p0Var.getOutsets());
                    if (rectI2.left < 0) {
                        Log.e("PopupMenuRuleExecutor", "barrier left < 0 !!");
                        rectI2.left = 0;
                    }
                    if (rectI2.top < 0) {
                        Log.e("PopupMenuRuleExecutor", "barrier top < 0 !!");
                        rectI2.top = 0;
                    }
                    if (rectI2.right < 0) {
                        Log.e("PopupMenuRuleExecutor", "barrier right < 0 !!");
                        rectI2.right = 0;
                    }
                    if (rectI2.bottom < 0) {
                        Log.e("PopupMenuRuleExecutor", "barrier bottom < 0 !!");
                        rectI2.bottom = 0;
                    }
                    boolean popupMenuVerticalRuleEnabled = p0Var.getPopupMenuVerticalRuleEnabled();
                    int barrierDirection2 = p0Var.getBarrierDirection();
                    if (barrierDirection2 == 0) {
                        Rect rect = s0Var.f4120p;
                        rect.left = Math.max(rect.left, rectI2.right - s0Var.f4112h.left);
                    } else if (barrierDirection2 != 1) {
                        if (barrierDirection2 == 2) {
                            Rect rect2 = s0Var.f4120p;
                            rect2.right = Math.max(rect2.right, s0Var.f4112h.right - rectI2.left);
                        } else if (barrierDirection2 != 3) {
                            if (barrierDirection2 == 4) {
                                Rect rect3 = s0Var.f4120p;
                                int i9 = rect3.left;
                                int i10 = rectI2.left;
                                Rect rect4 = s0Var.f4112h;
                                rect3.left = Math.max(i9, i10 - rect4.left);
                                Rect rect5 = s0Var.f4120p;
                                rect5.right = Math.max(rect5.right, rect4.right - rectI2.right);
                                if (popupMenuVerticalRuleEnabled) {
                                    rect5.top = Math.max(rect5.top, rectI2.top - rect4.top);
                                    rect5.bottom = Math.max(rect5.bottom, rect4.bottom - rectI2.bottom);
                                }
                            }
                        } else if (popupMenuVerticalRuleEnabled) {
                            Rect rect6 = s0Var.f4120p;
                            rect6.bottom = Math.max(rect6.bottom, s0Var.f4112h.bottom - rectI2.top);
                        }
                    } else if (popupMenuVerticalRuleEnabled) {
                        Rect rect7 = s0Var.f4120p;
                        rect7.top = Math.max(rect7.top, rectI2.bottom - s0Var.f4112h.top);
                    }
                } else if (type2 == 3) {
                    s0Var.f4118n.set(p0Var.getDisplayFrame());
                }
            } else {
                e2.a.d("PopupMenuRuleExecutor", "Skip disabled rule " + p0Var);
            }
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x050a A[LOOP:0: B:27:0x0088->B:144:0x050a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:174:0x0507 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0201  */
    /* JADX WARN: Code duplicated, block: B:81:0x0207  */
    /* JADX WARN: Code duplicated, block: B:82:0x0223  */
    /* JADX WARN: Code duplicated, block: B:83:0x0239  */
    /* JADX WARN: Code duplicated, block: B:85:0x0243  */
    /* JADX WARN: Code duplicated, block: B:86:0x025f  */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x0207, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x0223, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x0243, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x025f, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public la.d f(la.c cVar) {
        String bizHost;
        ArrayList arrayList;
        int i9;
        String str;
        String str2;
        List list;
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario;
        int i10;
        Area areaValueOf;
        j8.b bVar;
        String str3;
        MinHostConfig minHostConfigH;
        String techHost;
        String strK;
        com.oplus.drs.core.rt.c cVar2;
        String str4;
        int i11;
        Exception exc;
        la.d dVarC;
        la.d dVar;
        g gVar = this;
        int i12 = 1;
        v8.d.j("UploadExecutor", "execute START: " + cVar.a());
        if (cVar.f11426j == null) {
            v8.d.k("UploadExecutor", "execute SKIP: request not built");
            la.d dVar2 = new la.d(UploadOutcome$Type.APP_ERROR, 2, 2, FailureScenarioClassifier$FailureScenario.REQUEST_BUILD_FAILED, null, "Failed to build request", UploadOutcome$AppErrorType.BAD_REQUEST, null, false, 0L, 0);
            cVar.f11428l = dVar2;
            return dVar2;
        }
        int i13 = cVar.f11420b;
        boolean z10 = i13 == 1;
        j8.b bVar2 = (j8.b) gVar.f195b;
        Area areaR = k.r(k.w());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str5 = cVar.f11419a;
        String strI = j8.b.i(str5, z10, areaR);
        if (strI != null && !strI.isEmpty()) {
            linkedHashSet.add(strI);
        }
        MinHostConfig minHostConfigH2 = x8.b.c.h(areaR.toString());
        if (minHostConfigH2 == null) {
            bizHost = null;
        } else {
            bizHost = z10 ? minHostConfigH2.getBizHost() : minHostConfigH2.getTechHost();
        }
        if (bizHost != null && !bizHost.isEmpty()) {
            linkedHashSet.add(bizHost);
        }
        String strK2 = j8.b.k(z10, areaR);
        if (!strK2.isEmpty()) {
            linkedHashSet.add(strK2);
        }
        int size = new ArrayList(linkedHashSet).size();
        int i14 = 0;
        int i15 = 0;
        Exception exc2 = null;
        while (true) {
            arrayList = cVar.f11425i;
            List list2 = cVar.c;
            if (i14 >= 3) {
                i9 = size;
                str = ", batchSize=";
                str2 = "null";
                list = list2;
                break;
            }
            boolean z11 = i13 == i12 ? i12 : 0;
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                hashSet.add(((la.b) it.next()).f11416a);
            }
            String str6 = z11 != 0 ? "business" : "technology";
            if (l.c("drs.test.domain.enable")) {
                HashMap map = c9.b.f2882a;
                String strK0 = re.c.k0("`||x{2''|m{|%|zikc&\u007fifqgd&kge");
                v8.d.f("DomainSelector", "Using test domain: ".concat(strK0));
                cVar2 = new com.oplus.drs.core.rt.c(strK0, DomainSelector$DomainLevel.GLOBAL);
                i10 = i13;
                size = size;
                bVar = bVar2;
                str3 = ", batchSize=";
                str2 = "null";
                list = list2;
            } else {
                i10 = i13;
                Area areaR2 = k.r(k.w());
                str2 = "null";
                a9.b bVarQ = o9.e.q(str5);
                if (bVarQ == null) {
                    areaValueOf = null;
                } else {
                    String str7 = bVarQ.f176b;
                    if (TextUtils.isEmpty(str7)) {
                        areaValueOf = null;
                    } else {
                        try {
                            areaValueOf = Area.valueOf(str7);
                        } catch (Throwable unused) {
                            areaValueOf = null;
                        }
                    }
                }
                w9.a aVar = (w9.a) bVar2.f10401b;
                list = list2;
                if (areaValueOf != null) {
                    str3 = ", batchSize=";
                    MinCommonConfig minCommonConfig = x8.b.c.f2627g;
                    if (minCommonConfig != null) {
                        minCommonConfig.getDefaultHost();
                    }
                    bVar = bVar2;
                    v8.d.e("DomainSelector", "Using hardcoded fallback domain, area=" + areaValueOf);
                    String strK1 = z11 != 0 ? re.c.k0((String) c9.c.f2883a.get(areaValueOf.toString().toUpperCase())) : re.c.k0((String) c9.c.f2884b.get(areaValueOf.toString().toUpperCase()));
                    if (j8.b.n(strK1, hashSet) && aVar.o(strK1)) {
                        v8.d.e("DomainSelector", "Selected " + str6 + " domain (excluding): DEBUG_AREA(" + areaValueOf + "), appId=" + str5);
                        cVar2 = new com.oplus.drs.core.rt.c(strK1, DomainSelector$DomainLevel.FALLBACK);
                    }
                } else {
                    bVar = bVar2;
                    str3 = ", batchSize=";
                }
                String strI2 = j8.b.i(str5, z11, areaR2);
                if (!j8.b.n(strI2, hashSet)) {
                    minHostConfigH = x8.b.c.h(areaR2.toString());
                    if (minHostConfigH == null) {
                        techHost = null;
                    } else if (z11 != 0) {
                        techHost = minHostConfigH.getBizHost();
                    } else {
                        techHost = minHostConfigH.getTechHost();
                    }
                    if (!j8.b.n(techHost, hashSet)) {
                        strK = j8.b.k(z11, areaR2);
                        if (j8.b.n(strK, hashSet)) {
                            v8.d.e("DomainSelector", "Selected " + str6 + " domain (excluding): FALLBACK");
                            cVar2 = new com.oplus.drs.core.rt.c(strK, DomainSelector$DomainLevel.FALLBACK);
                        } else {
                            v8.d.k("DomainSelector", "No available " + str6 + " domain (all excluded or unavailable)");
                            cVar2 = null;
                        }
                    } else if (aVar.o(techHost)) {
                        v8.d.e("DomainSelector", "Selected " + str6 + " domain (excluding): GLOBAL");
                        cVar2 = new com.oplus.drs.core.rt.c(techHost, DomainSelector$DomainLevel.GLOBAL);
                    } else {
                        v8.d.e("DomainSelector", "Global " + str6 + " domain unavailable, try fallback");
                        strK = j8.b.k(z11, areaR2);
                        if (j8.b.n(strK, hashSet)) {
                            v8.d.e("DomainSelector", "Selected " + str6 + " domain (excluding): FALLBACK");
                            cVar2 = new com.oplus.drs.core.rt.c(strK, DomainSelector$DomainLevel.FALLBACK);
                        } else {
                            v8.d.k("DomainSelector", "No available " + str6 + " domain (all excluded or unavailable)");
                            cVar2 = null;
                        }
                    }
                } else if (aVar.o(strI2)) {
                    v8.d.e("DomainSelector", "Selected " + str6 + " domain (excluding): APP_SPECIFIC for appId=" + str5);
                    cVar2 = new com.oplus.drs.core.rt.c(strI2, DomainSelector$DomainLevel.APP_SPECIFIC);
                } else {
                    v8.d.e("DomainSelector", "App " + str6 + " domain unavailable, try next level");
                    minHostConfigH = x8.b.c.h(areaR2.toString());
                    if (minHostConfigH == null) {
                        techHost = null;
                    } else if (z11 != 0) {
                        techHost = minHostConfigH.getBizHost();
                    } else {
                        techHost = minHostConfigH.getTechHost();
                    }
                    if (!j8.b.n(techHost, hashSet)) {
                        strK = j8.b.k(z11, areaR2);
                        if (j8.b.n(strK, hashSet)) {
                            v8.d.e("DomainSelector", "Selected " + str6 + " domain (excluding): FALLBACK");
                            cVar2 = new com.oplus.drs.core.rt.c(strK, DomainSelector$DomainLevel.FALLBACK);
                        } else {
                            v8.d.k("DomainSelector", "No available " + str6 + " domain (all excluded or unavailable)");
                            cVar2 = null;
                        }
                    } else if (aVar.o(techHost)) {
                        v8.d.e("DomainSelector", "Selected " + str6 + " domain (excluding): GLOBAL");
                        cVar2 = new com.oplus.drs.core.rt.c(techHost, DomainSelector$DomainLevel.GLOBAL);
                    } else {
                        v8.d.e("DomainSelector", "Global " + str6 + " domain unavailable, try fallback");
                        strK = j8.b.k(z11, areaR2);
                        if (j8.b.n(strK, hashSet)) {
                            v8.d.e("DomainSelector", "Selected " + str6 + " domain (excluding): FALLBACK");
                            cVar2 = new com.oplus.drs.core.rt.c(strK, DomainSelector$DomainLevel.FALLBACK);
                        } else {
                            v8.d.k("DomainSelector", "No available " + str6 + " domain (all excluded or unavailable)");
                            cVar2 = null;
                        }
                    }
                }
            }
            if (cVar2 == null || (str4 = (String) cVar2.f7520b) == null) {
                str = str3;
                StringBuilder sb2 = new StringBuilder("No available domain, all exhausted after ");
                sb2.append(i14);
                sb2.append(" attempts, distinctDomainCount=");
                i9 = size;
                sb2.append(i9);
                v8.d.k("UploadExecutor", sb2.toString());
                break;
            }
            StringBuilder sb3 = new StringBuilder("Selected domain: level=");
            sb3.append((DomainSelector$DomainLevel) cVar2.c);
            sb3.append(", domain=");
            sb3.append(u(str4));
            sb3.append(", attempt=");
            int i16 = i14 + 1;
            sb3.append(i16);
            v8.d.h("UploadExecutor", sb3.toString());
            x9.a aVarS = gVar.s(cVar, str4);
            int i17 = aVarS.f13595a;
            int i18 = aVarS.c;
            Exception exc3 = aVarS.f13597e;
            boolean z12 = aVarS.d;
            FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenarioI = re.c.i(i17, i18, exc3, z12);
            arrayList.add(new la.b(str4, i17, failureScenarioClassifier$FailureScenarioI, exc3));
            if (aVarS.f13595a == 200) {
                bVar.p(str4);
                v8.d.j("UploadExecutor", "execute SUCCESS: appId=" + str5 + str3 + list.size() + ", isHighPriority=" + cVar.f11423g);
                StringBuilder sb4 = new StringBuilder("execute SUCCESS detail: ");
                sb4.append(cVar.a());
                v8.d.h("UploadExecutor", sb4.toString());
                la.d dVar3 = new la.d(UploadOutcome$Type.SUCCESS, 200, 200, null, aVarS.f13596b, null, null, null, false, 0L, 0);
                cVar.f11428l = dVar3;
                return dVar3;
            }
            j8.b bVar3 = bVar;
            StringBuilder sb5 = new StringBuilder("Error classified: scenario=");
            sb5.append(failureScenarioClassifier$FailureScenarioI);
            String str8 = ", httpCode=";
            sb5.append(", httpCode=");
            sb5.append(i18);
            sb5.append(", exception=");
            sb5.append(exc3 != null ? exc3.getClass().getSimpleName() : str2);
            v8.d.j("UploadExecutor", sb5.toString());
            boolean zG = re.c.G(failureScenarioClassifier$FailureScenarioI);
            String str9 = ", exception=";
            ArrayList arrayList2 = arrayList;
            long j2 = aVarS.f13598f;
            if (zG) {
                dVar = c(failureScenarioClassifier$FailureScenarioI, i17, i18, exc3, z12, j2);
            } else {
                if (failureScenarioClassifier$FailureScenarioI == FailureScenarioClassifier$FailureScenario.HOST_UNRESOLVABLE || failureScenarioClassifier$FailureScenarioI == FailureScenarioClassifier$FailureScenario.CERTIFICATE_INVALID) {
                    bVar3.q(str4);
                    v8.d.h("UploadExecutor", "Domain marked unavailable: " + u(str4) + ", switching to next, scenario=" + failureScenarioClassifier$FailureScenarioI);
                    i11 = i18;
                    exc = exc3;
                } else if (failureScenarioClassifier$FailureScenarioI == FailureScenarioClassifier$FailureScenario.CONNECTION_REFUSED || failureScenarioClassifier$FailureScenarioI == FailureScenarioClassifier$FailureScenario.TRANSIENT_CONNECTION_FAILURE) {
                    int i19 = i17;
                    int i20 = i18;
                    Exception exc4 = exc3;
                    long j3 = j2;
                    boolean z13 = z12;
                    int i21 = 1;
                    int i22 = 1;
                    while (true) {
                        if (i21 <= i22) {
                            StringBuilder sbR = androidx.view.e.r(i21, "env retry in-request: retryIndex=", "/1, domain=");
                            sbR.append(u(str4));
                            sbR.append(", scenario=");
                            sbR.append(failureScenarioClassifier$FailureScenarioI);
                            sbR.append(str8);
                            sbR.append(i20);
                            v8.d.h("UploadExecutor", sbR.toString());
                            x9.a aVarS2 = gVar.s(cVar, str4);
                            int i23 = aVarS2.f13595a;
                            if (i23 == 200) {
                                bVar3.p(str4);
                                v8.d.h("UploadExecutor", "env retry SUCCESS: domain=" + u(str4) + ", retryIndex=" + i21);
                                dVar = new la.d(UploadOutcome$Type.SUCCESS, 200, 200, null, aVarS2.f13596b, null, null, null, false, 0L, 0);
                            } else {
                                int i24 = aVarS2.c;
                                Exception exc5 = aVarS2.f13597e;
                                boolean z14 = aVarS2.d;
                                i11 = i18;
                                FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenarioI2 = re.c.i(i23, i24, exc5, z14);
                                exc = exc3;
                                arrayList2.add(new la.b(str4, i23, failureScenarioClassifier$FailureScenarioI2, exc5));
                                ArrayList arrayList3 = arrayList2;
                                StringBuilder sb6 = new StringBuilder("env retry result: retryIndex=");
                                sb6.append(i21);
                                sb6.append(", scenario=");
                                sb6.append(failureScenarioClassifier$FailureScenarioI2);
                                sb6.append(str8);
                                sb6.append(i24);
                                String str10 = str9;
                                sb6.append(str10);
                                sb6.append(exc5 != null ? exc5.getClass().getSimpleName() : str2);
                                v8.d.j("UploadExecutor", sb6.toString());
                                boolean zG2 = re.c.G(failureScenarioClassifier$FailureScenarioI2);
                                String str11 = str8;
                                long j4 = aVarS2.f13598f;
                                if (zG2) {
                                    dVarC = c(failureScenarioClassifier$FailureScenarioI2, i23, i24, exc5, z14, j4);
                                } else {
                                    i21++;
                                    z13 = z14;
                                    i19 = i23;
                                    exc4 = exc5;
                                    j3 = j4;
                                    str8 = str11;
                                    arrayList2 = arrayList3;
                                    exc3 = exc;
                                    gVar = this;
                                    i22 = 1;
                                    str9 = str10;
                                    i20 = i24;
                                    failureScenarioClassifier$FailureScenarioI = failureScenarioClassifier$FailureScenarioI2;
                                    i18 = i11;
                                }
                            }
                        } else {
                            i11 = i18;
                            exc = exc3;
                            if (failureScenarioClassifier$FailureScenarioI == FailureScenarioClassifier$FailureScenario.HOST_UNRESOLVABLE || failureScenarioClassifier$FailureScenarioI == FailureScenarioClassifier$FailureScenario.CERTIFICATE_INVALID) {
                                bVar3.q(str4);
                                v8.d.h("UploadExecutor", "Domain marked unavailable after env retries: " + u(str4) + ", switching to next, scenario=" + failureScenarioClassifier$FailureScenarioI);
                            } else {
                                dVarC = c(failureScenarioClassifier$FailureScenarioI, i19, i20, exc4, z13, j3);
                            }
                        }
                        dVar = dVarC;
                        if (dVar != null) {
                            cVar.f11428l = dVar;
                            return dVar;
                        }
                        gVar = this;
                        bVar2 = bVar3;
                        i14 = i16;
                        i13 = i10;
                        str5 = str5;
                        size = size;
                        i15 = i11;
                        exc2 = exc;
                        i12 = 1;
                    }
                } else {
                    dVar = c(failureScenarioClassifier$FailureScenarioI, i17, i18, exc3, z12, j2);
                }
                dVar = null;
                if (dVar != null) {
                    cVar.f11428l = dVar;
                    return dVar;
                }
                gVar = this;
                bVar2 = bVar3;
                i14 = i16;
                i13 = i10;
                str5 = str5;
                size = size;
                i15 = i11;
                exc2 = exc;
                i12 = 1;
            }
            i11 = i18;
            exc = exc3;
            if (dVar != null) {
                cVar.f11428l = dVar;
                return dVar;
            }
            gVar = this;
            bVar2 = bVar3;
            i14 = i16;
            i13 = i10;
            str5 = str5;
            size = size;
            i15 = i11;
            exc2 = exc;
            i12 = 1;
        }
        StringBuilder sbV = androidx.view.e.v("execute FAILED: appId=", str5, str);
        sbV.append(list.size());
        sbV.append(", domainRetries=");
        sbV.append(i14);
        sbV.append(", distinctDomainCount=");
        sbV.append(i9);
        sbV.append(", lastException=");
        sbV.append(exc2 != null ? exc2.getClass().getSimpleName() : str2);
        v8.d.k("UploadExecutor", sbV.toString());
        String str12 = "execute FAILED detail: " + cVar.a();
        if (v8.d.b()) {
            failureScenarioClassifier$FailureScenario = null;
            v8.d.d(4, "UploadExecutor", str12, null);
        } else {
            failureScenarioClassifier$FailureScenario = null;
        }
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario2 = arrayList.isEmpty() ? failureScenarioClassifier$FailureScenario : ((la.b) arrayList.get(arrayList.size() - 1)).c;
        la.d dVar4 = new la.d(UploadOutcome$Type.ENV_ERROR, i15, i15, failureScenarioClassifier$FailureScenario2 != null ? failureScenarioClassifier$FailureScenario2 : FailureScenarioClassifier$FailureScenario.HOST_UNRESOLVABLE, null, "All domains exhausted", null, exc2, false, 0L, i9);
        cVar.f11428l = dVar4;
        return dVar4;
    }

    @Override // lf.a
    public Object get() {
        return new r3.e((Context) ((com.google.android.datatransport.runtime.dagger.internal.c) this.f195b).f4939a, (r3.d) ((o) this.c).get());
    }

    public long k() {
        Uri uri = (Uri) this.c;
        ContentResolver contentResolver = ((Context) this.f195b).getContentResolver();
        long j2 = 0;
        Cursor cursorQuery = null;
        try {
            try {
                try {
                    cursorQuery = contentResolver.query(uri, new String[]{"_size"}, null, null, null);
                    if (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) {
                        try {
                            cursorQuery.close();
                        } catch (RuntimeException e3) {
                            throw e3;
                        }
                    } else {
                        j2 = cursorQuery.getLong(0);
                        try {
                            cursorQuery.close();
                        } catch (RuntimeException e10) {
                            throw e10;
                        }
                    }
                } catch (Exception unused) {
                }
            } catch (Exception e11) {
                Log.w("DocumentFile", "Failed query: " + e11);
                Cursor cursor = cursorQuery;
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (RuntimeException e12) {
                        throw e12;
                    }
                }
                return j2;
            }
            return j2;
        } catch (Throwable th) {
            Cursor cursor2 = cursorQuery;
            if (cursor2 != null) {
                try {
                    cursor2.close();
                } catch (RuntimeException e13) {
                    throw e13;
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }

    public void l(g.a aVar) {
        cb.a aVar2 = (cb.a) this.f195b;
        ((ActionMode.Callback) aVar2.f2887b).onDestroyActionMode(aVar2.d(aVar));
        f0 f0Var = (f0) this.c;
        if (f0Var.A != null) {
            f0Var.f438j.getDecorView().removeCallbacks(f0Var.B);
        }
        if (f0Var.f449z != null) {
            z0 z0Var = f0Var.C;
            if (z0Var != null) {
                z0Var.b();
            }
            z0 z0VarA = t0.a(f0Var.f449z);
            z0VarA.a(0.0f);
            f0Var.C = z0VarA;
            z0VarA.d(new s(this, 2));
        }
        f0Var.f448y = null;
        ViewGroup viewGroup = f0Var.E;
        WeakHashMap weakHashMap = t0.f1408a;
        i0.c(viewGroup);
        f0Var.F();
    }

    public void m(okhttp3.f fVar, IOException iOException) {
        try {
            ((retrofit2.f) this.f195b).onFailure((retrofit2.s) this.c, iOException);
        } catch (Throwable th) {
            retrofit2.o.o(th);
            th.printStackTrace();
        }
    }

    public boolean n(Preference preference) {
        ((PreferenceGroup) this.f195b).Z = CborTagType.MAX_VALUE;
        u uVar = (u) this.c;
        Handler handler = uVar.f1963e;
        a2.k kVar = uVar.f1964f;
        handler.removeCallbacks(kVar);
        handler.post(kVar);
        return true;
    }

    public boolean o(g.a aVar, Menu menu) {
        ViewGroup viewGroup = ((f0) this.c).E;
        WeakHashMap weakHashMap = t0.f1408a;
        i0.c(viewGroup);
        cb.a aVar2 = (cb.a) this.f195b;
        g.f fVarD = aVar2.d(aVar);
        k.j jVar = (k.j) aVar2.d;
        Menu menuWrapperICS = (Menu) jVar.getOrDefault(menu, null);
        if (menuWrapperICS == null) {
            menuWrapperICS = new MenuWrapperICS((Context) aVar2.f2886a, (w.a) menu);
            jVar.put(menu, menuWrapperICS);
        }
        return ((ActionMode.Callback) aVar2.f2887b).onPrepareActionMode(fVarD, menuWrapperICS);
    }

    public void p(okhttp3.f fVar, k0 k0Var) {
        retrofit2.f fVar2 = (retrofit2.f) this.f195b;
        retrofit2.s sVar = (retrofit2.s) this.c;
        try {
            try {
                fVar2.onResponse(sVar, sVar.c(k0Var));
            } catch (Throwable th) {
                retrofit2.o.o(th);
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            retrofit2.o.o(th2);
            try {
                fVar2.onFailure(sVar, th2);
            } catch (Throwable th3) {
                retrofit2.o.o(th3);
                th3.printStackTrace();
            }
        }
    }

    public void q(y.f fVar) {
        int i9 = fVar.f13629b;
        Handler handler = (Handler) this.c;
        sc.c cVar = (sc.c) this.f195b;
        if (i9 != 0) {
            handler.post(new h(cVar, i9, 10));
        } else {
            handler.post(new ta.a(cVar, 2, fVar.f13628a, false));
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x015e A[PHI: r8
      0x015e: PHI (r8v4 java.util.ArrayList) = (r8v3 java.util.ArrayList), (r8v9 java.util.ArrayList), (r8v9 java.util.ArrayList) binds: [B:84:0x0148, B:87:0x0151, B:89:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    public void r(String str, List list) {
        com.oplus.drs.core.db.service.i iVarF;
        ArrayList arrayList;
        boolean z10;
        ArrayList arrayList2;
        ArrayList<r9.b> arrayList3;
        a8.d dVar;
        OTrackEvent oTrackEvent;
        OTrackEvent oTrackEvent2 = (OTrackEvent) list.get(0);
        String str2 = oTrackEvent2.app_id;
        a8.d dVar2 = new a8.d();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OTrackEvent oTrackEvent3 = (OTrackEvent) it.next();
            String str3 = oTrackEvent3.app_id;
            if (str3 == null) {
                str3 = str2;
            }
            dVar2.b(str3, oTrackEvent3.event_time);
        }
        ea.b bVar = x8.b.f13588h;
        if (bVar != null && bVar.b(list.size(), str2) != null) {
            dVar2.a(FlowControlReason.QUOTA_APP_EXCEEDED.getCode(), oTrackEvent2.event_time, str2);
            dVar2.n();
            return;
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        int i9 = 0;
        while (it2.hasNext()) {
            OTrackEvent oTrackEvent4 = (OTrackEvent) it2.next();
            if (oTrackEvent4 == null || j(oTrackEvent4.app_id) || j(oTrackEvent4.app_key) || j(oTrackEvent4.app_secret) || j(oTrackEvent4.event_group) || j(oTrackEvent4.event_id) || j(oTrackEvent4.pkgName)) {
                i9++;
            } else {
                arrayList4.add(new r9.b(oTrackEvent4));
            }
        }
        if (i9 > 0) {
            dVar2.e(i9, ValidationReason.MISSING_REQUIRED_FIELD.getCode(), oTrackEvent2.event_time, str2);
            v8.d.k("TrackPreprocessThread", "validation failed count=" + i9);
        }
        if (arrayList4.isEmpty()) {
            dVar2.n();
            return;
        }
        try {
            OTrackEvent oTrackEvent5 = ((r9.b) arrayList4.get(0)).f12792a;
            try {
                Context context = q8.a.f12648b;
                iVarF = context == null ? null : w.f(context);
            } catch (Throwable unused) {
            }
            if (iVarF != null) {
                Iterator it3 = arrayList4.iterator();
                arrayList2 = null;
                arrayList = null;
                while (true) {
                    if (!it3.hasNext()) {
                        z10 = false;
                        break;
                    }
                    r9.b bVar2 = (r9.b) it3.next();
                    byte b4 = -1;
                    try {
                        String strA = bVar2.a();
                        String strB = bVar2.b();
                        OTrackEvent oTrackEvent6 = bVar2.f12792a;
                        h9.d dVarC = iVarF.c(strA, strB, oTrackEvent6 != null ? oTrackEvent6.event_id : null);
                        if (dVarC != null) {
                            b4 = dVarC.f9602h == 2 ? (byte) 1 : (byte) 0;
                        }
                    } catch (Throwable unused2) {
                    }
                    if (b4 < 0) {
                        z10 = true;
                        break;
                    } else if (b4 > 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(bVar2);
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(bVar2);
                    }
                }
            } else {
                arrayList = arrayList4;
                z10 = false;
                arrayList2 = null;
            }
            if (z10) {
                arrayList = arrayList4;
                arrayList2 = null;
            }
            if (u4.d.Q(q8.a.f12648b, "ff_core_rt_dual_worker", true)) {
                arrayList3 = arrayList2;
            } else {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    arrayList3 = arrayList2;
                } else {
                    arrayList.addAll(arrayList2);
                    arrayList3 = null;
                }
            }
            boolean z11 = (arrayList3 == null || arrayList3.isEmpty()) ? false : true;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                com.oplus.drs.core.rt.b bVar3 = com.oplus.drs.core.rt.b.c;
                if (bVar3 != null) {
                    ArrayList arrayList5 = new ArrayList(arrayList3.size());
                    for (r9.b bVar4 : arrayList3) {
                        if (bVar4 != null && (oTrackEvent = bVar4.f12792a) != null) {
                            arrayList5.add(oTrackEvent);
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        bVar3.a(arrayList5);
                    }
                } else {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.addAll(arrayList3);
                    v8.d.k("TrackPreprocessThread", "RtIngestWorker not ready, fallback RT->NR, size=" + arrayList3.size());
                }
            }
            ArrayList<r9.b> arrayList6 = arrayList;
            if (arrayList6 != null && !arrayList6.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(z11 ? "-nr" : "");
                String string = sb2.toString();
                if (z11) {
                    a8.d dVar3 = new a8.d();
                    for (r9.b bVar5 : arrayList6) {
                        dVar3.b(bVar5.a() != null ? bVar5.a() : oTrackEvent5.app_id, bVar5.c());
                    }
                    dVar = dVar3;
                } else {
                    dVar = dVar2;
                }
                r8.e.d().execute(new f(this, oTrackEvent5, arrayList6, string, dVar, 0));
            }
            if (z11) {
                dVar2.n();
            }
        } catch (Throwable th) {
            v8.d.d(5, "TrackPreprocessThread", "classifyAndDispatch failed", th);
            dVar2.e(arrayList4.size(), ValidationReason.OTHER.getCode(), oTrackEvent2.event_time, str2);
            dVar2.n();
        }
    }

    public x9.a s(la.c cVar, String str) {
        int i9 = cVar.d;
        if (i9 < 0) {
            List list = cVar.c;
            i9 = list.isEmpty() ? -1 : ((h9.c) list.get(0)).f9595v;
        }
        if (i9 < 0) {
            i9 = 0;
        }
        boolean z10 = cVar.f11421e;
        ra.a aVar = (ra.a) this.c;
        if (z10) {
            h9.a aVar2 = cVar.f11427k;
            if (aVar2 == null) {
                return x9.a.a(1);
            }
            Message message = cVar.f11426j;
            aVar.getClass();
            String strA = message.getCommonHead().a();
            v8.d.f("DrsNetwork", "Legacy upload with specified domain: " + str);
            v8.d.f("DrsNetwork", "Legacy upload request: " + message);
            return ra.a.v(message, aVar2, i9, str + "/v3_2/legacy/dcsx/" + strA + "?", false);
        }
        h9.a aVar3 = cVar.f11427k;
        if (aVar3 == null) {
            v8.d.k("UploadExecutor", "sendRequest: appSecret missing in context (eventSource=" + i9 + ")");
            return x9.a.a(1);
        }
        if (cVar.f11423g) {
            Message message2 = cVar.f11426j;
            int i10 = cVar.f11424h;
            aVar.getClass();
            String strA2 = message2.getCommonHead().a();
            boolean z11 = o9.e.z(strA2);
            if (o9.e.z(strA2)) {
                message2.setClientConf(x8.b.c.f(strA2));
            }
            StringBuilder sbV = androidx.view.e.v("Upload event with specified domain (V5): ", str, ", appKey=");
            sbV.append(aVar3.f9569b);
            v8.d.f("DrsNetwork", sbV.toString());
            v8.d.f("DrsNetwork", "Upload request: " + message2);
            return ra.a.v(message2, aVar3, i9, str + "/v3_2/dcsx/" + strA2 + "/" + i10 + "?", z11);
        }
        String str2 = cVar.f11422f;
        if (str2 != null) {
            Message message3 = cVar.f11426j;
            aVar.getClass();
            String strA3 = message3.getCommonHead().a();
            boolean z12 = o9.e.z(strA3);
            if (o9.e.z(strA3)) {
                message3.setClientConf(x8.b.c.f(strA3));
            }
            StringBuilder sbL = dc.a.l("Upload with suffix (V5): domain=", str, ", suffix=", str2, ", appKey=");
            sbL.append(aVar3.f9569b);
            v8.d.f("DrsNetwork", sbL.toString());
            v8.d.f("DrsNetwork", "Upload request: " + message3);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("/v3_2/dcsx/");
            sb2.append(strA3);
            return ra.a.v(message3, aVar3, i9, androidx.view.e.q(sb2, "/", str2, "?"), z12);
        }
        Message message4 = cVar.f11426j;
        aVar.getClass();
        String strA4 = message4.getCommonHead().a();
        boolean z13 = o9.e.z(strA4);
        if (o9.e.z(strA4)) {
            message4.setClientConf(x8.b.c.f(strA4));
        }
        StringBuilder sbV2 = androidx.view.e.v("Upload with specified domain (V5): ", str, ", appKey=");
        sbV2.append(aVar3.f9569b);
        v8.d.f("DrsNetwork", sbV2.toString());
        v8.d.f("DrsNetwork", "Upload request: " + message4);
        return ra.a.v(message4, aVar3, i9, str + "/v3_2/dcsx/" + strA4 + "?", z13);
    }

    public void t(int i9, int i10, int i11, int i12) {
        COUICardView cOUICardView = (COUICardView) this.c;
        cOUICardView.d.set(i9, i10, i11, i12);
        Rect rect = cOUICardView.c;
        super/*android.view.View*/.setPadding(i9 + rect.left, i10 + rect.top, i11 + rect.right, i12 + rect.bottom);
    }

    public String toString() {
        switch (this.f194a) {
            case 10:
                StringBuilder sb2 = new StringBuilder(100);
                sb2.append(this.c.getClass().getSimpleName());
                sb2.append('{');
                ArrayList arrayList = (ArrayList) this.f195b;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    sb2.append((String) arrayList.get(i9));
                    if (i9 < size - 1) {
                        sb2.append(", ");
                    }
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public void v(boolean z10, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.f195b)) {
            map = new HashMap((Map) this.f195b);
        }
        synchronized (((Map) this.c)) {
            map2 = new HashMap((Map) this.c);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z10 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).X(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z10 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((a5.c) entry2.getKey()).c(new ApiException(status));
            }
        }
    }

    public /* synthetic */ g(Object obj, int i9, Object obj2, boolean z10) {
        this.f194a = i9;
        this.f195b = obj;
        this.c = obj2;
    }

    public /* synthetic */ g(Object obj) {
        this.f194a = 10;
        this.c = obj;
        this.f195b = new ArrayList();
    }

    public g(com.oplus.drs.core.db.service.i iVar, com.google.gson.b bVar) {
        this.f194a = 4;
        this.f195b = new com.oplus.drs.core.upload.b(iVar, bVar, 0);
        this.c = new com.oplus.drs.core.upload.b(iVar, bVar, 1);
    }

    public g(Context context, String str, String str2) {
        this.f194a = 9;
        this.c = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f195b = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.f195b = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    public g(int i9) {
        this.f194a = i9;
        switch (i9) {
            case 3:
                this.f195b = new o(this, 3);
                break;
            case 5:
                break;
            case 7:
                this.f195b = new LruCache(1000);
                this.c = new AtomicBoolean(false);
                break;
            case 8:
                this.f195b = Collections.synchronizedMap(new WeakHashMap());
                this.c = Collections.synchronizedMap(new WeakHashMap());
                break;
            case 13:
                this.f195b = new ArrayList();
                this.c = new ArrayList();
                break;
            default:
                this.c = new AtomicInteger(0);
                HandlerThread handlerThread = new HandlerThread("DRS-Track-Preprocess", -2);
                handlerThread.start();
                this.f195b = new e(this, handlerThread.getLooper(), 0);
                break;
        }
    }

    public g(EditText editText) {
        this.f194a = 6;
        this.f195b = editText;
        f0.h hVar = new f0.h(editText);
        this.c = hVar;
        editText.addTextChangedListener(hVar);
        if (f0.a.f8771b == null) {
            synchronized (f0.a.f8770a) {
                try {
                    if (f0.a.f8771b == null) {
                        f0.a aVar = new f0.a();
                        try {
                            f0.a.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, f0.a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        f0.a.f8771b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(f0.a.f8771b);
    }

    public g(COUICardView cOUICardView) {
        this.f194a = 14;
        this.c = cOUICardView;
    }
}
