-- ============================================================================
-- BOARD WORLD v1.65 (com.boardworld) — DEMO DATABASE SCHEMA & SEED DATA
-- Generated from 100% decompiled sources (classes5.dex & resources/assets/)
-- ============================================================================

PRAGMA foreign_keys = ON;

DROP TABLE IF EXISTS match_history;
DROP TABLE IF EXISTS shared_preferences_state;
DROP TABLE IF EXISTS cross_promo_apps;
DROP TABLE IF EXISTS iap_products;
DROP TABLE IF EXISTS ad_placements;
DROP TABLE IF EXISTS ai_algorithms;
DROP TABLE IF EXISTS games_catalog;

-- 1. Table: games_catalog (All 50 Mini-Games from MenuScreen.B)
CREATE TABLE games_catalog (
    game_index INTEGER PRIMARY KEY,
    shelf_row INTEGER NOT NULL,
    shelf_col INTEGER NOT NULL,
    game_id TEXT NOT NULL UNIQUE,
    raw_menu_entry TEXT NOT NULL,
    name_vi TEXT NOT NULL,
    name_en TEXT NOT NULL,
    screen_class TEXT NOT NULL,
    delivery_pack TEXT NOT NULL CHECK(delivery_pack IN ('base_apk', 'pad_pack0')),
    has_bot INTEGER NOT NULL DEFAULT 0,
    is_new INTEGER NOT NULL DEFAULT 0,
    min_players INTEGER NOT NULL DEFAULT 1,
    max_players INTEGER NOT NULL DEFAULT 2,
    physics_type TEXT NOT NULL,
    atlas_path TEXT NOT NULL
);

