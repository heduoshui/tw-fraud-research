package b;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.net.VpnService;
import android.os.Build;
import android.util.Log;
import d.a0;
import d.d0;
import d.e0;
import d.f0;
import d.g0;
import d.h0;
import d.i0;
import d.j0;
import d.k0;
import d.l0;
import d.m0;
import d.n0;
import d.p0;
import d.q0;
import d.s0;
import d.u0;
import d.v0;
import d.w0;
import d.x;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import net.nimbus.note.app.WidgetFragment;
import r0.f1;
import r0.g1;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f81a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0.e f82b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0.a f83c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j0.e f84d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f85e = a.j.G(v.c.f869c, new a.i(2, this));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlinx.coroutines.internal.d f86f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public kotlinx.coroutines.internal.d f87g;

    /* JADX WARN: Multi-variable type inference failed */
    public n(Activity activity, i0.l lVar, i0.a aVar, i0.l lVar2) {
        this.f81a = activity;
        this.f82b = (j0.e) lVar;
        this.f83c = aVar;
        this.f84d = (j0.e) lVar2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, v.b] */
    public final e a() {
        return (e) this.f85e.getValue();
    }

    public final boolean b() {
        u0 u0Var = (u0) a().f52h.g();
        return (j0.g.a(u0Var, q0.f181a) || (u0Var instanceof p0) || (u0Var instanceof s0)) ? false : true;
    }

    public final boolean c(int i2, int i3) {
        switch (i2) {
            case 7201:
                e eVarA = a();
                boolean z2 = i3 == -1;
                eVarA.getClass();
                eVarA.c(new a0(z2));
                return true;
            case 7202:
                if (i3 == 1) {
                    e eVarA2 = a();
                    eVarA2.getClass();
                    eVarA2.c(new d.s(d0.INSTALL_PERMISSION_FAILED, "无法打开未知来源授权页面"));
                    return true;
                }
                if (Build.VERSION.SDK_INT < 26 || this.f81a.getPackageManager().canRequestPackageInstalls()) {
                    a().c(d.r.f182a);
                    return true;
                }
                a().c(new d.s(d0.INSTALL_PERMISSION_FAILED, "请允许此应用安装未知来源应用"));
                return true;
            case 7203:
                a().c(x.f203a);
                return true;
            case 7204:
                e eVarA3 = a();
                if (i3 == -1) {
                    eVarA3.d();
                    return true;
                }
                f1 f1Var = eVarA3.k;
                if (f1Var != null) {
                    f1Var.k(null);
                }
                eVarA3.k = r0.x.i(eVarA3.f51g, new d(eVarA3, null), 3);
                return true;
            default:
                return false;
        }
    }

    public final void d() {
        Map map;
        kotlinx.coroutines.internal.d dVar = this.f86f;
        if (dVar != null) {
            r0.x.b(dVar);
        }
        this.f86f = null;
        kotlinx.coroutines.internal.d dVar2 = this.f87g;
        if (dVar2 != null) {
            r0.x.b(dVar2);
        }
        this.f87g = null;
        e eVarA = a();
        n.m mVar = eVarA.f46b;
        String str = eVarA.f56m;
        synchronized (mVar) {
            str.getClass();
            Map map2 = mVar.f510a;
            map2.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
            linkedHashMap.remove(str);
            int size = linkedHashMap.size();
            if (size == 0) {
                map = w.p.f895b;
            } else if (size != 1) {
                map = linkedHashMap;
            } else {
                Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
                Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
                mapSingletonMap.getClass();
                map = mapSingletonMap;
            }
            mVar.f510a = map;
        }
        f1 f1Var = eVarA.f54j;
        if (f1Var != null) {
            f1Var.k(null);
        }
        f1 f1Var2 = eVarA.k;
        if (f1Var2 != null) {
            f1Var2.k(null);
        }
        eVarA.f59p.f73g.shutdownNow();
        r0.x.b(eVarA.f51g);
    }

    public final void e() {
        e eVarA = a();
        w wVar = eVarA.f61r;
        if (wVar != null) {
            k(wVar);
            return;
        }
        u0 u0Var = (u0) eVarA.f52h.g();
        if (u0Var instanceof m0) {
            try {
                if (VpnService.prepare(this.f81a) == null) {
                    eVarA.c(new a0(true));
                    return;
                }
                return;
            } catch (Throwable th) {
                return;
            }
        }
        if (u0Var instanceof j0) {
            eVarA.c(d.r.f182a);
        } else if (u0Var instanceof l0) {
            eVarA.c(x.f203a);
        } else {
            eVarA.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    public final void f() {
        Map mapSingletonMap;
        boolean z2;
        boolean z3;
        Object g0Var;
        boolean zContainsKey;
        e eVarA = a();
        eVarA.f55l = true;
        n.m mVar = eVarA.f46b;
        String str = eVarA.f56m;
        a aVar = eVarA.f60q;
        synchronized (mVar) {
            str.getClass();
            aVar.getClass();
            Map map = mVar.f510a;
            map.getClass();
            if (map.isEmpty()) {
                mapSingletonMap = Collections.singletonMap(str, aVar);
                mapSingletonMap.getClass();
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put(str, aVar);
                mapSingletonMap = linkedHashMap;
            }
            mVar.f510a = mapSingletonMap;
        }
        h0 h0Var = h0.f157a;
        n.f fVar = eVarA.f45a;
        e0 e0VarD = fVar.d();
        z.d dVar = null;
        if (e0VarD != null) {
            c.i iVar = eVarA.f47c;
            Context context = eVarA.f50f;
            context.getClass();
            String str2 = e0VarD.f146c.f196a;
            o.e eVar = e0VarD.f147d ? new o.e(e0VarD.f148e) : null;
            iVar.getClass();
            if (c.i.e(context, str2, eVar)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        String str3 = e0VarD != null ? e0VarD.f151h : null;
        if (str3 != null && !str3.equals(eVarA.f56m)) {
            n.m mVar2 = eVarA.f46b;
            synchronized (mVar2) {
                zContainsKey = mVar2.f510a.containsKey(str3);
            }
            z3 = zContainsKey;
        }
        u0 u0Var = (u0) eVarA.f52h.g();
        i0 i0Var = i0.f159a;
        u0Var.getClass();
        if (!(u0Var instanceof q0)) {
            g0Var = h0Var;
        } else if (e0VarD == null || z3) {
            g0Var = i0Var;
        } else {
            g0Var = z2 ? new g0(e0VarD) : new f0(e0VarD);
        }
        if (g0Var.equals(h0Var)) {
            eVarA.d();
        } else if (!g0Var.equals(i0Var)) {
            if (g0Var instanceof g0) {
                e0 e0Var = ((g0) g0Var).f155a;
                Log.i("InstallCoordinator", "冷启动发现目标包已安装，静默完成：" + e0Var.f146c.f196a);
                eVarA.b(e0Var);
            } else {
                if (!(g0Var instanceof f0)) {
                    throw new r0.m();
                }
                Log.i("InstallCoordinator", "冷启动丢弃残留安装任务：".concat(((f0) g0Var).f153a.f145b));
                fVar.a();
            }
        }
        if (this.f87g == null) {
            kotlinx.coroutines.internal.d dVarA = r0.x.a(w.r.c(new g1(), m.a.f476d));
            this.f87g = dVarA;
            r0.x.i(dVarA, new l(this, dVar, 0), 3);
        }
        kotlinx.coroutines.internal.d dVar2 = this.f86f;
        if (dVar2 != null) {
            r0.x.b(dVar2);
        }
        kotlinx.coroutines.internal.d dVarA2 = r0.x.a(w.r.c(new g1(), m.a.f476d));
        this.f86f = dVarA2;
        r0.x.i(dVarA2, new l(this, dVar, 1), 3);
    }

    public final void g(v0 v0Var) throws IllegalAccessException, InvocationTargetException {
        boolean zContainsKey;
        e eVarA = a();
        n.f fVar = eVarA.f45a;
        kotlinx.coroutines.flow.l lVar = eVarA.f52h;
        u0 u0Var = (u0) lVar.g();
        q0 q0Var = q0.f181a;
        if (j0.g.a(u0Var, q0Var) || (u0Var instanceof p0) || (u0Var instanceof s0)) {
            e0 e0VarD = fVar.d();
            String str = e0VarD != null ? e0VarD.f151h : null;
            if (str != null && !str.equals(eVarA.f56m)) {
                n.m mVar = eVarA.f46b;
                synchronized (mVar) {
                    zContainsKey = mVar.f510a.containsKey(str);
                }
                if (zContainsKey) {
                    lVar.h(new p0(v0Var, d0.CONFIG_MISSING, "另一安装任务正在进行"));
                    return;
                }
            }
            File file = new File(v0Var.f198c);
            if (file.isFile() && file.canRead()) {
                if (file.length() > 0) {
                    c.i iVar = eVarA.f47c;
                    Context context = eVarA.f50f;
                    context.getClass();
                    String str2 = v0Var.f196a;
                    iVar.getClass();
                    o.e eVarD = c.i.d(context, str2);
                    w0 w0VarM = a.j.M(q0Var, new d.v(v0Var));
                    String string = UUID.randomUUID().toString();
                    string.getClass();
                    fVar.j(new e0(2, string, v0Var, eVarD != null, eVarD != null ? eVarD.f603a : 0L, null, System.currentTimeMillis(), eVarA.f56m));
                    lVar.h(w0VarM.f201a);
                    eVarA.f59p.a(w0VarM.f202b);
                    return;
                }
            }
            lVar.h(new p0(v0Var, d0.APK_MISSING, ""));
        }
    }

    public final void h(v0 v0Var) {
        if (!b()) {
            g(v0Var);
            return;
        }
        e eVarA = a();
        w wVar = eVarA.f61r;
        if (wVar == null) {
            u0 u0Var = (u0) eVarA.f52h.g();
            if (u0Var instanceof m0) {
                try {
                    Intent intentPrepare = VpnService.prepare(this.f81a);
                    if (intentPrepare == null) {
                        eVarA.c(new a0(true));
                        return;
                    } else if (k(new v(intentPrepare))) {
                        return;
                    }
                } catch (Throwable th) {
                }
            } else if ((u0Var instanceof j0) || (u0Var instanceof n0)) {
                if (Build.VERSION.SDK_INT < 26 || this.f81a.getPackageManager().canRequestPackageInstalls()) {
                    if (u0Var instanceof j0) {
                        eVarA.c(d.r.f182a);
                        return;
                    }
                } else if (k(new t(new Intent(this.f81a, (Class<?>) WidgetFragment.class)))) {
                    return;
                }
            } else if (u0Var instanceof l0) {
                Intent intent = eVarA.f62s;
                if (intent != null) {
                    eVarA.f62s = null;
                    if (k(new u(intent))) {
                        return;
                    }
                }
            } else if (u0Var instanceof k0) {
                try {
                    Iterator<PackageInstaller.SessionInfo> it = this.f81a.getPackageManager().getPackageInstaller().getMySessions().iterator();
                    while (it.hasNext()) {
                        if (it.next().isActive()) {
                            return;
                        }
                    }
                } catch (Throwable th2) {
                }
            }
        } else if (k(wVar)) {
            return;
        }
        f1 f1Var = eVarA.f54j;
        if (f1Var != null) {
            f1Var.k(null);
            eVarA.f54j = null;
        }
        f1 f1Var2 = eVarA.k;
        if (f1Var2 != null) {
            f1Var2.k(null);
            eVarA.k = null;
        }
        eVarA.f61r = null;
        eVarA.f62s = null;
        eVarA.f52h.h(q0.f181a);
        g(v0Var);
    }

    public final boolean k(w wVar) {
        Intent intent;
        int i2;
        if (wVar == null) {
            return false;
        }
        e eVarA = a();
        Activity activity = this.f81a;
        if (wVar instanceof v) {
            intent = ((v) wVar).f97a;
            i2 = 7201;
        } else if (wVar instanceof t) {
            intent = ((t) wVar).f95a;
            i2 = 7202;
        } else if (wVar instanceof u) {
            intent = ((u) wVar).f96a;
            i2 = 7203;
        } else {
            if (!(wVar instanceof s)) {
                return false;
            }
            intent = ((s) wVar).f94a;
            i2 = 7204;
        }
        eVarA.f61r = null;
        try {
            activity.startActivityForResult(intent, i2);
            return true;
        } catch (Throwable th) {
            Log.w("InstallCoordinator", "startActivityForResult failed", th);
            return false;
        }
    }
}
