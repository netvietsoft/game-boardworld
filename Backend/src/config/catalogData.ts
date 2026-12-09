/**
 * NextAI Board World — Canonical 52 Games Catalog, Test Ads & Remote Config
 * 100% Sanitized Brand: technology.nextai.boardworld / nextai.technology
 */

export interface BoardGameItem {
  id: string;
  num: string;
  title_vi: string;
  title_en: string;
  category: "ACTION" | "STRATEGY" | "CASUAL" | "CLASSIC";
  players: string;
  engine: string;
  screen: string;
  pkg: string;
  ai: string;
  rules: string;
  icon: string;
  initialElo: number;
}

export const OFFICIAL_TEST_AD_CONFIG = {
  applicationId: "ca-app-pub-3940256099942544~3347511713",
  appOpen: "ca-app-pub-3940256099942544/9257395921",
  bannerAdaptive: "ca-app-pub-3940256099942544/6300978111",
  interstitial: "ca-app-pub-3940256099942544/1033173712",
  rewarded: "ca-app-pub-3940256099942544/5224354917",
  isTestEnvironment: true
};

export const IAP_CATALOG = [
  { sku: "nextai_boardworld_removeads", name: "Remove Ads Permanently", type: "NON_CONSUMABLE", tokens: 0, noAds: true, priceUsd: 2.99 },
  { sku: "nextai_boardworld_pack1", name: "VIP Game Pack & Token Bundle", type: "NON_CONSUMABLE", tokens: 100, noAds: true, priceUsd: 4.99 },
  { sku: "nextai_boardworld_tokens_50", name: "50 Hint Tokens Pack", type: "CONSUMABLE", tokens: 50, noAds: false, priceUsd: 0.99 },
  { sku: "nextai_boardworld_tokens_200", name: "200 Hint Tokens Mega Pack", type: "CONSUMABLE", tokens: 200, noAds: false, priceUsd: 2.99 }
];

export const REMOTE_CONFIG_DEFAULTS: Record<string, string> = {
  interstitial_interval_seconds: "80",
  min_seconds_between_rewarded: "30",
  enable_ai_hint_solver: "true",
  token_cost_per_hint: "5",
  tokens_granted_per_win: "10",
  token_vault_hmac_enforced: "true",
  cdn_asset_base_url: "http://localhost:4590/api/v1/assets/pack0",
  backend_brand_tag: "NextAI Board World Studio v1.65"
};