INSERT INTO games_catalog VALUES
(1,1,1,'crocodile','crocodile','Cá Sấu Cắn Tay','Crocodile Dentist','com.mygdx.screen.crocodile.CrocodileScreen','base_apk',0,0,1,4,'Scene2D','atlas/crocodile0.atlas'),
(2,1,2,'pirate','pirate','Đâm Hải Tặc','Pirate Pop-up','com.mygdx.screen.pirate.PirateScreen','base_apk',0,0,1,4,'PolygonMask','atlas/pirate0.atlas'),
(3,2,1,'tiktaktoe','tiktaktoe:bot','Cờ Caro (Tic Tac Toe)','Tic Tac Toe','com.mygdx.screen.tiktaktoe.TiktaktoeScreen','base_apk',1,0,1,2,'GridLogic','atlas/tiktaktoe0.atlas'),
(4,2,2,'gobblet','gobblet:bot','Cờ Búp Bê Gobblet','Gobblet Gobblers','com.mygdx.screen.gobblet.GobbletScreen','base_apk',1,0,1,2,'StackGridLogic','atlas/gobblet0.atlas'),
(5,3,1,'connect4','connect4:bot','Thả Đĩa Connect 4','Connect 4','com.mygdx.screen.connect4.Connect4Screen','base_apk',1,0,1,2,'GravityGrid','atlas/connect40.atlas'),
(6,3,2,'popcorn','popcorn','Hứng Bỏng Ngô','Popcorn Catch','com.mygdx.screen.popcorn.PopCornScreen','base_apk',0,0,1,4,'Custom2DPhysics','atlas/popcorn0.atlas'),
(7,4,1,'monopoly','monopoly:bot','Cờ Tỷ Phú','Monopoly','com.mygdx.screen.monopoly.MonopolyScreen','pad_pack0',1,0,1,4,'BoardEconomy','atlas/monopoly0.atlas'),
(8,4,2,'memorycandy','memorycandy','Lật Kẹo Trí Nhớ','Memory Candy','com.mygdx.screen.memorycandy.MemoryCandyScreen','pad_pack0',0,0,2,2,'CardMemory','atlas/memorycandy0.atlas'),
(9,5,1,'snakeladder','snakeladder:bot','Cờ Rắn Leo Thang','Snakes & Ladders','com.mygdx.screen.snakeladder.SnakeLadderScreen','pad_pack0',1,0,1,4,'BoardRace','atlas/snakeladder0.atlas'),
(10,5,2,'molesmash','molesmash','Đập Mèo Phát Sáng','Mole Smash','com.mygdx.screen.molesmash.MoleSmashScreen','pad_pack0',0,0,2,2,'ReflexTimer','atlas/molesmash0.atlas'),
(11,6,1,'hockey','hockey','Khúc Côn Cầu Bàn','Air Hockey','com.mygdx.screen.hockey.HockeyScreen','pad_pack0',0,0,2,2,'Box2D','atlas/hockey0.atlas'),
(12,6,2,'popit','popit','Bấm Bóng Pop It','Pop It Dice','com.mygdx.screen.popit.PopitScreen','pad_pack0',0,0,2,2,'DiceGrid','atlas/popit0.atlas'),
(13,7,1,'liardice','liardice:bot','Xúc Xắc Nói Dối','Liar''s Dice','com.mygdx.screen.liardice.LiarDiceScreen','pad_pack0',1,0,1,4,'BluffBidding','atlas/liardice0.atlas'),
(14,7,2,'memocard','memocard','Lật Thẻ Bài','Memory Card','com.mygdx.screen.memocard.MemoCardScreen','pad_pack0',0,0,2,2,'CardMemory','atlas/memocard0.atlas'),
(15,8,1,'battleship','battleship:bot','Bắn Tàu Chiến','Battleship','com.mygdx.screen.battleship.BattleShipScreen','pad_pack0',1,0,1,2,'GridStrategy','atlas/battleship0.atlas'),
(16,8,2,'oldmaid','oldmaid','Bài Rút Joker','Old Maid','com.mygdx.screen.oldmaid.OldMaidScreen','pad_pack0',0,0,2,4,'CardMatching','atlas/oldmaid0.atlas'),
(17,9,1,'ludo','ludo:bot','Cờ Cá Ngựa','Ludo','com.mygdx.screen.ludo.LudoScreen','pad_pack0',1,0,1,4,'BoardRace','atlas/ludo0.atlas'),
(18,9,2,'soccer','soccer','Bóng Đá Bàn','Finger Soccer','com.mygdx.screen.soccer.SoccerScreen','pad_pack0',0,0,2,2,'Box2D','atlas/soccer0.atlas'),
(19,10,1,'slingpuck','slingpuck','Bắn Đĩa Dây Thun','Sling Puck','com.mygdx.screen.slingpuck.SlingPuckScreen','pad_pack0',0,0,2,2,'Box2D','atlas/slingpuck0.atlas'),
(20,10,2,'carrom','carrom','Bàn Búng Carrom','Carrom','com.mygdx.screen.carrom.CarromScreen','pad_pack0',0,0,2,2,'Box2D','atlas/carrom0.atlas'),
(21,11,1,'anquan','anquan:bot','Ô Ăn Quan','Mandarin Square Capturing','com.mygdx.screen.anquan.AnQuanScreen','pad_pack0',1,0,1,2,'MancalaSimulation','atlas/anquan0.atlas'),
(22,11,2,'trouble','trouble:bot','Cờ Trouble','Trouble','com.mygdx.screen.trouble.TroubleScreen','pad_pack0',1,0,1,4,'BoardRace','atlas/trouble0.atlas'),
(23,12,1,'pushit','pushit','Đẩy Đĩa Push It','Push It','com.mygdx.screen.pushit.PushItScreen','pad_pack0',0,0,2,2,'Box2D','atlas/pushit0.atlas'),
(24,12,2,'shutthebox','shutthebox','Đóng Hộp Gỗ Số','Shut The Box','com.mygdx.screen.shutthebox.ShutTheBoxScreen','pad_pack0',0,0,1,4,'DiceMath','atlas/shutthebox0.atlas'),
(25,13,1,'sorry','sorry:bot','Cờ Thẻ Bài Sorry!','Sorry!','com.mygdx.screen.sorry.SorryScreen','pad_pack0',1,0,1,4,'CardBoardRace','atlas/sorry0.atlas'),
(26,13,2,'backgammon','backgammon:bot','Cờ Backgammon','Backgammon','com.mygdx.screen.backgammon.BgScreen','pad_pack0',1,0,1,2,'DiceBoardStrategy','atlas/backgammon0.atlas'),
(27,14,1,'tapatan','tapatan:bot','Cờ Tapatan','Tapatan','com.mygdx.screen.tapatan.TapatanScreen','pad_pack0',1,0,1,2,'GraphAlignment','atlas/tapatan0.atlas'),
(28,14,2,'ponghauki','ponghauki:bot','Cờ Gánh Pong Hau K''i','Pong Hau K''i','com.mygdx.screen.ponghauki.PonghaukiScreen','pad_pack0',1,0,1,2,'GraphBlocking','atlas/ponghauki0.atlas'),
(29,15,1,'horserace','horserace','Đua Ngựa Về Đích','Horse Racing','com.mygdx.screen.horserace.HorseRaceScreen','pad_pack0',0,0,1,4,'TrackRace','atlas/horserace0.atlas'),
(30,15,2,'pengoloo','pengoloo:bot','Chim Cánh Cụt Ấp Trứng','Pengoloo','com.mygdx.screen.pengoloo.PengolooScreen','pad_pack0',1,0,1,2,'DiceMemory','atlas/pengoloo0.atlas'),
(31,16,1,'crokinole','crokinole','Búng Đĩa Crokinole','Crokinole','com.mygdx.screen.crokinole.CrokinoleScreen','pad_pack0',0,0,2,2,'Box2D','atlas/crokinole0.atlas'),
(32,16,2,'morris','morris:bot','Cờ Chín Quân (Morris)','Nine Men''s Morris','com.mygdx.screen.morris.MensMorrisScreen','pad_pack0',1,0,1,2,'MillGraphStrategy','atlas/morris0.atlas'),
(33,17,1,'woodenmemory','woodenmemory:bot','Gỗ Màu Trí Nhớ','Wooden Memory','com.mygdx.screen.woodenmemory.WoodenMemoryScreen','pad_pack0',1,0,1,2,'DiceMemory','atlas/woodenmemory0.atlas'),
(34,17,2,'sittingturkey','sittingturkey:bot','Bắn Gà Tây','Sitting Turkeys','com.mygdx.screen.sittingturkey.SittingTurkeyScreen','pad_pack0',1,0,1,5,'ActionCardTactics','atlas/sittingturkey0.atlas'),
(35,18,1,'hippo','hippo:new','Hà Mã Ăn Kẹo','Hungry Hippo','com.mygdx.screen.hippo.HippoScreen','pad_pack0',0,1,2,4,'PartyRoulette','atlas/hippo0.atlas'),
(36,18,2,'chicken','chicken:new','Nhấc Gà Tìm Trứng','Chicken Eggs','com.mygdx.screen.chicken.ChickenScreen','pad_pack0',0,1,2,2,'MemoryCollection','atlas/chicken0.atlas'),
(37,19,1,'skillball','skillball:new','Bắn Bóng Lỗ Điểm','Skill Ball','com.mygdx.screen.skillball.SkillBallScreen','pad_pack0',0,1,2,4,'Box2D','atlas/skillball0.atlas'),
(38,19,2,'golfball','golfball:new','Đánh Golf Mini','Mini Golf','com.mygdx.screen.golfball.GolfBallScreen','pad_pack0',0,1,2,4,'Box2D','atlas/golfball0.atlas'),
(39,20,1,'shuffleboard','shuffleboard:new','Trượt Đĩa Shuffleboard','Shuffleboard','com.mygdx.screen.shuffleboard.ShuffleBoardScreen','pad_pack0',0,1,2,2,'Box2D','atlas/shuffleboard0.atlas'),
(40,20,2,'pocky','pocky:new','Rút Que Bánh Pocky','Pocky Pull','com.mygdx.screen.pocky.PockyScreen','pad_pack0',0,1,1,4,'PartyRoulette','atlas/pocky0.atlas'),
(41,21,1,'newton','newton:bot:new','Thả Bóng Newton','Newton 5-in-a-Row','com.mygdx.screen.newton.NewtonScreen','pad_pack0',1,1,1,2,'TubeGravityStrategy','atlas/newton0.atlas'),
(42,21,2,'doubleshutter','doubleshutter:new','Đóng Hộp Gỗ 2 Hàng','Double Shutter','com.mygdx.screen.doubleshutter.DoubleShutterScreen','pad_pack0',0,1,2,2,'DiceMath','atlas/doubleshutter0.atlas'),
(43,22,1,'shakebite','shakebite:new','Chó Bull Giữ Xương','Bulldog Bite','com.mygdx.screen.shakebite.ShakeBiteScreen','pad_pack0',0,1,1,4,'PartyRoulette','atlas/shakebite0.atlas'),
(44,22,2,'jack','jack:new','Rút Cà Rốt Hamster','Jumping Jack Hamster','com.mygdx.screen.jack.JackScreen','pad_pack0',0,1,1,4,'PartyRoulette','atlas/jack0.atlas'),
(45,23,1,'snail','snail:new','Đua Ốc Sên Màu','Snail Race','com.mygdx.screen.snail.SnailScreen','pad_pack0',0,1,1,4,'ColorDiceRace','atlas/snail0.atlas'),
(46,23,2,'popitmemory','popitmemory:new','Pop It Nhớ Thứ Tự','Pop It Memory','com.mygdx.screen.popitmemory.PopitMemoryScreen','pad_pack0',0,1,2,2,'SequenceMemory','atlas/popitmemory0.atlas'),
(47,24,1,'mole','mole:new','Đập Chuột Chũi','Whack-a-Meerkat','com.mygdx.screen.mole.MoleScreen','pad_pack0',0,1,2,2,'ReflexWhack','atlas/mole0.atlas'),
(48,24,2,'fishing','fishing:new','Câu Cá Tốc Độ','Fast Fishing','com.mygdx.screen.fishing.FishingScreen','pad_pack0',0,1,2,2,'ReflexCatch','atlas/fishing0.atlas'),
(49,25,1,'six0','six0:new','Lục Giác Six0','Six0 Hexagons','com.mygdx.screen.six0.SixScreen','pad_pack0',0,1,2,2,'HexagonPattern','atlas/six00.atlas'),
(50,25,2,'bigcatch','bigcatch:new','Câu Cá Khổng Lồ','Big Catch','com.mygdx.screen.bigcatch.BigCatchScreen','pad_pack0',0,1,2,2,'FishingReel','atlas/bigcatch0.atlas');

