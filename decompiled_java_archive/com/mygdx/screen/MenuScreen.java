package com.mygdx.screen;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup;
import com.mygdx.AssetPackController;
import com.mygdx.screen.anquan.AnQuanScreen;
import com.mygdx.screen.backgammon.BgScreen;
import com.mygdx.screen.battleship.BattleShipScreen;
import com.mygdx.screen.bigcatch.BigCatchScreen;
import com.mygdx.screen.carrom.CarromScreen;
import com.mygdx.screen.chicken.ChickenScreen;
import com.mygdx.screen.connect4.Connect4Screen;
import com.mygdx.screen.crocodile.CrocodileScreen;
import com.mygdx.screen.crokinole.CrokinoleScreen;
import com.mygdx.screen.doubleshutter.DoubleShutterScreen;
import com.mygdx.screen.fishing.FishingScreen;
import com.mygdx.screen.gobblet.GobbletScreen;
import com.mygdx.screen.golfball.GolfBallScreen;
import com.mygdx.screen.hippo.HippoScreen;
import com.mygdx.screen.hockey.HockeyScreen;
import com.mygdx.screen.horserace.HorseRaceScreen;
import com.mygdx.screen.jack.JackScreen;
import com.mygdx.screen.liardice.LiarDiceScreen;
import com.mygdx.screen.ludo.LudoScreen;
import com.mygdx.screen.memocard.MemoCardScreen;
import com.mygdx.screen.memorycandy.MemoryCandyScreen;
import com.mygdx.screen.mole.MoleScreen;
import com.mygdx.screen.molesmash.MoleSmashScreen;
import com.mygdx.screen.monopoly.MonopolyScreen;
import com.mygdx.screen.morris.MensMorrisScreen;
import com.mygdx.screen.newton.NewtonScreen;
import com.mygdx.screen.oldmaid.OldMaidScreen;
import com.mygdx.screen.pengoloo.PengolooScreen;
import com.mygdx.screen.pirate.PirateScreen;
import com.mygdx.screen.pocky.PockyScreen;
import com.mygdx.screen.ponghauki.PonghaukiScreen;
import com.mygdx.screen.popcorn.PopCornScreen;
import com.mygdx.screen.popit.PopitScreen;
import com.mygdx.screen.popitmemory.PopitMemoryScreen;
import com.mygdx.screen.pushit.PushItScreen;
import com.mygdx.screen.shakebite.ShakeBiteScreen;
import com.mygdx.screen.shuffleboard.ShuffleBoardScreen;
import com.mygdx.screen.shutthebox.ShutTheBoxScreen;
import com.mygdx.screen.sittingturkey.SittingTurkeyScreen;
import com.mygdx.screen.six0.SixScreen;
import com.mygdx.screen.skillball.SkillBallScreen;
import com.mygdx.screen.slingpuck.SlingPuckScreen;
import com.mygdx.screen.snail.SnailScreen;
import com.mygdx.screen.snakeladder.SnakeLadderScreen;
import com.mygdx.screen.soccer.SoccerScreen;
import com.mygdx.screen.sorry.SorryScreen;
import com.mygdx.screen.tapatan.TapatanScreen;
import com.mygdx.screen.tiktaktoe.TiktaktoeScreen;
import com.mygdx.screen.trouble.TroubleScreen;
import com.mygdx.screen.woodenmemory.WoodenMemoryScreen;
import d3.k;
import r7.j;