export const ALL_52_GAMES: BoardGameItem[] = [
  { id: "crocodile", num: "01", title_vi: "Khám Răng Cá Sấu", title_en: "Crocodile Dentist", category: "ACTION", players: "1-4P", engine: "press_luck", screen: "CrocodileScreen", pkg: "crocodile", ai: "Random Sore Tooth O(1)", rules: "Lần lượt nhấn răng cá sấu, ai nhấn trúng răng đau sẽ thua!", icon: "assets/icons/icon_crocodile.png", initialElo: 1200 },
  { id: "pirate", num: "02", title_vi: "Đâm Hải Tặc", title_en: "Pirate Pop-Up", category: "ACTION", players: "1-4P", engine: "press_luck", screen: "PirateScreen", pkg: "pirate", ai: "Random Barrel Trigger O(1)", rules: "Cắm kiếm vào thùng gỗ, làm hải tặc bật lên sẽ thua!", icon: "assets/icons/icon_pirate.png", initialElo: 1210 },
  { id: "tiktaktoe", num: "03", title_vi: "Cờ Caro", title_en: "Tic Tac Toe", category: "STRATEGY", players: "1-2P", engine: "grid_ttt", screen: "TiktaktoeScreen", pkg: "tiktaktoe", ai: "Minimax Alpha-Beta Pruning", rules: "Tạo hàng 3 quân X hoặc O liên tiếp để chiến thắng.", icon: "assets/icons/icon_tiktaktoe.png", initialElo: 1300 },
  { id: "gobblet", num: "04", title_vi: "Cờ Cốc Lồng Nhau", title_en: "Gobblet Gobblers", category: "STRATEGY", players: "1-2P", engine: "gobblet", screen: "GobbletScreen", pkg: "gobblet", ai: "Minimax Cup Stacking Evaluation", rules: "Cốc lớn có thể úp cốc nhỏ, xếp 3 cốc cùng màu thẳng hàng!", icon: "assets/icons/icon_gobblet.png", initialElo: 1350 },
  { id: "connect4", num: "05", title_vi: "Cờ Thả Xu 4 Hàng", title_en: "Connect 4", category: "STRATEGY", players: "1-2P", engine: "connect4", screen: "Connect4Screen", pkg: "connect4", ai: "Minimax Depth-5 Window-4", rules: "Thả xu vào cột, ai nối 4 xu liên tiếp trước sẽ thắng!", icon: "assets/icons/icon_connect4.png", initialElo: 1380 },
  { id: "domino", num: "06", title_vi: "Cờ Đô-Mi-Nô", title_en: "Dominoes", category: "STRATEGY", players: "1-4P", engine: "domino", screen: "DominoScreen", pkg: "domino", ai: "Greedy High-Pip Matching", rules: "Ghép quân bài có số chấm trùng khớp, ai hết bài trước thắng!", icon: "assets/icons/icon_domino.png", initialElo: 1280 },
  { id: "anquan", num: "07", title_vi: "Ô Ăn Quan Dân Gian", title_en: "Mandarin Square", category: "STRATEGY", players: "1-2P", engine: "anquan", screen: "AnQuanScreen", pkg: "anquan", ai: "Kalah/Mancala Sowing Minimax", rules: "Rải quân theo vòng, ăn quân đối diện khi có ô trống.", icon: "assets/icons/icon_anquan.png", initialElo: 1420 },
  { id: "ludo", num: "08", title_vi: "Cờ Cá Ngựa", title_en: "Ludo Classic", category: "CLASSIC", players: "1-4P", engine: "ludo_board", screen: "LudoScreen", pkg: "ludo", ai: "Safety & Capture Heuristic", rules: "Đổ xúc xắc ra quân và đưa 4 chú ngựa về đích an toàn.", icon: "assets/icons/icon_ludo.png", initialElo: 1250 },
  { id: "monopoly", num: "09", title_vi: "Cờ Tỷ Phú", title_en: "Business Tycoon", category: "CLASSIC", players: "1-4P", engine: "property_board", screen: "MonopolyScreen", pkg: "monopoly", ai: "ROI Land Acquisition Logic", rules: "Mua đất xây nhà và thu tiền thuê từ đối thủ!", icon: "assets/icons/icon_monopoly.png", initialElo: 1320 },
  { id: "snakeladder", num: "10", title_vi: "Rắn Và Cầu Thang", title_en: "Snakes & Ladders", category: "CASUAL", players: "1-4P", engine: "ladder_board", screen: "SnakeLadderScreen", pkg: "snakeladder", ai: "Expected Value Roll AI", rules: "Leo thang tiến bước, cẩn thận trượt đuôi rắn!", icon: "assets/icons/icon_snakeladder.png", initialElo: 1150 },
  { id: "hockey", num: "11", title_vi: "Khúc Côn Cầu Bàn", title_en: "Air Hockey", category: "ACTION", players: "1-2P", engine: "physics_puck", screen: "HockeyScreen", pkg: "hockey", ai: "PID Puck Interceptor", rules: "Dùng đĩa gạt bóng vào khung thành đối phương.", icon: "assets/icons/icon_hockey.png", initialElo: 1290 },
  { id: "soccer", num: "12", title_vi: "Bóng Đá Nút Bàn", title_en: "Finger Soccer", category: "ACTION", players: "1-2P", engine: "button_soccer", screen: "SoccerScreen", pkg: "soccer", ai: "Vector Angle Trajectory", rules: "Kéo thả quân nút sút bóng vào lưới!", icon: "assets/icons/icon_soccer.png", initialElo: 1260 },
  { id: "slingpuck", num: "13", title_vi: "Bắn Nịt Dây Thun", title_en: "Sling Puck", category: "ACTION", players: "1-2P", engine: "sling_puck", screen: "SlingPuckScreen", pkg: "slingpuck", ai: "Continuous Gap Aiming", rules: "Dùng dây thun bắn toàn bộ quân sang sân đối thủ.", icon: "assets/icons/icon_slingpuck.png", initialElo: 1310 },
  { id: "carrom", num: "14", title_vi: "Bida Đĩa Carrom", title_en: "Carrom Board", category: "STRATEGY", players: "1-4P", engine: "carrom_board", screen: "CarromScreen", pkg: "carrom", ai: "Pocket Reflection Vector", rules: "Dùng quân Tiền bắn các quân cờ vào 4 lỗ góc.", icon: "assets/icons/icon_carrom.png", initialElo: 1360 },
  { id: "crokinole", num: "15", title_vi: "Bắn Đĩa Tròn Crokinole", title_en: "Crokinole", category: "ACTION", players: "1-4P", engine: "crokinole_board", screen: "CrokinoleScreen", pkg: "crokinole", ai: "Center 20-Point Aiming", rules: "Búng đĩa vào trung tâm để ghi 20 điểm.", icon: "assets/icons/icon_crokinole.png", initialElo: 1340 },
  { id: "backgammon", num: "16", title_vi: "Cờ Tướng Tây", title_en: "Backgammon", category: "STRATEGY", players: "1-2P", engine: "backgammon", screen: "BackgammonScreen", pkg: "backgammon", ai: "Expectiminimax Pip Evaluation", rules: "Đưa toàn bộ 15 quân cờ về nhà và gắp quân ra trước.", icon: "assets/icons/icon_backgammon.png", initialElo: 1400 },
  { id: "morris", num: "17", title_vi: "Cờ Cối Xay Gió", title_en: "Nine Men's Morris", category: "STRATEGY", players: "1-2P", engine: "morris_board", screen: "MorrisScreen", pkg: "morris", ai: "Mill Formation Search", rules: "Xếp 3 quân thẳng hàng để ăn quân của đối thủ.", icon: "assets/icons/icon_morris.png", initialElo: 1330 },
  { id: "tapatan", num: "18", title_vi: "Cờ 3 Quân Di Động", title_en: "Tapatan", category: "STRATEGY", players: "1-2P", engine: "tapatan", screen: "TapatanScreen", pkg: "tapatan", ai: "Cycle Detection Minimax", rules: "Di chuyển 3 quân cờ trên lưới để tạo đường thẳng.", icon: "assets/icons/icon_tapatan.png", initialElo: 1270 },
  { id: "ponghauki", num: "19", title_vi: "Cờ Ngựa Chặn Lối", title_en: "Pong Hau K'i", category: "STRATEGY", players: "1-2P", engine: "ponghauki", screen: "PongHauKiScreen", pkg: "ponghauki", ai: "Trap State Graph Evaluation", rules: "Khóa chặt đường đi khiến đối thủ không thể di chuyển.", icon: "assets/icons/icon_ponghauki.png", initialElo: 1260 },
  { id: "pushit", num: "20", title_vi: "Đẩy Nắp Chai", title_en: "Push It Bottle Cap", category: "CASUAL", players: "1-4P", engine: "cap_pusher", screen: "PushItScreen", pkg: "pushit", ai: "Impulse Threshold AI", rules: "Đẩy nắp chai dừng lại gần tâm mục tiêu nhất!", icon: "assets/icons/icon_pushit.png", initialElo: 1220 },
  { id: "six0", num: "21", title_vi: "Xúc Xắc Số 6 May Mắn", title_en: "Six-0 Dice", category: "CASUAL", players: "1-4P", engine: "dice_six", screen: "Six0Screen", pkg: "six0", ai: "Risk Assessment Heuristic", rules: "Tích lũy điểm xúc xắc, cẩn thận mất sạch khi ra mặt rủi ro!", icon: "assets/icons/icon_six0.png", initialElo: 1190 },
  { id: "shutthebox", num: "22", title_vi: "Đóng Nắp Hộp Số", title_en: "Shut The Box", category: "CASUAL", players: "1-4P", engine: "shut_box", screen: "ShutTheBoxScreen", pkg: "shutthebox", ai: "Subset Sum Partition Solver", rules: "Hạ các tấm số có tổng bằng số nút xúc xắc.", icon: "assets/icons/icon_shutthebox.png", initialElo: 1280 },
  { id: "doubleshutter", num: "23", title_vi: "Hộp Số 2 Hàng", title_en: "Double Shutter", category: "CASUAL", players: "1-4P", engine: "double_shutter", screen: "DoubleShutterScreen", pkg: "doubleshutter", ai: "Two-Tier Combinatorial Solver", rules: "Đóng nắp cả 2 hàng số để đạt điểm tuyệt đối.", icon: "assets/icons/icon_doubleshutter.png", initialElo: 1300 },
  { id: "liardice", num: "24", title_vi: "Đổ Xúc Xắc Nói Dối", title_en: "Liar's Dice", category: "STRATEGY", players: "1-4P", engine: "liar_dice", screen: "LiarDiceScreen", pkg: "liardice", ai: "Bayesian Bluff & Probability", rules: "Đoán tổng số mặt xúc xắc và bắt bài nói dối!", icon: "assets/icons/icon_liardice.png", initialElo: 1370 },
  { id: "trouble", num: "25", title_vi: "Bật Nút Xúc Xắc", title_en: "Pop-O-Matic Trouble", category: "CLASSIC", players: "1-4P", engine: "trouble_board", screen: "TroubleScreen", pkg: "trouble", ai: "Bump Opponent Heuristic", rules: "Nhảy quân về đích và đá văng đối thủ trên đường đi.", icon: "assets/icons/icon_trouble.png", initialElo: 1230 },
  { id: "sorry", num: "26", title_vi: "Cờ Xin Lỗi Bạn Nhé", title_en: "Sorry! Game", category: "CLASSIC", players: "1-4P", engine: "sorry_board", screen: "SorryScreen", pkg: "sorry", ai: "Card Slide Strategy AI", rules: "Rút bài để chạy và tráo đổi vị trí bất ngờ.", icon: "assets/icons/icon_sorry.png", initialElo: 1250 },
  { id: "horserace", num: "27", title_vi: "Đua Ngựa May Mắn", title_en: "Horse Race", category: "CASUAL", players: "1-4P", engine: "race_track", screen: "HorseRaceScreen", pkg: "horserace", ai: "Markov Chain Pace Estimator", rules: "Cổ vũ chú ngựa của bạn cán đích đầu tiên!", icon: "assets/icons/icon_horserace.png", initialElo: 1180 },
  { id: "battleship", num: "28", title_vi: "Bắn Tàu Chiến Hạm", title_en: "Battleship Naval", category: "STRATEGY", players: "1-2P", engine: "naval_grid", screen: "BattleshipScreen", pkg: "battleship", ai: "Hunt & Target Parity Algorithm", rules: "Bắn phá hạm đội ẩn giấu của đối thủ trên biển.", icon: "assets/icons/icon_battleship.png", initialElo: 1390 },
  { id: "memocard", num: "29", title_vi: "Lật Thẻ Trí Nhớ", title_en: "Memory Cards", category: "CASUAL", players: "1-2P", engine: "memory_pairs", screen: "MemoCardScreen", pkg: "memocard", ai: "Perfect Location Buffer", rules: "Lật đúng cặp thẻ giống nhau để ghi điểm.", icon: "assets/icons/icon_memocard.png", initialElo: 1220 },
  { id: "memorycandy", num: "30", title_vi: "Trí Nhớ Kẹo Ngọt", title_en: "Candy Memory", category: "CASUAL", players: "1-2P", engine: "memory_candy", screen: "MemoryCandyScreen", pkg: "memorycandy", ai: "Color Recall Engine", rules: "Ghi nhớ màu sắc của từng viên kẹo ngọt ngào.", icon: "assets/icons/icon_memorycandy.png", initialElo: 1200 },
  { id: "pengoloo", num: "31", title_vi: "Chim Cánh Cụt Ấp Trứng", title_en: "Pengoloo", category: "CASUAL", players: "1-4P", engine: "penguin_eggs", screen: "PengolooScreen", pkg: "pengoloo", ai: "Egg Color Spatial Memory", rules: "Tìm đúng quả trứng chim cánh cụt đang giấu!", icon: "assets/icons/icon_pengoloo.png", initialElo: 1210 },
  { id: "woodenmemory", num: "32", title_vi: "Cờ Nhớ Quân Gỗ", title_en: "Wooden Memory Chess", category: "CASUAL", players: "1-4P", engine: "wooden_chess", screen: "WoodenMemoryScreen", pkg: "woodenmemory", ai: "Peg Color Mapping", rules: "Tung xúc xắc và rút đúng chốt gỗ trùng màu.", icon: "assets/icons/icon_woodenmemory.png", initialElo: 1230 },
  { id: "popitmemory", num: "33", title_vi: "Trí Nhớ Đèn Pop-It", title_en: "Pop-It Quick Push", category: "ACTION", players: "1-2P", engine: "popit_simon", screen: "PopItMemoryScreen", pkg: "popitmemory", ai: "Sequence Echo System", rules: "Bấm theo chuỗi nút sáng nhấp nháy càng nhanh càng tốt.", icon: "assets/icons/icon_popitmemory.png", initialElo: 1260 },
  { id: "oldmaid", num: "34", title_vi: "Bài Đôi Old Maid", title_en: "Old Maid Card", category: "CLASSIC", players: "1-4P", engine: "card_pairs", screen: "OldMaidScreen", pkg: "oldmaid", ai: "Bluff Hand Shuffling", rules: "Ghép cặp bài và tránh giữ lại lá bài Bà Già!", icon: "assets/icons/icon_oldmaid.png", initialElo: 1240 },
  { id: "popit", num: "35", title_vi: "Bong Bóng Pop-It", title_en: "Pop-It Relax", category: "CASUAL", players: "1-2P", engine: "bubble_wrap", screen: "PopItScreen", pkg: "popit", ai: "Nim Game Mathematical AI", rules: "Nhấn bong bóng, người bấm bong bóng cuối cùng sẽ thua!", icon: "assets/icons/icon_popit.png", initialElo: 1270 },
  { id: "popcorn", num: "36", title_vi: "Hứng Bỏng Ngô", title_en: "Popcorn Catcher", category: "ACTION", players: "1-2P", engine: "catcher_falling", screen: "PopcornScreen", pkg: "popcorn", ai: "Fall Physics Projection", rules: "Di chuyển xô hứng những hạt bỏng ngô nổ tung!", icon: "assets/icons/icon_popcorn.png", initialElo: 1250 },
  { id: "molesmash", num: "37", title_vi: "Đập Chuột Chũi Vui Nhộn", title_en: "Whack A Mole", category: "ACTION", players: "1-2P", engine: "mole_timer", screen: "MoleSmashScreen", pkg: "molesmash", ai: "Reaction Time Emulation", rules: "Đập trúng chuột chũi ngay khi vừa ngoi lên khỏi hang.", icon: "assets/icons/icon_molesmash.png", initialElo: 1280 },
  { id: "mole", num: "38", title_vi: "Chuột Chũi Tranh Hang", title_en: "Mole Holes", category: "ACTION", players: "1-4P", engine: "mole_grid", screen: "MoleScreen", pkg: "mole", ai: "Fast Target Acquisition", rules: "Cạnh tranh ghi điểm đập chuột nhiều nhất trước khi hết giờ.", icon: "assets/icons/icon_mole.png", initialElo: 1260 },
  { id: "fishing", num: "39", title_vi: "Câu Cá Nam Châm", title_en: "Magnetic Fishing", category: "CASUAL", players: "1-4P", engine: "fish_pond", screen: "FishingScreen", pkg: "fishing", ai: "Fish Mouth Timing AI", rules: "Thả cần câu khi miệng cá mở để đớp mồi!", icon: "assets/icons/icon_fishing.png", initialElo: 1200 },
  { id: "bigcatch", num: "40", title_vi: "Kéo Lưới Bắt Cá Lớn", title_en: "Big Catch Sea", category: "CASUAL", players: "1-4P", engine: "big_catch", screen: "BigCatchScreen", pkg: "bigcatch", ai: "Value Density Net Caster", rules: "Thả lưới bắt đàn cá bơi nhanh để đạt điểm kỷ lục.", icon: "assets/icons/icon_bigcatch.png", initialElo: 1220 },
  { id: "hippo", num: "41", title_vi: "Hà Mã Đớp Bóng", title_en: "Hungry Hippos", category: "ACTION", players: "1-4P", engine: "hungry_hippo", screen: "HippoScreen", pkg: "hippo", ai: "Ball Density Chomp AI", rules: "Đập cần cho chú hà mã nuốt càng nhiều bi càng tốt!", icon: "assets/icons/icon_hippo.png", initialElo: 1250 },
  { id: "chicken", num: "42", title_vi: "Gà Nhảy Cành", title_en: "Flying Chickens", category: "ACTION", players: "1-4P", engine: "chicken_launch", screen: "ChickenScreen", pkg: "chicken", ai: "Launch Force Optimization", rules: "Bắn chú gà bay đậu trúng cành cây điểm cao.", icon: "assets/icons/icon_chicken.png", initialElo: 1230 },
  { id: "sittingturkey", num: "43", title_vi: "Gà Tây Bắn Nỏ", title_en: "Sitting Turkey", category: "ACTION", players: "1-2P", engine: "target_shooter", screen: "SittingTurkeyScreen", pkg: "sittingturkey", ai: "Crosshair Wind Drift Aim", rules: "Ngắm bắn mục tiêu gà tây đang di chuyển.", icon: "assets/icons/icon_sittingturkey.png", initialElo: 1270 },
  { id: "pocky", num: "44", title_vi: "Rút Que Pocky", title_en: "Mikado Pick-Up", category: "CASUAL", players: "1-4P", engine: "stick_pickup", screen: "PockyScreen", pkg: "pocky", ai: "Polygon Overlap Detection", rules: "Nhấc que cẩn thận sao cho không làm rung rinh que khác.", icon: "assets/icons/icon_pocky.png", initialElo: 1310 },
  { id: "shakebite", num: "45", title_vi: "Rắn Chuông Cắn Trộm", title_en: "Rattlesnake Bite", category: "ACTION", players: "1-4P", engine: "snake_strike", screen: "ShakeBiteScreen", pkg: "shakebite", ai: "Sudden Strike Spring Timer", rules: "Gắp vàng khéo léo trước khi rắn chuông cắn trúng!", icon: "assets/icons/icon_shakebite.png", initialElo: 1240 },
  { id: "jack", num: "46", title_vi: "Thung Lũng Cướp Biển Jack", title_en: "Jack's Treasure", category: "ACTION", players: "1-2P", engine: "pirate_jack", screen: "JackScreen", pkg: "jack", ai: "Tile Sweep Threat Avoidance", rules: "Thu thập tiền vàng và né tránh cạm bẫy cướp biển.", icon: "assets/icons/icon_jack.png", initialElo: 1290 },
  { id: "snail", num: "47", title_vi: "Đua Ốc Sên Chậm Chạp", title_en: "Snail Pace Race", category: "CASUAL", players: "1-4P", engine: "snail_track", screen: "SnailScreen", pkg: "snail", ai: "Dice Frequency Matching", rules: "Dự đoán chú ốc sên màu nào sẽ về nhất và bét!", icon: "assets/icons/icon_snail.png", initialElo: 1170 },
  { id: "shuffleboard", num: "48", title_vi: "Trượt Đĩa Shuffleboard", title_en: "Table Shuffleboard", category: "ACTION", players: "1-2P", engine: "shuffle_board", screen: "ShuffleBoardScreen", pkg: "shuffleboard", ai: "Friction Deceleration Calc", rules: "Đẩy đĩa trượt dừng đúng vùng điểm cao nhất cuối bàn.", icon: "assets/icons/icon_shuffleboard.png", initialElo: 1320 },
  { id: "skillball", num: "49", title_vi: "Lăn Bi Tính Điểm Skee-Ball", title_en: "Skee-Ball Classic", category: "ACTION", players: "1-2P", engine: "skeeball_lane", screen: "SkillBallScreen", pkg: "skillball", ai: "Velocity Arc to Ring 100", rules: "Lăn quả bóng bay vào các vòng tròn điểm 50 - 100!", icon: "assets/icons/icon_skillball.png", initialElo: 1290 },
  { id: "golfball", num: "50", title_vi: "Đánh Golf Thu Nhỏ", title_en: "Mini Golf 2D", category: "ACTION", players: "1-2P", engine: "mini_golf", screen: "GolfBallScreen", pkg: "golfball", ai: "Ricochet Bank Shot Angle", rules: "Đánh bóng vượt chướng ngại vật vào lỗ ít gậy nhất.", icon: "assets/icons/icon_golfball.png", initialElo: 1330 },
  { id: "newton", num: "51", title_vi: "Con Lắc Newton Cân Bằng", title_en: "Newton's Cradle Puzzle", category: "STRATEGY", players: "1-2P", engine: "newton_puzzle", screen: "NewtonScreen", pkg: "newton", ai: "Momentum Transfer Solver", rules: "Cân bằng các viên bi kim loại theo định luật vật lý.", icon: "assets/icons/icon_newton.png", initialElo: 1380 },
  { id: "checker", num: "52", title_vi: "Cờ Đam Quốc Tế", title_en: "Checkers Classic", category: "STRATEGY", players: "1-2P", engine: "checkers", screen: "CheckerScreen", pkg: "checker", ai: "Alpha-Beta King Jump Search", rules: "Nhảy qua quân đối thủ để ăn quân và phong Vua!", icon: "assets/icons/icon_checker.png", initialElo: 1410 }
];