-- 2. Table: ai_algorithms
CREATE TABLE ai_algorithms (
    ai_id INTEGER PRIMARY KEY,
    game_id TEXT NOT NULL REFERENCES games_catalog(game_id),
    helper_class TEXT NOT NULL,
    board_representation TEXT NOT NULL,
    evaluation_formula TEXT NOT NULL,
    defense_mechanism TEXT NOT NULL
);

INSERT INTO ai_algorithms VALUES
(1,'tiktaktoe','c9.b','int[N][N] (3x3, 5x5, 7x7)','pow(10, count - 1 + bias) with Player defense bias = 0.5','Prioritizes blocking player lines due to 3.16x weight multiplier'),
(2,'connect4','y7.a','int[42] + 69 quads','pow(10, count - 1) only on gravity-supported cells','Forces attackScore=0 when opponent threat >= 100 (3-in-a-row)'),
(3,'gobblet','com.mygdx.screen.gobblet.a','int[9] + 3-size doll stacks','Line evaluation across placing and restacking moves','Simulates lifting doll first to avoid uncovering opponent winning line'),
(4,'anquan','s7.b','IntArray[12] (10 peasant + 2 Mandarin)','Full recursive sowing and multi-capture simulation','Selects randomly among Top 3 highest-scoring capture sequences'),
(5,'morris','com.mygdx.screen.morris.a','int[2][9] + mill adjacency graph','pow(10, count - 1) across 3-piece mill lines','Detects opponent 2-in-a-mill (f61671h) and blocks immediately'),
(6,'newton','com.mygdx.screen.newton.a','int[45] (5 tubes x 9 rows)','Evaluates top drop and bottom slide actions','Zeroes attack score if opponent threat >= 100');

