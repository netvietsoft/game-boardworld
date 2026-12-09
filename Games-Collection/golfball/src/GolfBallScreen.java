package com.mygdx.screen.golfball;

import c8.a;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.mygdx.b;
import com.mygdx.screen.skillball.SkillBallScreen;
import q7.d;
import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class GolfBallScreen extends SkillBallScreen {
    public Group N;

    public GolfBallScreen(b bVar) {
        super(bVar);
    }

    @Override // com.mygdx.screen.skillball.SkillBallScreen
    public String X0() {
        return "games/golfball/atlas0/";
    }

    @Override // com.mygdx.screen.skillball.SkillBallScreen
    public Group Y0(SkillBallScreen.j jVar) {
        return this.N;
    }

    @Override // com.mygdx.screen.skillball.SkillBallScreen
    public void a1() {
        Image image = new Image(d.i().p(X0() + "board.png"));
        float width = image.getWidth();
        float height = image.getHeight();
        Group group = new Group();
        this.f61979w = group;
        group.setSize(width, height);
        this.f61979w.setTransform(false);
        Group group2 = this.f61979w;
        Touchable touchable = Touchable.disabled;
        group2.setTouchable(touchable);
        this.f61979w.setPosition(540.0f, 3810.0f, 2);
        this.f61978v.addActor(this.f61979w);
        image.setTouchable(touchable);
        this.f61979w.addActor(image);
        float x10 = this.f61979w.getX();
        float y10 = this.f61979w.getY();
        g1(this.f61981y.d(new BodyDef()), a.f27989a, x10, y10);
        g1(this.f61981y.d(new BodyDef()), a.f27990b, x10, y10);
        g1(this.f61981y.d(new BodyDef()), a.f27991c, x10, y10);
        z1();
        f1(this.f61981y.d(new BodyDef()), a.f27992d, x10 + this.N.getX(), y10 + this.N.getY(), false);
    }

    @Override // com.mygdx.screen.skillball.SkillBallScreen
    public boolean m1() {
        return true;
    }

    @Override // com.mygdx.screen.skillball.SkillBallScreen, com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "golfball", 3).show(this.f60784c);
    }

    public final void z1() {
        Group group = new Group();
        this.N = group;
        group.setSize(700.0f, 700.0f);
        this.N.setOrigin(1);
        Group group2 = this.N;
        Touchable touchable = Touchable.disabled;
        group2.setTouchable(touchable);
        this.N.setPosition(this.f61979w.getWidth() / 2.0f, this.f61979w.getHeight() - 220.0f, 2);
        this.f61979w.addActor(this.N);
        Image image = new Image(d.i().p(X0() + "spin_part.png"));
        image.setTouchable(touchable);
        this.N.addActor(image);
        this.N.addAction(Actions.forever(Actions.sequence(Actions.rotateTo(360.0f, 3.0f, com.badlogic.gdx.math.d.f33347a), Actions.rotateTo(0.0f))));
        int i10 = 0;
        while (true) {
            float[][] fArr = a.f27993e;
            if (i10 >= fArr.length) {
                return;
            }
            float[] fArr2 = fArr[i10];
            V0(this.N, (int) fArr2[2], fArr2[0], fArr2[1]);
            i10++;
        }
    }
}
