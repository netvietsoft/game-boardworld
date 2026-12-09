package d3;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f64386a;

    public l a() {
        return this.f64386a;
    }

    @Override // d3.c
    public void b(int i10, int i11) {
        l lVar = this.f64386a;
        if (lVar != null) {
            lVar.b(i10, i11);
        }
    }

    @Override // d3.c
    public void d() {
        l lVar = this.f64386a;
        if (lVar != null) {
            lVar.e(g.f64388b.e());
        }
    }

    @Override // d3.c
    public void dispose() {
        l lVar = this.f64386a;
        if (lVar != null) {
            lVar.hide();
        }
    }

    public void e(l lVar) {
        l lVar2 = this.f64386a;
        if (lVar2 != null) {
            lVar2.hide();
        }
        this.f64386a = lVar;
        if (lVar != null) {
            lVar.show();
            this.f64386a.b(g.f64388b.getWidth(), g.f64388b.getHeight());
        }
    }

    @Override // d3.c
    public void pause() {
        l lVar = this.f64386a;
        if (lVar != null) {
            lVar.pause();
        }
    }

    @Override // d3.c
    public void resume() {
        l lVar = this.f64386a;
        if (lVar != null) {
            lVar.resume();
        }
    }
}