-- 3. Table: ad_placements
CREATE TABLE ad_placements (
    placement_id INTEGER PRIMARY KEY,
    ad_format TEXT NOT NULL,
    ad_unit_id TEXT NOT NULL,
    manager_class TEXT NOT NULL,
    interval_or_expiry_ms INTEGER NOT NULL,
    trigger_rule TEXT NOT NULL
);

INSERT INTO ad_placements VALUES
(1,'App ID','ca-app-pub-1015023790649631~1481078727','AndroidManifest.xml',0,'Global AdMob Application ID'),
(2,'App Open Ad','ca-app-pub-1015023790649631/4445771538','p7.a',14400000,'Shown once after LoadingScreen and onWindowFocusChanged(true) resume'),
(3,'Adaptive Banner','ca-app-pub-1015023790649631/9167997051','p7.a',0,'Docked at bottom of AndroidLauncher RelativeLayout'),
(4,'Interstitial Ad','ca-app-pub-1015023790649631/6541833715','p7.a',80000,'Shown on Replay or Back to Menu if >= 80s elapsed (RemoteConfig)'),
(5,'Rewarded Ad','ca-app-pub-1015023790649631/3915670374','p7.a',0,'Preloaded in p7.a.W()');

-- 4. Table: iap_products
CREATE TABLE iap_products (
    product_id TEXT PRIMARY KEY,
    product_type TEXT NOT NULL,
    billing_sdk_version TEXT NOT NULL,
    default_price_usd TEXT NOT NULL,
    prefs_flags TEXT NOT NULL,
    auto_prompt_thresholds TEXT NOT NULL
);

