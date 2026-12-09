package com.mygdx.screen.monopoly;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    public class a extends InputListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Group f61643a;

        public a(Group group) {
            this.f61643a = group;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            this.f61643a.addAction(Actions.alpha(0.0f, 0.4f));
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            this.f61643a.addAction(Actions.alpha(1.0f, 0.4f));
        }
    }

    public static void a(Group group, String str) {
        Actor image = new Image(q7.d.i().p("menu/atlas0/ui/popup_title2.png"));
        image.setPosition(465.5f, 1286.0f, 1);
        group.addActor(image);
        Label label = new Label(f9.c.b(str), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(2.0f);
        label.setAlignment(1);
        label.pack();
        label.setPosition(465.5f, ((image.getHeight() / 2.0f) + 1286.0f) - 20.0f, 2);
        group.addActor(label);
        group.addActor(new Image(q7.d.i().p("menu/atlas0/ui/popup_htp.png")));
    }

    public static void b(Group group, String str) {
        Label label = new Label(f9.c.b(str), new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setFontScale(0.8f);
        label.pack();
        if (label.getPrefWidth() > 700.0f) {
            label.setFontScale(560.0f / label.getPrefWidth());
        }
        label.setSize(700.0f, 70.0f);
        label.setPosition(115.0f, 1119.0f);
        group.addActor(label);
    }

    public static void c(Group group, float f10, float f11) {
        o7.a aVarB = k8.h.b("see_board", "btn_blue1", null);
        aVarB.setPosition(f10, f11);
        aVarB.addListener(new a(group));
        group.addActor(aVarB);
    }

    public static int d(MonopolyScreen monopolyScreen, com.badlogic.gdx.utils.b<f> bVar, int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < bVar.f33589b; i12++) {
            f fVar = bVar.get(i12);
            float f10 = 0.5f;
            float f11 = monopolyScreen.z1(i10).m(fVar) > 0.5f ? 2.0f : 1.0f;
            if (!fVar.f61620f) {
                f10 = f11;
            }
            i11 = (int) (i11 + (fVar.f61616b.f61576b * f10));
        }
        return i11;
    }

    public static void e(MonopolyScreen monopolyScreen, int i10, int i11, com.badlogic.gdx.utils.b<f> bVar, com.badlogic.gdx.utils.b<f> bVar2, int i12, int i13) {
        e eVarZ1 = monopolyScreen.z1(i10);
        e eVarZ2 = monopolyScreen.z1(i11);
        for (int i14 = 0; i14 < bVar.f33589b; i14++) {
            eVarZ1.f61593l.v(bVar.get(i14), true);
        }
        for (int i15 = 0; i15 < bVar2.f33589b; i15++) {
            eVarZ2.f61593l.v(bVar2.get(i15), true);
        }
        eVarZ1.h(bVar2);
        eVarZ2.h(bVar);
        if (i12 > 0) {
            eVarZ2.f(i12);
            eVarZ1.f(-i12);
        }
        if (i13 > 0) {
            eVarZ2.f(-i13);
            eVarZ1.f(i13);
        }
    }
}
