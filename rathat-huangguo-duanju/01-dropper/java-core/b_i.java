package b;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.VpnService;
import android.os.Build;
import d.a0;
import d.d0;
import d.e0;
import d.j0;
import d.k0;
import d.l0;
import d.m0;
import d.n0;
import d.o0;
import d.p0;
import d.q0;
import d.r0;
import d.s0;
import d.t0;
import d.u0;
import d.v0;
import d.z;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import net.nimbus.note.app.UploadModel;
import net.nimbus.note.app.WidgetFragment;
import r0.f1;
import r0.x;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f67a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n.f f68b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h.c f69c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n.n f70d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c.i f71e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n.h f72f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ExecutorService f73g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.internal.d f74h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f75i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Intent f76j;

    public i(Context context, n.f fVar, h.c cVar, n.n nVar, c.i iVar, n.h hVar, ExecutorService executorService, kotlinx.coroutines.internal.d dVar, b bVar) {
        fVar.getClass();
        cVar.getClass();
        nVar.getClass();
        iVar.getClass();
        hVar.getClass();
        this.f67a = context;
        this.f68b = fVar;
        this.f69c = cVar;
        this.f70d = nVar;
        this.f71e = iVar;
        this.f72f = hVar;
        this.f73g = executorService;
        this.f74h = dVar;
        this.f75i = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [z.d] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    public final void a(List list) {
        v0 v0Var;
        String string;
        d0 d0Var = d0.USER_ACTION_FAILED;
        f.e eVar = f.e.OFF;
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d.o oVar = (d.o) it.next();
            boolean z2 = false;
            z2 = false;
            z2 = false;
            ?? r5 = 0;
            if (j0.g.a(oVar, d.d.f129a)) {
                if (((f.e) ((a.a) this.f69c.f256b).b()) != eVar) {
                    this.f69c.getClass();
                    UploadModel uploadModel = UploadModel.f589f;
                    if (!UploadModel.f590g) {
                        if ((((f.e) ((a.a) this.f69c.f256b).b()) != eVar ? VpnService.prepare(this.f67a) : 0) != 0) {
                            z2 = true;
                        }
                    }
                }
                this.f75i.f36a.c(new z(z2));
            } else if (j0.g.a(oVar, d.i.f158a)) {
                Intent intentPrepare = ((f.e) ((a.a) this.f69c.f256b).b()) != eVar ? VpnService.prepare(this.f67a) : null;
                b bVar = this.f75i;
                if (intentPrepare == null) {
                    bVar.f36a.c(new a0(true));
                } else {
                    v vVar = new v(intentPrepare);
                    e eVar2 = bVar.f36a;
                    eVar2.f61r = vVar;
                    if (!eVar2.f53i.n(vVar)) {
                        b(d0.VPN_REQUEST_FAILED, "无法请求 VPN 授权");
                    }
                }
            } else if (j0.g.a(oVar, d.l.f167a)) {
                e eVar3 = this.f75i.f36a;
                u0 u0Var = (u0) eVar3.f52h.g();
                if (j0.g.a(u0Var, q0.f181a)) {
                    v0Var = null;
                } else if (u0Var instanceof j0) {
                    v0Var = ((j0) u0Var).f161a;
                } else if (u0Var instanceof k0) {
                    v0Var = ((k0) u0Var).f163a;
                } else if (u0Var instanceof l0) {
                    v0Var = ((l0) u0Var).f168a;
                } else if (u0Var instanceof m0) {
                    v0Var = ((m0) u0Var).f172a;
                } else if (u0Var instanceof n0) {
                    v0Var = ((n0) u0Var).f174a;
                } else if (u0Var instanceof o0) {
                    v0Var = ((o0) u0Var).f175a;
                } else if (u0Var instanceof p0) {
                    v0Var = ((p0) u0Var).f177a;
                } else if (u0Var instanceof r0) {
                    v0Var = ((r0) u0Var).f183a;
                } else if (u0Var instanceof s0) {
                    v0Var = ((s0) u0Var).f187a;
                } else {
                    if (!(u0Var instanceof t0)) {
                        throw new r0.m();
                    }
                    v0Var = ((t0) u0Var).f189a;
                }
                if (v0Var == null) {
                    e0 e0VarD = eVar3.f45a.d();
                    v0Var = e0VarD != null ? e0VarD.f146c : null;
                }
                if (v0Var != null) {
                    h.c cVar = this.f69c;
                    Context context = this.f67a;
                    String str = v0Var.f196a;
                    cVar.getClass();
                    f.e eVar4 = (f.e) ((a.a) cVar.f256b).b();
                    if (eVar4 != eVar) {
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("shell_vpn_protected_package", 0);
                        String str2 = eVar4.f229b;
                        sharedPreferences.edit().putString("mode", str2).apply();
                        Intent intent = new Intent(applicationContext, (Class<?>) UploadModel.class);
                        intent.putExtra("net.nimbus.note.app.vpn.MODE", str2);
                        if (str != null && (string = q0.k.t0(str).toString()) != null) {
                            String str3 = string.length() > 0 ? string : null;
                            if (str3 != null) {
                                String string2 = q0.k.t0(str3).toString();
                                if (string2.length() != 0) {
                                    sharedPreferences.edit().putString("package_name", string2).apply();
                                }
                                intent.putExtra("net.nimbus.note.app.vpn.PROTECTED_PACKAGE_NAME", str3);
                            }
                        }
                        applicationContext.startService(intent);
                    }
                }
            } else if (j0.g.a(oVar, d.m.f171a)) {
                h.c cVar2 = this.f69c;
                Context context2 = this.f67a;
                cVar2.getClass();
                h.c.e(context2);
            } else if (oVar instanceof d.c) {
                this.f75i.f36a.c(new d.q(Build.VERSION.SDK_INT < 26 || this.f67a.getPackageManager().canRequestPackageInstalls()));
            } else if (j0.g.a(oVar, d.g.f154a)) {
                int i2 = WidgetFragment.f596d;
                Intent intent2 = new Intent(this.f67a, (Class<?>) WidgetFragment.class);
                b bVar2 = this.f75i;
                t tVar = new t(intent2);
                e eVar5 = bVar2.f36a;
                eVar5.f61r = tVar;
                if (!eVar5.f53i.n(tVar)) {
                    b(d0.INSTALL_PERMISSION_FAILED, "无法打开未知来源授权页面");
                }
            } else if (j0.g.a(oVar, d.k.f162a)) {
                e0 e0VarD2 = this.f68b.d();
                if (e0VarD2 == null) {
                    b(d0.CONFIG_MISSING, "缺少安装任务");
                } else {
                    this.f73g.submit(new g(this, e0VarD2, z2 ? 1 : 0));
                }
            } else if (j0.g.a(oVar, d.h.f156a)) {
                Intent intent3 = this.f76j;
                if (intent3 == null) {
                    b(d0Var, "缺少系统安装确认页面");
                } else {
                    this.f76j = null;
                    intent3.addFlags(67108864);
                    b bVar3 = this.f75i;
                    u uVar = new u(intent3);
                    e eVar6 = bVar3.f36a;
                    eVar6.f62s = intent3;
                    eVar6.f61r = uVar;
                    if (!eVar6.f53i.n(uVar)) {
                        b(d0Var, "无法打开系统安装确认页面");
                    }
                }
            } else if (j0.g.a(oVar, d.n.f173a)) {
                e.a(this.f75i.f36a);
            } else if (j0.g.a(oVar, d.j.f160a)) {
                e eVar7 = this.f75i.f36a;
                f1 f1Var = eVar7.f54j;
                if (f1Var != null) {
                    f1Var.k(null);
                }
                eVar7.f54j = x.i(eVar7.f51g, new c(eVar7, r5, z2 ? 1 : 0), 3);
            } else if (j0.g.a(oVar, d.f.f152a)) {
                this.f75i.f36a.b(null);
            } else {
                if (!j0.g.a(oVar, d.e.f143a)) {
                    throw new r0.m();
                }
                this.f68b.a();
            }
        }
    }

    public final void b(d0 d0Var, String str) throws IllegalAccessException, InvocationTargetException {
        this.f75i.f36a.c(new d.s(d0Var, str));
    }
}