INSERT INTO iap_products VALUES
('pack1','INAPP','9.1.0','$1.99','game_settings: ads_removed=true, no_ad=true; Save: no_ad="true"','5, 13, 24, 38, 55, 75 (+3 step increment in p7.a.k0())');

-- 5. Table: cross_promo_apps (From r7.h.f70615f)
CREATE TABLE cross_promo_apps (
    promo_index INTEGER PRIMARY KEY,
    package_name TEXT NOT NULL UNIQUE,
    banner_asset TEXT NOT NULL,
    icon_asset TEXT NOT NULL
);

INSERT INTO cross_promo_apps VALUES
(1,'com.goh.chickenshooter','menu/atlas0/iconGame/banner1.jpg','menu/atlas0/iconGame/icon1.jpg'),
(2,'game.capybara.adventure','menu/atlas0/iconGame/banne2.jpg','menu/atlas0/iconGame/icon2.jpg'),
(3,'com.noithu','menu/atlas0/iconGame/banner3.jpg','atlas/menu0.atlas:iconGame_icon3'),
(4,'game.relax.capybara','menu/atlas0/iconGame/banner4.jpg','atlas/menu0.atlas:iconGame_icon4'),
(5,'com.geda.matino','menu/atlas0/iconGame/banne5.jpg','menu/atlas0/iconGame/icon5.jpg'),
(6,'com.sort.perfect.satisplay','menu/atlas0/iconGame/banner6.jpg','menu/atlas0/iconGame/icon6.jpg'),
(7,'com.matteo','menu/atlas0/iconGame/banner7.jpg','atlas/menu0.atlas:iconGame_icon7'),
(8,'com.dinosaur.eggshoot','menu/atlas0/iconGame/banner8.jpg','menu/atlas0/iconGame/icon8.jpg'),
(9,'game.barry.world.adventure','menu/atlas0/iconGame/banner9.jpg','menu/atlas0/iconGame/icon9.jpg');

