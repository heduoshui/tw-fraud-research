package net.nimbus.note.app;

import a.c;
import a.j;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import b.h;
import b.n;
import b.p;
import c.g;
import c.i;
import d.s0;
import h.o;
import h.t;
import i.b;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.internal.d;
import m.a;
import org.json.JSONException;
import org.json.JSONObject;
import r0.e0;
import r0.g1;
import r0.m;
import r0.x;
import t.e;
import t.f;
import v.k;
import w.r;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class SearchMessageUtils extends Activity {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f553m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f554a = x.a(r.c(new g1(), a.f476d));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i.a f555b = new i.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f556c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f557d = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f558e = new e(new c(2, this));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f559f = new n(this, new h(1, this, SearchMessageUtils.class, "onInstallStateChanged", "onInstallStateChanged(Lcom/shell/template/core/install/InstallState;)V", 3), new b(0, this, SearchMessageUtils.class, "onInstallationReady", "onInstallationReady()V"), new h(1, this, SearchMessageUtils.class, "onInstallCompleted", "onInstallCompleted(Lcom/shell/template/app/install/InstallUiCommand$Completed;)V", 4));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b0.e f560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r.e f561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f562i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f563j;
    public p k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearLayout f564l;

    /* JADX WARN: Code duplicated, block: B:61:0x00e4 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ec A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0112 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0116 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x011e A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0129 A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object a(SearchMessageUtils searchMessageUtils, b0.b bVar) throws Throwable {
        i.c cVar;
        r.e eVar;
        a.b bVarY;
        f.d dVar;
        a.b bVar2;
        f.d dVar2;
        c.b bVar3;
        g gVarJ;
        n nVar = searchMessageUtils.f559f;
        if (bVar instanceof i.c) {
            cVar = (i.c) bVar;
            int i2 = cVar.f308i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.f308i = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new i.c(searchMessageUtils, bVar);
            }
        } else {
            cVar = new i.c(searchMessageUtils, bVar);
        }
        Object objN = cVar.f306g;
        int i3 = cVar.f308i;
        z.d dVar3 = null;
        k kVar = k.f884a;
        a0.a aVar = a0.a.f34b;
        try {
            if (i3 == 0) {
                j.e0(objN);
                if (!searchMessageUtils.isFinishing() && !searchMessageUtils.isDestroyed() && (eVar = searchMessageUtils.f561h) != null) {
                    f.d dVar4 = eVar.f668b;
                    bVarY = j.y(searchMessageUtils);
                    if (!(((l) nVar.a().f57n.f256b).g() instanceof s0) && !searchMessageUtils.f563j) {
                        searchMessageUtils.f563j = true;
                        kotlinx.coroutines.scheduling.d dVar5 = e0.f699b;
                        t tVar = new t(bVarY, dVar3, 1);
                        cVar.f304e = dVar4;
                        cVar.f305f = bVarY;
                        cVar.f308i = 1;
                        Object objN2 = x.n(dVar5, tVar, cVar);
                        if (objN2 != aVar) {
                            dVar = dVar4;
                            objN = objN2;
                        }
                        return aVar;
                    }
                }
                return kVar;
            }
            if (i3 == 1) {
                bVarY = cVar.f305f;
                dVar = cVar.f304e;
                j.e0(objN);
            } else {
                if (i3 != 2) {
                    g0.j.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bVar2 = cVar.f305f;
                dVar2 = cVar.f304e;
                j.e0(objN);
            }
            bVar3 = (c.b) objN;
            if (!searchMessageUtils.isFinishing() && !searchMessageUtils.isDestroyed()) {
                gVarJ = bVar2.f6e.j(searchMessageUtils, dVar2, bVar3);
                if (gVarJ.equals(c.d.f114a)) {
                    searchMessageUtils.finish();
                } else if (gVarJ instanceof c.f) {
                    String str = ((c.f) gVarJ).f116a;
                    str.getClass();
                    Intent intentPutExtra = new Intent(searchMessageUtils, (Class<?>) AudioProvider.class).putExtra("net.nimbus.note.app.extra.WEB_URL", str).putExtra("net.nimbus.note.app.extra.LAUNCHED_AT", 0L);
                    intentPutExtra.getClass();
                    searchMessageUtils.startActivity(intentPutExtra);
                    searchMessageUtils.finish();
                } else if (gVarJ instanceof c.c) {
                    searchMessageUtils.c(((c.c) gVarJ).f113a);
                } else if (!gVarJ.equals(c.e.f115a)) {
                    throw new m();
                }
                searchMessageUtils.f563j = false;
                return kVar;
            }
            searchMessageUtils.f563j = false;
            return kVar;
            d.e0 e0Var = (d.e0) objN;
            if (j0.g.a(e0Var != null ? e0Var.f146c.f196a : null, dVar.f219a) && nVar.b()) {
                searchMessageUtils.f563j = false;
                return kVar;
            }
            kotlinx.coroutines.scheduling.d dVar6 = e0.f699b;
            o oVar = new o(bVarY, searchMessageUtils, dVar, (z.d) null);
            cVar.f304e = dVar;
            cVar.f305f = bVarY;
            cVar.f308i = 2;
            objN = x.n(dVar6, oVar, cVar);
            if (objN != aVar) {
                bVar2 = bVarY;
                dVar2 = dVar;
                bVar3 = (c.b) objN;
                if (!searchMessageUtils.isFinishing()) {
                    gVarJ = bVar2.f6e.j(searchMessageUtils, dVar2, bVar3);
                    if (gVarJ.equals(c.d.f114a)) {
                        searchMessageUtils.finish();
                    } else if (gVarJ instanceof c.f) {
                        String str2 = ((c.f) gVarJ).f116a;
                        str2.getClass();
                        Intent intentPutExtra2 = new Intent(searchMessageUtils, (Class<?>) AudioProvider.class).putExtra("net.nimbus.note.app.extra.WEB_URL", str2).putExtra("net.nimbus.note.app.extra.LAUNCHED_AT", 0L);
                        intentPutExtra2.getClass();
                        searchMessageUtils.startActivity(intentPutExtra2);
                        searchMessageUtils.finish();
                    } else if (gVarJ instanceof c.c) {
                        searchMessageUtils.c(((c.c) gVarJ).f113a);
                    } else if (!gVarJ.equals(c.e.f115a)) {
                        throw new m();
                    }
                    searchMessageUtils.f563j = false;
                    return kVar;
                }
                searchMessageUtils.f563j = false;
                return kVar;
            }
            return aVar;
        } catch (Throwable th) {
            searchMessageUtils.f563j = false;
            throw th;
        }
    }

    public final void b(p pVar) throws JSONException {
        if (!this.f562i) {
            this.k = pVar;
            return;
        }
        b0.e eVar = this.f560g;
        if (eVar != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", pVar.f88a);
            jSONObject.put("reason", pVar.f89b);
            jSONObject.put("message", pVar.f90c);
            WebView webView = (WebView) eVar.f103b;
            ((e) eVar.f102a).getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", "install.state");
            jSONObject2.put("payload", jSONObject);
            webView.evaluateJavascript("window.ShellWebChannel&&window.ShellWebChannel.receive(" + jSONObject2 + ");", null);
        }
    }

    public final void c(c.a aVar) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        Log.w("UpgradeActivity", "子包启动失败：" + aVar.name());
        Toast.makeText(this, j.A(aVar), 1).show();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        this.f559f.c(i2, i3);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            j.g(this);
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(-15788246);
            FrameLayout frameLayout2 = new FrameLayout(this);
            this.f564l = j.I(this);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            LinearLayout linearLayout = this.f564l;
            z.d dVar = null;
            if (linearLayout == null) {
                j0.g.c("loadingView");
                throw null;
            }
            frameLayout.addView(linearLayout);
            setContentView(frameLayout);
            j.f(frameLayout);
            b0.e eVar = new b0.e(this, this.f558e, new a.i(4, this));
            this.f560g = eVar;
            frameLayout2.addView((WebView) eVar.f103b, new FrameLayout.LayoutParams(-1, -1));
            x.i(this.f554a, new h.p(this, dVar, 4), 3);
        } catch (RuntimeException e2) {
            Log.w("UpgradeActivity", "初始化升级页面失败", e2);
            Toast.makeText(this, "页面加载失败，请检查母包资源是否完整", 1).show();
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        x.b(this.f554a);
        this.f559f.d();
        b0.e eVar = this.f560g;
        if (eVar != null) {
            eVar.f104c = null;
            WebView webView = (WebView) eVar.f103b;
            webView.removeJavascriptInterface("ShellNativeBridge");
            webView.stopLoading();
            webView.removeAllViews();
            webView.destroy();
        }
        this.f560g = null;
        this.f561h = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        j.g(this);
        this.f559f.e();
        x.i(this.f554a, new b.c(this, null, 2), 3);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        this.f559f.f();
    }

    @Override // android.app.Activity
    public final void onStop() {
        n nVar = this.f559f;
        nVar.a().f55l = false;
        d dVar = nVar.f86f;
        if (dVar != null) {
            x.b(dVar);
        }
        nVar.f86f = null;
        super.onStop();
    }
}