/* JADX INFO: loaded from: classes5.dex */
public class MenuScreen extends com.mygdx.screen.a {
    public static final String[][] B = {new String[]{"crocodile", "pirate"}, new String[]{"tiktaktoe:bot", "gobblet:bot"}, new String[]{"connect4:bot", "popcorn"}, new String[]{"monopoly:bot", "memorycandy"}, new String[]{"snakeladder:bot", "molesmash"}, new String[]{"hockey", "popit"}, new String[]{"liardice:bot", "memocard"}, new String[]{"battleship:bot", "oldmaid"}, new String[]{"ludo:bot", "soccer"}, new String[]{"slingpuck", "carrom"}, new String[]{"anquan:bot", "trouble:bot"}, new String[]{"pushit", "shutthebox"}, new String[]{"sorry:bot", "backgammon:bot"}, new String[]{"tapatan:bot", "ponghauki:bot"}, new String[]{"horserace", "pengoloo:bot"}, new String[]{"crokinole", "morris:bot"}, new String[]{"woodenmemory:bot", "sittingturkey:bot"}, new String[]{"hippo:new", "chicken:new"}, new String[]{"skillball:new", "golfball:new"}, new String[]{"shuffleboard:new", "pocky:new"}, new String[]{"newton:bot:new", "doubleshutter:new"}, new String[]{"shakebite:new", "jack:new"}, new String[]{"snail:new", "popitmemory:new"}, new String[]{"mole:new", "fishing:new"}, new String[]{"six0:new", "bigcatch:new"}};
    public static final Color C = Color.valueOf("666666ff");
    public static float D;
    public int A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f60753v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<i> f60754w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f60755x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ScrollPane f60756y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f60757z;

    public class a extends WidgetGroup {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f60758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f60759b;