-- 6. Table: shared_preferences_state
CREATE TABLE shared_preferences_state (
    prefs_file TEXT NOT NULL,
    pref_key TEXT NOT NULL,
    pref_type TEXT NOT NULL,
    default_value TEXT NOT NULL,
    description TEXT NOT NULL,
    PRIMARY KEY (prefs_file, pref_key)
);

INSERT INTO shared_preferences_state VALUES
('game_settings','sound','Boolean','true','Master SFX toggle (f9.f)'),
('game_settings','music','Boolean','true','Background music toggle (f9.f)'),
('game_settings','vibrate','Boolean','true','Haptic vibration toggle (f9.f)'),
('game_settings','language','String','en','Active locale code among 11 supported languages (f9.c)'),
('game_settings','ads_removed','Boolean','false','Primary IAP Remove Ads entitlement flag (p7.a)'),
('game_settings','no_ad','Boolean','false','Secondary IAP Remove Ads flag (f9.f / p7.a)'),
('game_settings','fullscreen_ad_show_count','Integer','0','Counter of displayed fullscreen ads (p7.a.k0)'),
('game_settings','next_ad_show_threshold','Integer','5','Next count to trigger RemoveAdsDialog (p7.a.k0)'),
('game_settings','ad_threshold_step','Integer','5','Quadratic step increment (+3 per trigger) (p7.a.k0)'),
('Save','no_ad','String','','Legacy string flag ("true") checked in p7.a.N()');

-- 7. Table: match_history
CREATE TABLE match_history (
    match_id INTEGER PRIMARY KEY,
    played_at TEXT NOT NULL,
    game_id TEXT NOT NULL REFERENCES games_catalog(game_id),
    game_mode TEXT NOT NULL,
    board_config TEXT NOT NULL,
    player1_score INTEGER NOT NULL,
    player2_or_bot_score INTEGER NOT NULL,
    winner TEXT NOT NULL,
    duration_seconds INTEGER NOT NULL,
    ad_shown_after INTEGER NOT NULL
);

INSERT INTO match_history VALUES
(1001,'2026-10-16 09:15:12','tiktaktoe','bot','5x5 (4-in-a-row)',1,0,'PLAYER_1',48,0),
(1002,'2026-10-16 09:17:05','connect4','bot','7x6 Standard',0,1,'BOT',92,1),
(1003,'2026-10-16 09:19:40','crocodile','4player','13 Teeth (Sore=#8)',1,1,'PLAYER_3',35,0),
(1004,'2026-10-16 09:22:18','pirate','2player','12 Slots (Trigger=#4)',1,0,'PLAYER_1',41,1),
(1005,'2026-10-16 09:26:50','gobblet','bot','3x3 Stacking Dolls',1,0,'PLAYER_1',115,1),
(1006,'2026-10-16 09:31:10','anquan','bot','12 Pits (2 Mandarin)',42,28,'PLAYER_1',184,1),
(1007,'2026-10-16 09:45:00','monopoly','bot','4 Players ($1500 Start)',4850,0,'PLAYER_1',740,1),
(1008,'2026-10-16 09:50:22','carrom','2player','Box2D 9W+9B+1Queen',9,6,'PLAYER_1',260,1),
(1009,'2026-10-16 09:54:15','ludo','bot','4 Tokens (56 Track)',4,2,'PLAYER_1',210,1),
(1010,'2026-10-16 09:58:00','newton','bot','5 Tubes x 9 Height',0,1,'BOT',105,1);

-- Analytical Queries for Verification
SELECT delivery_pack, COUNT(*) AS total_games, SUM(has_bot) AS bot_supported_games, SUM(is_new) AS new_tagged_games
FROM games_catalog
GROUP BY delivery_pack;
