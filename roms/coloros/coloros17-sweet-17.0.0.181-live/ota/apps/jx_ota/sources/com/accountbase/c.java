package com.accountbase;

import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import androidx.lifecycle.m0;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.platform.usercenter.basic.core.mvvm.AppExecutors;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.Objects;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<ResultType, RequestType> implements ProtocolCommand<ResultType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AppExecutors f2957a = AppExecutors.getInstance();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k0 f2958b = new k0();
    private g0 c;

    public class a implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g0 f2959a;

        /* JADX INFO: renamed from: com.accountbase.c$a$a, reason: collision with other inner class name */
        public class C0001a implements m0 {
            public C0001a() {
            }

            @Override // androidx.lifecycle.m0
            public void onChanged(ResultType resulttype) {
                c.this.a(Resource.error(Integer.parseInt(StatusCodeUtil.SUCCESS_CODE_READ_CACHE), StatusCodeUtil.matchResultMsg(StatusCodeUtil.SUCCESS_CODE_READ_CACHE), resulttype));
            }
        }

        public a(g0 g0Var) {
            this.f2959a = g0Var;
        }

        @Override // androidx.lifecycle.m0
        public void onChanged(ResultType resulttype) {
            c.this.f2958b.c(this.f2959a);
            if (c.this.b(resulttype)) {
                c.this.a(this.f2959a);
                return;
            }
            c.this.c = this.f2959a;
            c.this.f2958b.b(this.f2959a, new C0001a());
        }
    }

    public class b implements m0 {
        public b() {
        }

        @Override // androidx.lifecycle.m0
        public void onChanged(ResultType resulttype) {
            c.this.a(Resource.loading(resulttype));
        }
    }

    /* JADX INFO: renamed from: com.accountbase.c$c, reason: collision with other inner class name */
    public class C0002c implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g0 f2963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g0 f2964b;

        /* JADX INFO: renamed from: com.accountbase.c$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoreResponse f2965a;

            /* JADX INFO: renamed from: com.accountbase.c$c$a$a, reason: collision with other inner class name */
            public class RunnableC0003a implements Runnable {

                /* JADX INFO: renamed from: com.accountbase.c$c$a$a$a, reason: collision with other inner class name */
                public class C0004a implements m0 {
                    public C0004a() {
                    }

                    @Override // androidx.lifecycle.m0
                    public void onChanged(ResultType resulttype) {
                        c.this.a(Resource.success(resulttype));
                    }
                }

                public RunnableC0003a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    c cVar = c.this;
                    cVar.c = cVar.c();
                    c.this.f2958b.b(c.this.c, new C0004a());
                }
            }

            public a(CoreResponse coreResponse) {
                this.f2965a = coreResponse;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                c cVar = c.this;
                cVar.a(cVar.a(this.f2965a));
                c.this.f2957a.mainThread().execute(new RunnableC0003a());
            }
        }

        /* JADX INFO: renamed from: com.accountbase.c$c$b */
        public class b implements m0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CoreResponse f2969a;

            public b(CoreResponse coreResponse) {
                this.f2969a = coreResponse;
            }

            @Override // androidx.lifecycle.m0
            public void onChanged(ResultType resulttype) {
                if (this.f2969a.getError() != null) {
                    c.this.a(Resource.error(this.f2969a.getError().code, this.f2969a.getError().message, resulttype));
                } else {
                    c.this.a(Resource.error(this.f2969a.getCode(), this.f2969a.message, resulttype));
                }
            }
        }

        public C0002c(g0 g0Var, g0 g0Var2) {
            this.f2963a = g0Var;
            this.f2964b = g0Var2;
        }

        @Override // androidx.lifecycle.m0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(CoreResponse<RequestType> coreResponse) {
            c.this.f2958b.c(this.f2963a);
            c.this.f2958b.c(this.f2964b);
            if (coreResponse.getData() != null) {
                c.this.f2957a.diskIO().execute(new a(coreResponse));
                return;
            }
            c.this.d();
            c.this.c = this.f2964b;
            c.this.f2958b.b(c.this.c, new b(coreResponse));
        }
    }

    public abstract g0 a(String str);

    public abstract void a(RequestType requesttype);

    @Override // com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand
    public g0 asLiveData() {
        return this.f2958b;
    }

    public abstract String b();

    public abstract boolean b(ResultType resulttype);

    public abstract g0 c();

    public void d() {
    }

    @Override // com.platform.usercenter.basic.core.mvvm.protocol.ProtocolCommand
    public void handle() {
        a((Resource) Resource.loading(null));
        a();
    }

    private void a() {
        g0 g0Var = this.c;
        if (g0Var != null) {
            this.f2958b.c(g0Var);
        }
        g0 g0VarC = c();
        this.f2958b.b(g0VarC, new a(g0VarC));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Resource<ResultType> resource) {
        if (Objects.equals(this.f2958b.getValue(), resource)) {
            return;
        }
        this.f2958b.setValue(resource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(g0 g0Var) {
        g0 g0VarA = a(b());
        this.f2958b.b(g0Var, new b());
        this.f2958b.b(g0VarA, new C0002c(g0VarA, g0Var));
    }

    public RequestType a(CoreResponse<RequestType> coreResponse) {
        return coreResponse.getData();
    }
}