        public a(float f10, float f11) {
            this.f60758a = f10;
            this.f60759b = f11;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
        public float getPrefHeight() {
            return this.f60759b;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
        public float getPrefWidth() {
            return this.f60758a;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.utils.Cullable
        public void setCullingArea(Rectangle rectangle) {
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f60761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f60762b;

        public b(String str, boolean z10) {
            this.f60761a = str;
            this.f60762b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            MenuScreen.this.O0(this.f60761a, this.f60762b);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MenuScreen.this.Q0();
        }
    }

    public class d implements f9.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f60765a;

        public d(String str) {
            this.f60765a = str;
        }

        @Override // f9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(String str) {
            MenuScreen.this.f60782a.j(str);
            MenuScreen.this.P0(this.f60765a);
        }
    }

    public class e implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MenuScreen.this.f60782a.e(new MenuScreen(MenuScreen.this.f60782a));
            }
        }

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new r7.g(MenuScreen.this.f60783b.i(), MenuScreen.this.f60783b.h(), new a()).show(MenuScreen.this.f60784c);
        }
    }

    public class f implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MenuScreen.this.M0();
            }
        }

        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new j(MenuScreen.this.f60783b.i(), MenuScreen.this.f60783b.h(), MenuScreen.this.f60782a, new a()).show(MenuScreen.this.f60784c);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new r7.h(MenuScreen.this.f60783b.i(), MenuScreen.this.f60783b.h(), MenuScreen.this.f60782a.f60721b).show(MenuScreen.this.f60784c);
        }
    }

    public class h extends InputListener {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d3.g.f64387a.d();
            }
        }

        public h() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean keyDown(InputEvent inputEvent, int i10) {
            if (i10 != 4 && i10 != 111) {
                return false;
            }
            new r7.a(MenuScreen.this.f60783b.i(), MenuScreen.this.f60783b.h(), new a()).show(MenuScreen.this.f60784c);
            return true;
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Image f60774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Image f60775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Label f60776c;

        public i(Image image, Image image2, Label label) {
            this.f60774a = image;
            this.f60775b = image2;
            this.f60776c = label;
        }
    }

    public MenuScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f60754w = new com.badlogic.gdx.utils.b<>();
        this.A = -1;
    }

    public static String A0(String str) {
        return "atlas/" + str + "0.atlas";
    }

    private void B0() {
        d3.g.f64390d.n(4, true);
        this.f60784c.addListener(new h());
    }

    public final void C0(float f10, float f11) {
        n nVarP = q7.d.i().p("menu/texture/bg_menu.jpg");
        Image image = new Image(nVarP);
        float fMax = Math.max(f10 / nVarP.c(), f11 / nVarP.b());
        image.setSize(nVarP.c() * fMax, nVarP.b() * fMax);
        image.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        this.f60784c.addActor(image);
    }

    public final o7.a D0(String str, float f10) {
        String[] strArrSplit = str.split(":");
        boolean z10 = false;
        String str2 = strArrSplit[0];
        boolean z11 = false;
        for (int i10 = 1; i10 < strArrSplit.length; i10++) {
            if ("bot".equals(strArrSplit[i10])) {
                z11 = true;
            }
            if ("new".equals(strArrSplit[i10])) {
                z10 = true;
            }
        }
        n nVarL0 = L0(str2, z10);
        float fC = nVarL0.c();
        float fB = nVarL0.b();
        o7.a aVar = new o7.a(nVarL0, fC, fB, new b(str2, z11));
        aVar.setPosition(f10, 100.0f, 4);
        if (z10) {
            Image image = new Image(q7.d.i().p("menu/atlas0/new_icon.png"));
            image.setPosition(fC, fB, 1);
            image.setTouchable(Touchable.disabled);
            image.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.4f, 0.4f), Actions.alpha(1.0f, 0.4f))));
            aVar.addActor(image);
        }
        if (N0(str2)) {
            this.f60755x++;
            y0(aVar, fC, fB);
        }
        return aVar;
    }

    public final o7.a E0(String str, Runnable runnable) {
        o7.a aVar = new o7.a(q7.d.i().p("menu/atlas0/ui/btn/btn_red2.png"), 144.0f, 145.0f, runnable);
        Image image = new Image(q7.d.i().p(str));
        image.setPosition(72.0f, 72.5f, 1);
        image.setTouchable(Touchable.disabled);
        aVar.addActor(image);
        return aVar;
    }

    public final void F0(float f10, float f11) {
        o7.a aVarE0 = E0("menu/atlas0/ui/ui_language.png", new e());
        aVarE0.setPosition(f10 - 10.0f, f11 - 10.0f, 18);
        this.f60784c.addActor(aVarE0);
    }

    public final void G0(float f10, float f11) {
        n nVarP = q7.d.i().p("menu/atlas0/menu/ui_moregames.png");
        o7.a aVar = new o7.a(nVarP, nVarP.c(), nVarP.b(), new g());
        aVar.setPosition(f10 - 10.0f, f11 - 400.0f, 18);
        this.f60784c.addActor(aVar);
    }

    public final void H0(float f10, float f11) {
        if (this.f60782a.f60721b.b() || this.f60782a.f60722c.a("pack1") || d3.g.f64387a.l("game_settings").a("no_ad", false)) {
            return;
        }
        n nVarP = q7.d.i().p("menu/atlas0/menu/ui_noads.png");
        o7.a aVar = new o7.a(nVarP, nVarP.c(), nVarP.b(), new f());
        aVar.setName("btNoAd");
        aVar.setPosition(f10 - 10.0f, f11 - 200.0f, 18);
        this.f60784c.addActor(aVar);
    }

    public final void I0(float f10, float f11) {
        int length = B.length;
        float f12 = (length * 185.0f) + ((length - 1) * 300.0f);
        float f13 = 1200.0f + f12;
        a aVar = new a(f10, f13);
        aVar.setSize(f10, f13);
        for (int i10 = 0; i10 < length; i10++) {
            String[] strArr = B[i10];
            Group groupJ0 = J0(strArr[0], strArr[1]);
            groupJ0.setPosition((f10 - 1080.0f) / 2.0f, (f12 - 185.0f) - (i10 * 485.0f));
            aVar.addActor(groupJ0);
        }
        o7.i iVar = new o7.i(q7.d.i().r("first/spine/logo/Logo.atlas", "first/spine/logo/Logo.skel"), BuildConfig.FLAVOR, "animation");
        iVar.setPosition(f10 / 2.0f, f13 - 700.0f);
        aVar.addActor(iVar);
        ScrollPane scrollPane = new ScrollPane(aVar);
        this.f60756y = scrollPane;
        scrollPane.setSize(f10, f11 - 200.0f);
        this.f60756y.setPosition(0.0f, 200.0f);
        this.f60756y.setScrollingDisabled(true, false);
        this.f60756y.setFadeScrollBars(true);
        this.f60784c.addActor(this.f60756y);
        this.f60756y.layout();
        ScrollPane scrollPane2 = this.f60756y;
        scrollPane2.setScrollY(Math.min(D, scrollPane2.getMaxY()));
        this.f60756y.updateVisualScroll();
    }

    public final Group J0(String str, String str2) {
        Group group = new Group();
        group.setSize(1080.0f, 185.0f);
        group.setTransform(false);
        group.addActor(new Image(q7.d.i().p("menu/atlas0/menu/shelf.png")));
        group.addActor(D0(str, 300.0f));
        group.addActor(D0(str2, 780.0f));
        return group;
    }

    public final void K0(float f10) {
        o7.h hVar = new o7.h();
        hVar.setPosition(10.0f, f10 - 10.0f, 10);
        this.f60784c.addActor(hVar);
    }

    public final n L0(String str, boolean z10) {
        String str2;
        String str3;
        if (z10) {
            str2 = "menu/atlas0/menu/icons/new/icon_" + str + ".png";
        } else {
            str2 = "menu/atlas0/menu/icons/icon_" + str + ".png";
        }
        if (z10) {
            str3 = "menu/atlas0/menu/icons/icon_" + str + ".png";
        } else {
            str3 = "menu/atlas0/menu/icons/new/icon_" + str + ".png";
        }
        return q7.d.i().g(str2) ? q7.d.i().p(str2) : q7.d.i().p(str3);
    }

    public final void M0() {
        Actor actorFindActor = this.f60784c.getRoot().findActor("btNoAd");
        if (actorFindActor != null) {
            actorFindActor.setVisible(false);
        }
    }

    public final boolean N0(String str) {
        return !this.f60753v && q7.g.c(A0(str));
    }

    public final void O0(String str, boolean z10) {
        if (this.f60753v && z0(str)) {
            this.f60753v = this.f60782a.l() && !z0(str);
        }
        f9.f.a("game_click", "game_name", str, "locked", String.valueOf(N0(str)), "bot_mode", String.valueOf(z10));
        if (N0(str)) {
            this.f60782a.f60726g.x();
            new r7.b(this.f60783b.i(), this.f60783b.h(), this.f60782a.f60726g, this.f60755x, new c()).show(this.f60784c);
        } else if (z10) {
            new r7.d(this.f60783b.i(), this.f60783b.h(), new d(str)).show(this.f60784c);
        } else {
            this.f60782a.j("2player");
            P0(str);
        }
    }

    public final void P0(String str) {
        if ("crocodile".equals(str)) {
            this.f60782a.e(new CrocodileScreen(this.f60782a));
            return;
        }
        if ("pirate".equals(str)) {
            this.f60782a.e(new PirateScreen(this.f60782a));
            return;
        }
        if ("tiktaktoe".equals(str)) {
            com.mygdx.b bVar = this.f60782a;
            bVar.e(new TiktaktoeScreen(bVar));
            return;
        }
        if ("gobblet".equals(str)) {
            this.f60782a.e(new GobbletScreen(this.f60782a));
            return;
        }
        if ("connect4".equals(str)) {
            com.mygdx.b bVar2 = this.f60782a;
            bVar2.e(new Connect4Screen(bVar2));
            return;
        }
        if ("popcorn".equals(str)) {
            this.f60782a.e(new PopCornScreen(this.f60782a));
            return;
        }
        if ("memorycandy".equals(str)) {
            com.mygdx.b bVar3 = this.f60782a;
            bVar3.e(new MemoryCandyScreen(bVar3));
            return;
        }
        if ("monopoly".equals(str)) {
            this.f60782a.e(new MonopolyScreen(this.f60782a));
            return;
        }
        if ("snakeladder".equals(str)) {
            this.f60782a.e(new SnakeLadderScreen(this.f60782a));
            return;
        }
        if ("molesmash".equals(str)) {
            this.f60782a.e(new MoleSmashScreen(this.f60782a));
            return;
        }
        if ("hockey".equals(str)) {
            this.f60782a.e(new HockeyScreen(this.f60782a));
            return;
        }
        if ("popit".equals(str)) {
            this.f60782a.e(new PopitScreen(this.f60782a));
            return;
        }
        if ("liardice".equals(str)) {
            com.mygdx.b bVar4 = this.f60782a;
            bVar4.e(new LiarDiceScreen(bVar4));
            return;
        }
        if ("memocard".equals(str)) {
            com.mygdx.b bVar5 = this.f60782a;
            bVar5.e(new MemoCardScreen(bVar5));
            return;
        }
        if ("battleship".equals(str)) {
            com.mygdx.b bVar6 = this.f60782a;
            bVar6.e(new BattleShipScreen(bVar6));
            return;
        }
        if ("oldmaid".equals(str)) {
            com.mygdx.b bVar7 = this.f60782a;
            bVar7.e(new OldMaidScreen(bVar7));
            return;
        }
        if ("ludo".equals(str)) {
            this.f60782a.e(new LudoScreen(this.f60782a));
            return;
        }
        if ("soccer".equals(str)) {
            this.f60782a.e(new SoccerScreen(this.f60782a));
            return;
        }
        if ("slingpuck".equals(str)) {
            this.f60782a.e(new SlingPuckScreen(this.f60782a));
            return;
        }
        if ("carrom".equals(str)) {
            this.f60782a.e(new CarromScreen(this.f60782a));
            return;
        }
        if ("anquan".equals(str)) {
            this.f60782a.e(new AnQuanScreen(this.f60782a));
            return;
        }
        if ("trouble".equals(str)) {
            com.mygdx.b bVar8 = this.f60782a;
            bVar8.e(new TroubleScreen(bVar8));
            return;
        }
        if ("pushit".equals(str)) {
            this.f60782a.e(new PushItScreen(this.f60782a));
            return;
        }
        if ("shutthebox".equals(str)) {
            com.mygdx.b bVar9 = this.f60782a;
            bVar9.e(new ShutTheBoxScreen(bVar9));
            return;
        }
        if ("sorry".equals(str)) {
            com.mygdx.b bVar10 = this.f60782a;
            bVar10.e(new SorryScreen(bVar10));
            return;
        }
        if ("backgammon".equals(str)) {
            this.f60782a.e(new BgScreen(this.f60782a));
            return;
        }
        if ("tapatan".equals(str)) {
            this.f60782a.e(new TapatanScreen(this.f60782a));
            return;
        }
        if ("ponghauki".equals(str)) {
            this.f60782a.e(new PonghaukiScreen(this.f60782a));
            return;
        }
        if ("horserace".equals(str)) {
            this.f60782a.e(new HorseRaceScreen(this.f60782a));
            return;
        }
        if ("pengoloo".equals(str)) {
            this.f60782a.e(new PengolooScreen(this.f60782a));
            return;
        }
        if ("crokinole".equals(str)) {
            this.f60782a.e(new CrokinoleScreen(this.f60782a));
            return;
        }
        if ("morris".equals(str)) {
            this.f60782a.e(new MensMorrisScreen(this.f60782a));
            return;
        }
        if ("woodenmemory".equals(str)) {
            this.f60782a.e(new WoodenMemoryScreen(this.f60782a));
            return;
        }
        if ("sittingturkey".equals(str)) {
            this.f60782a.e(new SittingTurkeyScreen(this.f60782a));
            return;
        }
        if ("hippo".equals(str)) {
            this.f60782a.e(new HippoScreen(this.f60782a));
            return;
        }
        if ("chicken".equals(str)) {
            this.f60782a.e(new ChickenScreen(this.f60782a));
            return;
        }
        if ("skillball".equals(str)) {
            com.mygdx.b bVar11 = this.f60782a;
            bVar11.e(new SkillBallScreen(bVar11));
            return;
        }
        if ("golfball".equals(str)) {
            com.mygdx.b bVar12 = this.f60782a;
            bVar12.e(new GolfBallScreen(bVar12));
            return;
        }
        if ("shuffleboard".equals(str)) {
            com.mygdx.b bVar13 = this.f60782a;
            bVar13.e(new ShuffleBoardScreen(bVar13));
            return;
        }
        if ("pocky".equals(str)) {
            this.f60782a.e(new PockyScreen(this.f60782a));
            return;
        }
        if ("newton".equals(str)) {
            com.mygdx.b bVar14 = this.f60782a;
            bVar14.e(new NewtonScreen(bVar14));
            return;
        }
        if ("doubleshutter".equals(str)) {
            com.mygdx.b bVar15 = this.f60782a;
            bVar15.e(new DoubleShutterScreen(bVar15));
            return;
        }
        if ("shakebite".equals(str)) {
            this.f60782a.e(new ShakeBiteScreen(this.f60782a));
            return;
        }
        if ("jack".equals(str)) {
            this.f60782a.e(new JackScreen(this.f60782a));
            return;
        }
        if ("snail".equals(str)) {
            this.f60782a.e(new SnailScreen(this.f60782a));
            return;
        }
        if ("popitmemory".equals(str)) {
            this.f60782a.e(new PopitMemoryScreen(this.f60782a));
            return;
        }
        if ("mole".equals(str)) {
            this.f60782a.e(new MoleScreen(this.f60782a));
            return;
        }
        if ("fishing".equals(str)) {
            this.f60782a.e(new FishingScreen(this.f60782a));
            return;
        }
        if ("six0".equals(str)) {
            com.mygdx.b bVar16 = this.f60782a;
            bVar16.e(new SixScreen(bVar16));
        } else {
            if ("bigcatch".equals(str)) {
                this.f60782a.e(new BigCatchScreen(this.f60782a));
                return;
            }
            n0(str.toUpperCase() + " - COMING SOON!");
        }
    }

    public final void Q0() {
        if (this.f60782a.l()) {
            this.f60753v = true;
            com.badlogic.gdx.utils.b.C0105b<i> it = this.f60754w.iterator();
            while (it.hasNext()) {
                i next = it.next();
                next.f60774a.setColor(Color.WHITE);
                next.f60775b.remove();
                next.f60776c.remove();
            }
            this.f60754w.clear();
            this.f60755x = 0;
            n0(f9.c.b("pack_ready"));
        }
    }

    public final void R0() {
        AssetPackController.State state = this.f60782a.f60726g.getState();
        boolean z10 = state == AssetPackController.State.DOWNLOADING || state == AssetPackController.State.PENDING;
        if (z10 != this.f60757z || (z10 && this.f60782a.f60726g.v() != this.A)) {
            this.f60757z = z10;
            this.A = this.f60782a.f60726g.v();
            com.badlogic.gdx.utils.b.C0105b<i> it = this.f60754w.iterator();
            while (it.hasNext()) {
                i next = it.next();
                next.f60774a.setColor(z10 ? C : Color.WHITE);
                next.f60775b.setVisible(!z10);
                next.f60776c.setVisible(z10);
                if (z10) {
                    next.f60776c.setText(this.A + "%");
                }
            }
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    @Override // com.mygdx.screen.a
    public void c0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        this.f60753v = this.f60782a.l();
        r7.e.f70585g = 5;
        C0(fI, fH);
        f9.d.b("menu/music/music.mp3");
        I0(fI, fH);
        K0(fH);
        F0(fI, fH);
        H0(fI, fH);
        G0(fI, fH);
        B0();
        f9.f.a("menu_show", "pack_ready", String.valueOf(this.f60753v), "locked_count", Integer.valueOf(this.f60755x));
    }

    @Override // com.mygdx.screen.a, d3.l
    public void e(float f10) {
        if (!this.f60753v && this.f60782a.f60726g.getState() == AssetPackController.State.READY) {
            Q0();
        }
        if (!this.f60753v) {
            R0();
        }
        super.e(f10);
    }

    @Override // com.mygdx.screen.a
    public void h0() {
        k kVarL = d3.g.f64387a.l("game_settings");
        if (!kVarL.a("need_show_rate", false) || kVarL.a("rated", false)) {
            return;
        }
        kVarL.putBoolean("need_show_rate", false);
        kVarL.flush();
        new r7.i(this.f60783b.i(), this.f60783b.h(), this.f60782a).show(this.f60784c);
    }

    @Override // com.mygdx.screen.a, d3.l
    public void hide() {
        ScrollPane scrollPane = this.f60756y;
        if (scrollPane != null) {
            D = scrollPane.getScrollY();
        }
        super.hide();
    }

    public final void y0(o7.a aVar, float f10, float f11) {
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/ui_download.png"));
        image.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        aVar.addActor(image);
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setSize(f10, f11);
        label.setAlignment(1);
        label.setTouchable(touchable);
        label.setVisible(false);
        aVar.addActor(label);
        this.f60754w.a(new i(aVar.I(), image, label));
    }

    public final boolean z0(String str) {
        String strA0 = A0(str);
        return q7.g.c(strA0) && !q7.g.a(strA0).c();
    }
}
