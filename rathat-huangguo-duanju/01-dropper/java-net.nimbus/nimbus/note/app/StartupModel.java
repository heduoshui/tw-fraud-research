package net.nimbus.note.app;

import a.c;
import a.f;
import a.h;
import a.j;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.Toast;
import b0.b;
import c.g;
import kotlinx.coroutines.internal.d;
import m.a;
import r.e;
import r0.e0;
import r0.g1;
import r0.m;
import r0.x;
import v.k;
import w.r;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class StartupModel extends Activity {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f583d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f584a = x.a(r.c(new g1(), a.f476d));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f585b = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f586c;

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v9, types: [long] */
    public static final Object a(StartupModel startupModel, e eVar, b bVar) throws Throwable {
        a.d dVar;
        StringBuilder sb;
        long jElapsedRealtime;
        long j2 = startupModel.f585b;
        if (bVar instanceof a.d) {
            dVar = (a.d) bVar;
            int i2 = dVar.f17g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.f17g = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new a.d(startupModel, bVar);
            }
        } else {
            dVar = new a.d(startupModel, bVar);
        }
        Object obj = dVar.f15e;
        int i3 = dVar.f17g;
        k kVar = k.f884a;
        try {
            if (i3 == 0) {
                j.e0(obj);
                if (startupModel.f586c || startupModel.isFinishing() || startupModel.isDestroyed()) {
                    return kVar;
                }
                startupModel.f586c = true;
                dVar.f17g = 1;
                Object objC = startupModel.c(eVar, dVar);
                a0.a aVar = a0.a.f34b;
                if (objC == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 1) {
                    g0.j.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j.e0(obj);
            }
            startupModel = SystemClock.elapsedRealtime() - j2;
            jElapsedRealtime = startupModel;
            sb = new StringBuilder("路由结束，距页面创建 ");
        } catch (Exception e2) {
            Log.w("LaunchRouterActivity", "启动路由失败", e2);
            startupModel.b(c.a.f110d);
            startupModel.startActivity(new Intent(startupModel, (Class<?>) SearchMessageUtils.class).addFlags(276824064));
            startupModel.finishAndRemoveTask();
            jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
            sb = new StringBuilder("路由结束，距页面创建 ");
        } finally {
            Log.i("LaunchRouterActivity", "路由结束，距页面创建 " + (SystemClock.elapsedRealtime() - j2) + "ms");
        }
        sb.append(jElapsedRealtime);
        sb.append("ms");
        String string = sb.toString();
        return kVar;
    }

    public final void b(c.a aVar) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        Log.w("LaunchRouterActivity", "子包启动失败：" + aVar.name());
        Toast.makeText(this, j.A(aVar), 1).show();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(e eVar, b bVar) throws Throwable {
        a.e eVar2;
        f.d dVar;
        a.b bVar2;
        if (bVar instanceof a.e) {
            eVar2 = (a.e) bVar;
            int i2 = eVar2.f22i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eVar2.f22i = i2 - Integer.MIN_VALUE;
            } else {
                eVar2 = new a.e(this, bVar);
            }
        } else {
            eVar2 = new a.e(this, bVar);
        }
        Object obj = eVar2.f20g;
        int i3 = eVar2.f22i;
        z.d dVar2 = null;
        if (i3 == 0) {
            j.e0(obj);
            f.d dVar3 = eVar != null ? eVar.f668b : null;
            a.b bVarY = j.y(this);
            kotlinx.coroutines.scheduling.d dVar4 = e0.f699b;
            f fVar = new f(this, dVar3, dVar2, 0);
            eVar2.f18e = dVar3;
            eVar2.f19f = bVarY;
            eVar2.f22i = 1;
            Object objN = x.n(dVar4, fVar, eVar2);
            a0.a aVar = a0.a.f34b;
            if (objN == aVar) {
                return aVar;
            }
            dVar = dVar3;
            bVar2 = bVarY;
            obj = objN;
        } else {
            if (i3 != 1) {
                g0.j.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bVar2 = eVar2.f19f;
            dVar = eVar2.f18e;
            j.e0(obj);
        }
        h hVar = (h) obj;
        boolean zIsFinishing = isFinishing();
        k kVar = k.f884a;
        if (!zIsFinishing && !isDestroyed()) {
            d.e0 e0Var = hVar.f29a;
            boolean z2 = hVar.f30b;
            if ((e0Var != null ? e0Var.f146c.f199d : null) == d.a.STAY_ON_PAGE) {
                if (z2) {
                    n.e.b(bVar2.f12l, e0Var, null, 6);
                }
                startActivity(new Intent(this, (Class<?>) CalendarProvider.class));
                finishAndRemoveTask();
                return kVar;
            }
            if (e0Var == null || !z2 || !n.e.b(bVar2.f12l, e0Var, new c(0, this), 2)) {
                c.b bVar3 = hVar.f31c;
                if (dVar == null || bVar3 == null) {
                    startActivity(new Intent(this, (Class<?>) SearchMessageUtils.class).addFlags(276824064));
                    finishAndRemoveTask();
                } else {
                    g gVarJ = bVar2.f6e.j(this, dVar, bVar3);
                    if (!gVarJ.equals(c.d.f114a)) {
                        if (gVarJ instanceof c.f) {
                            String str = ((c.f) gVarJ).f116a;
                            str.getClass();
                            Intent intentPutExtra = new Intent(this, (Class<?>) AudioProvider.class).putExtra("net.nimbus.note.app.extra.WEB_URL", str).putExtra("net.nimbus.note.app.extra.LAUNCHED_AT", this.f585b);
                            intentPutExtra.getClass();
                            startActivity(intentPutExtra.addFlags(276824064));
                            finishAndRemoveTask();
                            return kVar;
                        }
                        if (gVarJ instanceof c.c) {
                            b(((c.c) gVarJ).f113a);
                        } else if (!gVarJ.equals(c.e.f115a)) {
                            throw new m();
                        }
                        startActivity(new Intent(this, (Class<?>) SearchMessageUtils.class).addFlags(276824064));
                        finishAndRemoveTask();
                    }
                }
            }
        }
        return kVar;
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j.g(this);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-15788246);
        frameLayout.addView(j.I(this));
        setContentView(frameLayout);
        j.f(frameLayout);
        x.i(this.f584a, new a.g(this, null), 3);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        x.b(this.f584a);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        j.g(this);
    }
}
