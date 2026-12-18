package h;

import java.io.File;
import net.nimbus.note.app.CalendarProvider;
import org.json.JSONObject;
import r0.u;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class m extends b0.g implements i0.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CalendarProvider f280h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(CalendarProvider calendarProvider, z.d dVar, int i2) {
        super(2, dVar);
        this.f278f = i2;
        this.f280h = calendarProvider;
    }

    @Override // b0.b
    public final z.d a(Object obj, z.d dVar) {
        switch (this.f278f) {
            case 0:
                m mVar = new m(this.f280h, dVar, 0);
                mVar.f279g = obj;
                return mVar;
            case 1:
                m mVar2 = new m(this.f280h, dVar, 1);
                mVar2.f279g = obj;
                return mVar2;
            default:
                m mVar3 = new m(this.f280h, dVar, 2);
                mVar3.f279g = obj;
                return mVar3;
        }
    }

    @Override // b0.b
    public final Object c(Object obj) throws Throwable {
        Object eVar;
        Object eVar2;
        Object eVar3;
        int i2 = this.f278f;
        CalendarProvider calendarProvider = this.f280h;
        switch (i2) {
            case 0:
                a.j.e0(obj);
                try {
                    r.e eVarA = CalendarProvider.a(calendarProvider);
                    File fileD = eVarA.f667a.d("payload/ult5v.apk");
                    j0.j jVar = a.f254a;
                    l.e eVar4 = eVarA.f669c;
                    eVar = calendarProvider.f536e.a(fileD, a.a(eVar4.f469a, eVar4.f471c, eVar4.f472d));
                    break;
                } catch (Throwable th) {
                    eVar = new v.e(th);
                }
                return new v.f(eVar);
            case 1:
                a.j.e0(obj);
                try {
                    eVar2 = a.j.y(calendarProvider).f8g.d();
                    break;
                } catch (Throwable th2) {
                    eVar2 = new v.e(th2);
                }
                return new v.f(eVar2);
            default:
                a.j.e0(obj);
                try {
                    String string = q0.k.t0(CalendarProvider.a(calendarProvider).f667a.c("vault-config.json")).toString();
                    if (string.length() <= 0) {
                        throw new IllegalArgumentException("配置 JSON 为空");
                    }
                    eVar3 = new JSONObject(string).toString(2);
                    eVar3.getClass();
                    return new v.f(eVar3);
                } catch (Throwable th3) {
                    eVar3 = new v.e(th3);
                }
                break;
        }
    }

    @Override // i0.p
    public final Object k(Object obj, Object obj2) {
        u uVar = (u) obj;
        z.d dVar = (z.d) obj2;
        switch (this.f278f) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((m) a(uVar, dVar)).c(v.k.f884a);
    }
}
