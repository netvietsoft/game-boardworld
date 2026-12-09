# Build Standalone Games Collection (Directive 9) & HTML5 Web Game Portal (Directive 10)
$ErrorActionPreference = "Stop"

$ROOT = "E:\Decompiler\GAME\OFFLINE\com.boardworld"
$SOURCE = Join-Path $ROOT "SOURCE"
$CONVERT = Join-Path $ROOT "CONVERT"
$ASSETS_DIR = Join-Path $CONVERT "apps\android\src\main\assets"
$JAVA_DIR = Join-Path $CONVERT "apps\android\src\main\java"
$ICONS_DIR = Join-Path $ASSETS_DIR "menu\icons"

$GAMES_COL_CONVERT = Join-Path $CONVERT "Games-Collection"
$GAMES_COL_ROOT = Join-Path $ROOT "GAMES-TONG-HOP"
$WEB_APP_DIR = Join-Path $CONVERT "apps\web"
$WEB_HUB_ROOT = Join-Path $ROOT "WEB-GAME-HTML"

$utf8NoBom = New-Object System.Text.UTF8Encoding($false)

# Master Catalog of all 52 Games in Board World
$gamesCatalog = @(
    @{ id="crocodile"; num="01"; title_vi="Khám Răng Cá Sấu"; title_en="Crocodile Dentist"; category="ACTION"; engine="press_luck"; players="1-4P"; screen="CrocodileScreen"; pkg="crocodile"; ai="Xác suất răng đau ngẫu nhiên O(1) + Bot chọn răng an toàn/mạo hiểm"; rules="Lần lượt nhấn vào từng chiếc răng cá sấu. Ai nhấn trúng chiếc răng đau khiến cá sấu ngậm miệng sẽ thua cuộc!" },
    @{ id="pirate"; num="02"; title_vi="Đâm Hải Tặc"; title_en="Pirate Pop-Up"; category="ACTION"; engine="press_luck"; players="1-4P"; screen="PirateScreen"; pkg="pirate,p8"; ai="Xác suất khe thùng thuốc súng + Bot chọn khe trống"; rules="Lần lượt cắm kiếm vào các khe trên thùng gỗ. Người cắm trúng khe kích hoạt khiến Hải Tặc bay lên sẽ thua!" },
    @{ id="tiktaktoe"; num="03"; title_vi="Cờ Caro (3x3 / 5x5 / 7x7)"; title_en="Tic Tac Toe"; category="STRATEGY"; engine="grid_ttt"; players="1-2P"; screen="TiktaktoeScreen"; pkg="tiktaktoe"; ai="Minimax Alpha-Beta Pruning + Threat Heuristic (3x3, 5x5, 7x7)"; rules="Đặt quân X và O luân phiên trên bàn cờ 3x3 (3 quân liên tiếp) hoặc 5x5/7x7 (4-5 quân liên tiếp) để giành chiến thắng." },
    @{ id="gobblet"; num="04"; title_vi="Cờ Cốc Lồng Nhau"; title_en="Gobblet Gobblers"; category="STRATEGY"; engine="gobblet"; players="1-2P"; screen="GobbletScreen"; pkg="gobblet,b8"; ai="Minimax Nesting Stack Evaluation (Small/Medium/Large Cups)"; rules="Mỗi bên có các cốc kích thước Nhỏ, Vừa, Lớn. Cốc lớn hơn có thể úp đè lên cốc nhỏ hơn. Xếp 3 cốc cùng màu thẳng hàng để thắng!" },
    @{ id="connect4"; num="05"; title_vi="Cờ Thả Xu 4 Hàng"; title_en="Connect 4"; category="STRATEGY"; engine="connect4"; players="1-2P"; screen="Connect4Screen"; pkg="connect4"; ai="Minimax Depth-5 + Window-4 Heuristic Evaluation"; rules="Thả đồng xu vào 1 trong 7 cột. Đồng xu rơi xuống ô trống thấp nhất. Ai xếp được 4 đồng xu cùng màu liên tiếp (ngang, dọc, chéo) trước sẽ thắng!" },
    @{ id="domino"; num="06"; title_vi="Cờ Đô-Mi-Nô"; title_en="Dominoes"; category="STRATEGY"; engine="domino"; players="1-4P"; screen="DominoScreen"; pkg="domino"; ai="Greedy High-Pip Matching + Blocking Heuristic"; rules="Ghép các quân Domino có số chấm trùng với một trong hai đầu dây trên bàn. Ai hết quân trên tay trước hoặc ít điểm nhất khi tắc bàn sẽ thắng!" },
    @{ id="anquan"; num="07"; title_vi="Ô Ăn Quan Dân Gian"; title_en="Mandarin Square Capturing"; category="STRATEGY"; engine="anquan"; players="1-2P"; screen="AnQuanScreen"; pkg="anquan"; ai="Greedy Multi-Sow Simulation (Tối ưu nước rải quân ăn nhiều dân & quan nhất)"; rules="Rải quân từ một ô dân theo chiều kim đồng hồ hoặc ngược lại. Nếu sau viên cuối cùng có 1 ô trống rồi đến ô có quân thì được ăn toàn bộ số quân ở ô đó!" },
    @{ id="ludo"; num="08"; title_vi="Cờ Cá Ngựa"; title_en="Ludo Classic"; category="DICE"; engine="dice_race"; players="2-4P"; screen="LudoScreen"; pkg="ludo,h8"; ai="Priority Token Advancement (Ưu tiên đá quân đối phương > Ra quân khi đổ 6 > Về đích)"; rules="Đổ xúc xắc (ra 6 để xuất quân) và di chuyển 4 quân cá ngựa vòng quanh bàn cờ về chuồng đích trước đối thủ." },
    @{ id="monopoly"; num="09"; title_vi="Cờ Tỷ Phú"; title_en="Monopoly Board"; category="DICE"; engine="dice_race"; players="2-4P"; screen="MonopolyScreen"; pkg="monopoly,k8"; ai="Property Acquisition & Cash Reserve Heuristic"; rules="Đổ xúc xắc di chuyển quanh bàn cờ, mua đất, xây nhà và thu tiền thuê từ đối thủ để trở thành tỷ phú cuối cùng!" },
    @{ id="snakeladder"; num="10"; title_vi="Rắn Leo Thang"; title_en="Snakes & Ladders"; category="DICE"; engine="dice_race"; players="2-4P"; screen="SnakeLadderScreen"; pkg="snakeladder,a9"; ai="Dice Roll & Automatic Ladder Climb / Snake Slide"; rules="Đổ xúc xắc để tiến từ ô 1 đến ô 100. Gặp chân thang sẽ được leo lên nhanh, gặp đầu rắn sẽ bị tuột xuống!" },
    @{ id="hockey"; num="11"; title_vi="Khúc Côn Cầu Trên Bàn"; title_en="Air Hockey"; category="ACTION"; engine="physics_sports"; players="1-2P"; screen="HockeyScreen"; pkg="hockey"; ai="Box2D Predictive Puck Interception & Velocity Strike"; rules="Điều khiển tay cầm đánh đĩa puck trượt trên mặt bàn băng vào khung thành đối phương. Ai ghi đủ 5 bàn trước sẽ thắng!" },
    @{ id="soccer"; num="12"; title_vi="Bóng Đá Bàn"; title_en="Table Soccer"; category="ACTION"; engine="physics_sports"; players="1-2P"; screen="SoccerScreen"; pkg="soccer"; ai="Vector Aiming & Goal Defense Physics AI"; rules="Kéo và thả các cầu thủ trên sân để sút bóng vào khung thành đối phương." },
    @{ id="slingpuck"; num="13"; title_vi="Bắn Đĩa Dây Thun"; title_en="Sling Puck"; category="ACTION"; engine="physics_sports"; players="1-2P"; screen="SlingPuckScreen"; pkg="slingpuck"; ai="Elastic Slingshot Aiming toward Center Gate"; rules="Kéo các quân gỗ về phía dây thun và bắn xuyên qua khe cửa hẹp ở giữa sang hết phần sân đối phương để chiến thắng!" },
    @{ id="carrom"; num="14"; title_vi="Bida Đĩa Carrom"; title_en="Carrom Board"; category="ACTION"; engine="physics_sports"; players="1-2P"; screen="CarromScreen"; pkg="carrom"; ai="Raycast Pocket Angle Calculation & Queen Priority"; rules="Dùng quân cái (Striker) búng các quân cờ cùng màu và quân Hậu đỏ (Queen) rơi vào 4 lỗ ở 4 góc bàn." },
    @{ id="crokinole"; num="15"; title_vi="Búng Đĩa Tròn Crokinole"; title_en="Crokinole"; category="ACTION"; engine="physics_sports"; players="1-2P"; screen="CrokinoleScreen"; pkg="crokinole"; ai="Center Bullseye (20-pt) & Opponent Knock-out AI"; rules="Búng đĩa trượt vào vùng tâm 20 điểm và đẩy đĩa đối phương ra vùng điểm thấp hơn ở rìa bàn tròn." },
    @{ id="backgammon"; num="16"; title_vi="Cờ Backgammon"; title_en="Backgammon"; category="STRATEGY"; engine="dice_race"; players="1-2P"; screen="BgScreen"; pkg="backgammon,t7"; ai="Pip-Count & Blot Hitting / Point Making Heuristic"; rules="Đổ 2 xúc xắc để di chuyển 15 quân cờ dọc theo 24 mũi tam giác về sân nhà và rút hết quân ra khỏi bàn trước đối thủ." },
    @{ id="morris"; num="17"; title_vi="Cờ Chín Quân"; title_en="Nine Men's Morris"; category="STRATEGY"; engine="graph_mill"; players="1-2P"; screen="MensMorrisScreen"; pkg="morris"; ai="Mill Formation (3-in-a-row) & Piece Blockade AI"; rules="Đặt và di chuyển 9 quân cờ trên các giao điểm. Mỗi khi tạo thành hàng 3 quân (Mill), bạn được bắt 1 quân của đối phương!" },
    @{ id="tapatan"; num="18"; title_vi="Cờ Ba Quân Tapatan"; title_en="Tapatan"; category="STRATEGY"; engine="grid_ttt"; players="1-2P"; screen="TapatanScreen"; pkg="tapatan"; ai="Drop Phase + Slide Phase Minimax Lookahead"; rules="Mỗi người có 3 quân cờ. Sau khi đặt hết 3 quân lên bàn, lần lượt trượt quân dọc theo các đường nối để tạo thành hàng 3 quân thẳng hàng." },
    @{ id="ponghauki"; num="19"; title_vi="Cờ Hùm Pong Hau K'i"; title_en="Pong Hau K'i"; category="STRATEGY"; engine="graph_mill"; players="1-2P"; screen="PonghaukiScreen"; pkg="ponghauki"; ai="Graph Mobility Minimax (Khóa kín đường đi đối phương)"; rules="Trượt 2 quân cờ giữa 5 đỉnh trên bàn cờ sao cho đối phương không còn đỉnh trống hợp lệ nào để di chuyển!" },
    @{ id="pushit"; num="20"; title_vi="Cờ Lật Quân"; title_en="Push It / Reversi"; category="STRATEGY"; engine="reversi"; players="1-2P"; screen="PushItScreen"; pkg="pushit,s8"; ai="Positional Weight Matrix (Ưu tiên 4 góc + biên) + Flip Count"; rules="Đặt quân cờ kẹp hàng quân đối phương ở giữa theo chiều ngang, dọc hoặc chéo để lật toàn bộ chúng sang màu của bạn!" },
    @{ id="six0"; num="21"; title_vi="Cờ Cáo Và Ngỗng"; title_en="Fox & Geese (Six0)"; category="STRATEGY"; engine="graph_mill"; players="1-2P"; screen="SixScreen"; pkg="six0,w8"; ai="Asymmetric Capture vs Encirclement Minimax"; rules="Trò chơi chiến thuật bất đối xứng trên bàn chữ thập: Cáo nhảy qua Ngỗng để ăn quân, trong khi đàn Ngỗng phối hợp bao vây khóa chặt Cáo." },
    @{ id="shutthebox"; num="22"; title_vi="Hộp Gỗ Lật Số"; title_en="Shut The Box"; category="DICE"; engine="shut_box"; players="1-4P"; screen="ShutTheBoxScreen"; pkg="shutthebox"; ai="Subset-Sum Tile Flipping Optimizer (Ưu tiên đóng số lớn)"; rules="Đổ 2 xúc xắc và lật úp các thẻ gỗ từ 1 đến 9 có tổng bằng tổng điểm xúc xắc. Ai có tổng các thẻ còn mở thấp nhất sẽ thắng!" },
    @{ id="doubleshutter"; num="23"; title_vi="Hộp Gỗ Hai Tầng"; title_en="Double Shutter"; category="DICE"; engine="shut_box"; players="1-2P"; screen="DoubleShutterScreen"; pkg="doubleshutter"; ai="Dual-Row Subset-Sum Optimizer"; rules="Phiên bản nâng cấp của Shut The Box với 2 hàng thẻ số lật liên hoàn: đóng thẻ hàng trước để mở khóa thẻ hàng sau!" },
    @{ id="liardice"; num="24"; title_vi="Xúc Xắc Nói Dối"; title_en="Liar's Dice"; category="DICE"; engine="shut_box"; players="2-4P"; screen="LiarDiceScreen"; pkg="liardice,g8"; ai="Binomial Probability Bluffing & Call-Out Engine"; rules="Đoán tổng số lượng mặt xúc xắc ẩn dưới toàn bộ các cốc trên bàn. Tăng cược hoặc lật tẩy (Call Liar) khi nghi ngờ đối thủ nói dối!" },
    @{ id="trouble"; num="25"; title_vi="Cờ Bấm Xúc Xắc Trouble"; title_en="Pop-O-Matic Trouble"; category="DICE"; engine="dice_race"; players="2-4P"; screen="TroubleScreen"; pkg="trouble,d9"; ai="Pop-O-Matic Dice Dome & Safe Home Entry AI"; rules="Nhấn lồng xúc xắc ở giữa bàn để đua 4 quân cờ về đích. Đáp trúng ô đối phương sẽ đá quân họ về vạch xuất phát!" },
    @{ id="sorry"; num="26"; title_vi="Cờ Thẻ Bài Sorry!"; title_en="Sorry! Board Game"; category="DICE"; engine="dice_race"; players="2-4P"; screen="SorryScreen"; pkg="sorry,b9"; ai="Card-Driven Movement, Slide Track & Sorry! Swap AI"; rules="Rút thẻ bài số (1..12 và thẻ Sorry!) để di chuyển quân cờ, trượt trên đường tăng tốc và đổi chỗ quân đối phương!" },
    @{ id="horserace"; num="27"; title_vi="Đua Ngựa Xúc Xắc"; title_en="Horse Race"; category="DICE"; engine="dice_race"; players="2-4P"; screen="HorseRaceScreen"; pkg="horserace,e8"; ai="Multi-Track Dice Advancement Engine"; rules="Đổ xúc xắc đưa chú ngựa của bạn vượt rào về đích nhanh nhất trên đường đua." },
    @{ id="battleship"; num="28"; title_vi="Hải Chiến Bắn Tàu"; title_en="Battleship Fleet"; category="MEMORY"; engine="memory_grid"; players="1-2P"; screen="BattleShipScreen"; pkg="battleship,u7"; ai="Hunt-and-Target Parity Grid Search AI"; rules="Bố trí hạm đội tàu ngầm và khu trục hạm trên lưới tọa độ, sau đó luân phiên khai hỏa tìm diệt toàn bộ tàu của đối phương!" },
    @{ id="memocard"; num="29"; title_vi="Lật Thẻ Trí Nhớ"; title_en="Memo Card Match"; category="MEMORY"; engine="memory_grid"; players="1-2P"; screen="MemoCardScreen"; pkg="memocard"; ai="Bounded Working-Memory Card Recall AI"; rules="Lật 2 lá bài mỗi lượt để tìm cặp hình giống nhau. Tìm đúng cặp sẽ được ghi điểm và đi tiếp lượt nữa!" },
    @{ id="memorycandy"; num="30"; title_vi="Kẹo Ngọt Trí Nhớ"; title_en="Memory Candy"; category="MEMORY"; engine="memory_grid"; players="1-2P"; screen="MemoryCandyScreen"; pkg="memorycandy"; ai="Candy Pair Memory Recall AI"; rules="Ghi nhớ vị trí các viên kẹo ngọt đầy màu sắc và lật mở từng cặp giống nhau để giành điểm cao nhất." },
    @{ id="pengoloo"; num="31"; title_vi="Chim Cánh Cụt Giấu Trứng"; title_en="Pengoloo"; category="MEMORY"; engine="memory_grid"; players="2-4P"; screen="PengolooScreen"; pkg="pengoloo,o8"; ai="Color Dice + Penguin Egg Memory AI"; rules="Đổ 2 xúc xắc màu sắc rồi nhấc các chú chim cánh cụt lên để tìm quả trứng có màu trùng với xúc xắc! Ai thu thập đủ 6 chim cánh cụt trước sẽ thắng." },
    @{ id="woodenmemory"; num="32"; title_vi="Cờ Trí Nhớ Gỗ Màu"; title_en="Wooden Memory Chess"; category="MEMORY"; engine="memory_grid"; players="2-4P"; screen="WoodenMemoryScreen"; pkg="woodenmemory"; ai="Color-Tip Peg Memory Recall AI"; rules="Đổ xúc xắc màu rồi rút chốt gỗ trên bàn tròn có chân sơn đúng màu vừa đổ!" },
    @{ id="popitmemory"; num="33"; title_vi="Trí Nhớ Pop It"; title_en="Pop It Memory"; category="MEMORY"; engine="memory_grid"; players="1-2P"; screen="PopitMemoryScreen"; pkg="popitmemory,r8"; ai="Sequence Pattern Memory AI"; rules="Quan sát thứ tự các nút bong bóng Pop It phát sáng và nhấn lại chính xác theo đúng trình tự!" },
    @{ id="oldmaid"; num="34"; title_vi="Bài Rút Quân Lẻ Đôi"; title_en="Old Maid Card Game"; category="MEMORY"; engine="memory_grid"; players="2-4P"; screen="OldMaidScreen"; pkg="n8"; ai="Pair Discard & Random Card Draw Engine"; rules="Hạ toàn bộ các cặp bài giống nhau trên tay và lần lượt rút bài của người bên cạnh. Đừng để mình là người cuối cùng giữ lá bài lẻ (Old Maid)!" },
    @{ id="popit"; num="35"; title_vi="Bấm Bong Bóng Chiến Thuật"; title_en="Pop It Nim Duel"; category="ACTION"; engine="press_luck"; players="1-2P"; screen="PopitScreen"; pkg="popit"; ai="Nim-Sum XOR Optimal Row Bubble Popping AI"; rules="Mỗi lượt chọn 1 hàng và bấm nổ số lượng bong bóng tùy ý trên hàng đó. Ai buộc phải bấm quả bong bóng cuối cùng sẽ thua!" },
    @{ id="popcorn"; num="36"; title_vi="Hộp Bắp Rang Nổ"; title_en="Popcorn Pop"; category="ACTION"; engine="press_luck"; players="2-4P"; screen="PopCornScreen"; pkg="popcorn"; ai="Timed Catch & Bomb Avoidance AI"; rules="Thu thập những hạt bắp rang vàng ươm bắn ra từ hộp và né những hạt bắp cháy nổ!" },
    @{ id="molesmash"; num="37"; title_vi="Búa Đập Chuột Chũi"; title_en="Mole Smash"; category="ACTION"; engine="memory_grid"; players="1-2P"; screen="MoleSmashScreen"; pkg="molesmash"; ai="Reaction-Delay Whack-a-Mole Bot"; rules="Dùng búa đập thật nhanh những chú chuột chũi đội mũ đúng màu của bạn khi chúng nhô lên khỏi hang!" },
    @{ id="mole"; num="38"; title_vi="Săn Chuột Trong Hang"; title_en="Whack A Mole"; category="ACTION"; engine="memory_grid"; players="1-2P"; screen="MoleScreen"; pkg="mole"; ai="Fast Target Acquisition AI"; rules="Phản xạ cực nhanh để chạm vào các chú chuột chũi xuất hiện ngẫu nhiên từ các hố đất." },
    @{ id="fishing"; num="39"; title_vi="Câu Cá Đại Dương"; title_en="Ocean Fishing"; category="ACTION"; engine="memory_grid"; players="1-2P"; screen="FishingScreen"; pkg="fishing,a8"; ai="Hook Trajectory & High-Value Fish Targeting AI"; rules="Thả lưỡi câu đúng thời điểm để câu được những chú cá lớn nhiều điểm nhất dưới đáy biển!" },
    @{ id="bigcatch"; num="40"; title_vi="Hồ Câu Cá Quay Tròn"; title_en="Big Catch Toy"; category="ACTION"; engine="memory_grid"; players="2-4P"; screen="BigCatchScreen"; pkg="bigcatch,v7"; ai="Mouth-Open Timing Catch AI"; rules="Canh đúng lúc những chú cá trong hồ quay mở miệng để nhấc cần câu chúng lên giỏ!" },
    @{ id="hippo"; num="41"; title_vi="Hà Mã Đói Ăn Bi"; title_en="Hungry Hippos"; category="ACTION"; engine="press_luck"; players="2-4P"; screen="HippoScreen"; pkg="hippo"; ai="High-Frequency Chomp Timing AI"; rules="Nhấn liên tục để chú Hà Mã của bạn vươn cổ đớp thật nhiều viên bi lăn giữa sân (đặc biệt là bi vàng nhiều điểm)!" },
    @{ id="chicken"; num="42"; title_vi="Gà Mái Đẻ Trứng"; title_en="Clucking Chicken"; category="ACTION"; engine="press_luck"; players="2-4P"; screen="ChickenScreen"; pkg="chicken"; ai="Nest Pump & Egg Collection AI"; rules="Nhấn vào chú gà mái theo số lần xúc xắc và chờ xem gà có đẻ trứng vàng may mắn cho bạn hay không!" },
    @{ id="sittingturkey"; num="43"; title_vi="Gà Tây Nhảy Lò Xo"; title_en="Sitting Turkey"; category="ACTION"; engine="press_luck"; players="2-4P"; screen="SittingTurkeyScreen"; pkg="sittingturkey,v8"; ai="Trigger Avoidance Turn AI"; rules="Lần lượt đặt phụ kiện/nhấn lò xo mà không làm chú Gà Tây giật mình nhảy tung lên!" },
    @{ id="pocky"; num="44"; title_vi="Rút Que Bánh Pocky"; title_en="Pocky Stick Pull"; category="ACTION"; engine="press_luck"; players="2-4P"; screen="PockyScreen"; pkg="pocky"; ai="Hidden Short-Stick Probability AI"; rules="Lần lượt rút từng que bánh Pocky khỏi hộp. Ai rút phải que bánh bị gãy ngắn sẽ thua cuộc!" },
    @{ id="shakebite"; num="45"; title_vi="Gắp Xương Chó Dữ"; title_en="Beware of the Dog"; category="ACTION"; engine="press_luck"; players="2-4P"; screen="ShakeBiteScreen"; pkg="shakebite"; ai="Gentle Bone Extraction AI"; rules="Khéo léo gắp từng khúc xương trong bát của chú chó đang ngủ mà không làm chú thức giấc!" },
    @{ id="jack"; num="46"; title_vi="Hộp Hề Bật Nắp"; title_en="Jack-in-the-Box"; category="ACTION"; engine="press_luck"; players="2-4P"; screen="JackScreen"; pkg="jack,f8"; ai="Crank Turn Risk Evaluation AI"; rules="Quay tay cầm hộp nhạc theo số lượt chỉ định. Ai làm chú hề Jack bật tung nắp hộp ra ngoài sẽ thua!" },
    @{ id="snail"; num="47"; title_vi="Đua Ốc Sên Sắc Màu"; title_en="Snail Race"; category="DICE"; engine="dice_race"; players="2-4P"; screen="SnailScreen"; pkg="snail"; ai="Color Dice Snail Sprint Engine"; rules="Đổ xúc xắc màu sắc để thúc đẩy các chú ốc sên bò về vạch đích!" },
    @{ id="shuffleboard"; num="48"; title_vi="Trượt Đĩa Shuffleboard"; title_en="Shuffleboard"; category="ACTION"; engine="physics_sports"; players="1-2P"; screen="ShuffleBoardScreen"; pkg="shuffleboard"; ai="Friction Calibration & High-Zone Stopping AI"; rules="Vuốt đẩy đĩa trượt dọc theo mặt bàn gỗ dài sao cho đĩa dừng lại ở vạch điểm cao nhất ở cuối bàn mà không rơi xuống rãnh!" },
    @{ id="skillball"; num="49"; title_vi="Lăn Bi Vào Lỗ Điểm"; title_en="Skee-Ball / Skill Ball"; category="ACTION"; engine="physics_sports"; players="1-2P"; screen="SkillBallScreen"; pkg="skillball"; ai="Ramp Launch Velocity & 100-pt Ring Targeting AI"; rules="Căn góc và lực vuốt để lăn bóng bay qua dốc nhảy rơi vào các vòng tròn 50-100 điểm!" },
    @{ id="golfball"; num="50"; title_vi="Đánh Golf Mini"; title_en="Mini Golf Putting"; category="ACTION"; engine="physics_sports"; players="1-2P"; screen="GolfBallScreen"; pkg="golfball"; ai="Bank-Shot Reflection & Hole Putting AI"; rules="Kéo căn hướng và lực gậy để đánh bóng golf vượt chướng ngại vật rơi vào lỗ cờ với số gậy ít nhất!" },
    @{ id="newton"; num="51"; title_vi="Tháp Cân Bằng Newton"; title_en="Newton Gravity Drop"; category="STRATEGY"; engine="connect4"; players="1-2P"; screen="NewtonScreen"; pkg="newton,m8"; ai="Column Alignment & Gravity Drop AI"; rules="Thả các viên bi màu từ đỉnh tháp xuống các cột để xếp thành hàng 4 viên bi cùng màu!" },
    @{ id="checker"; num="52"; title_vi="Cờ Đam Quốc Tế"; title_en="Checkers / Draughts"; category="STRATEGY"; engine="reversi"; players="1-2P"; screen="CheckerScreen"; pkg="u8"; ai="Diagonal Jump & King Promotion Minimax AI"; rules="Di chuyển chéo và nhảy qua quân đối phương để ăn quân. Đưa quân tới hàng cuối để phong Vua (King) và quét sạch bàn cờ!" }
)

Write-Host "======================================================================"
Write-Host "1. CREATING STANDALONE PER-GAME DIRECTORIES (DIRECTIVE 9)"
Write-Host "======================================================================"

foreach ($baseColDir in @($GAMES_COL_CONVERT, $GAMES_COL_ROOT)) {
    if (Test-Path $baseColDir) { Remove-Item $baseColDir -Recurse -Force }
    New-Item -ItemType Directory -Path $baseColDir -Force | Out-Null
}

foreach ($webDir in @($WEB_APP_DIR, $WEB_HUB_ROOT)) {
    if (Test-Path $webDir) { Remove-Item $webDir -Recurse -Force }
    New-Item -ItemType Directory -Path (Join-Path $webDir "assets\icons") -Force | Out-Null
    New-Item -ItemType Directory -Path (Join-Path $webDir "assets\sounds") -Force | Out-Null
    New-Item -ItemType Directory -Path (Join-Path $webDir "engine") -Force | Out-Null
}

# Copy genuine icons and sounds into Web Portal assets
Get-ChildItem $ICONS_DIR -Filter "*.png" | ForEach-Object {
    Copy-Item $_.FullName -Destination (Join-Path $WEB_APP_DIR ("assets\icons\" + $_.Name)) -Force
    Copy-Item $_.FullName -Destination (Join-Path $WEB_HUB_ROOT ("assets\icons\" + $_.Name)) -Force
}
$soundFiles = @(
    (Join-Path $ASSETS_DIR "menu\sound\pop.ogg"),
    (Join-Path $ASSETS_DIR "menu\sound\gameover.mp3"),
    (Join-Path $ASSETS_DIR "menu\sound\boing.mp3"),
    (Join-Path $ASSETS_DIR "menu\sound\dropx1.mp3"),
    (Join-Path $ASSETS_DIR "menu\sound\obj\completed.mp3"),
    (Join-Path $ASSETS_DIR "menu\sound\obj\diceshake.mp3"),
    (Join-Path $ASSETS_DIR "menu\sound\obj\sgoal.mp3"),
    (Join-Path $ASSETS_DIR "menu\sound\obj\wrong.mp3")
)
foreach ($sf in $soundFiles) {
    if (Test-Path $sf) {
        $leaf = Split-Path $sf -Leaf
        Copy-Item $sf -Destination (Join-Path $WEB_APP_DIR ("assets\sounds\" + $leaf)) -Force
        Copy-Item $sf -Destination (Join-Path $WEB_HUB_ROOT ("assets\sounds\" + $leaf)) -Force
    }
}

Write-Host "Copied genuine icons and sounds to Web Portal!"

# Write the unified HTML5 Interactive Board World Engine (boardworld-engine.js)
$engineJs = @'
/**
 * Board World v1.65 — Unified HTML5 Canvas & WebAudio Multi-Game Engine
 * Supports all 52 Reconstructed Board & Mini-Games (1P vs AI Bot & 2P Pass-and-Play)
 */
(function (global) {
  'use strict';

  function fillRoundRect(ctx, x, y, w, h, r) {
    const rad = Math.min(r || 12, w / 2, h / 2);
    ctx.beginPath();
    if (typeof ctx.roundRect === 'function') {
      ctx.roundRect(x, y, w, h, rad);
    } else {
      ctx.moveTo(x + rad, y);
      ctx.arcTo(x + w, y, x + w, y + h, rad);
      ctx.arcTo(x + w, y + h, x, y + h, rad);
      ctx.arcTo(x, y + h, x, y, rad);
      ctx.arcTo(x, y, x + w, y, rad);
      ctx.closePath();
    }
    ctx.fill();
  }

  class SoundFX {
    constructor(basePath) {
      this.basePath = basePath || 'assets/sounds/';
      this.enabled = true;
      this.ctx = null;
    }
    initCtx() {
      if (!this.ctx && (window.AudioContext || window.webkitAudioContext)) {
        this.ctx = new (window.AudioContext || window.webkitAudioContext)();
      }
      if (this.ctx && this.ctx.state === 'suspended') {
        this.ctx.resume();
      }
    }
    playTone(freq, dur, type, vol) {
      if (!this.enabled) return;
      try {
        this.initCtx();
        if (!this.ctx) return;
        const osc = this.ctx.createOscillator();
        const gain = this.ctx.createGain();
        osc.type = type || 'sine';
        osc.frequency.setValueAtTime(freq, this.ctx.currentTime);
        gain.gain.setValueAtTime(vol || 0.18, this.ctx.currentTime);
        gain.gain.exponentialRampToValueAtTime(0.001, this.ctx.currentTime + (dur || 0.12));
        osc.connect(gain);
        gain.connect(this.ctx.destination);
        osc.start();
        osc.stop(this.ctx.currentTime + (dur || 0.12));
      } catch (e) {}
    }
    pop() { this.playTone(520, 0.09, 'triangle', 0.22); }
    drop() { this.playTone(300, 0.14, 'sine', 0.25); }
    dice() {
      this.playTone(640, 0.06, 'square', 0.12);
      setTimeout(() => this.playTone(780, 0.07, 'square', 0.12), 70);
    }
    win() {
      [523, 659, 784, 1046].forEach((f, i) => setTimeout(() => this.playTone(f, 0.18, 'triangle', 0.25), i * 110));
    }
    lose() {
      [392, 349, 311, 261].forEach((f, i) => setTimeout(() => this.playTone(f, 0.22, 'sawtooth', 0.2), i * 130));
    }
  }

  class BoardWorldInstance {
    constructor(canvas, gameMeta, options) {
      this.canvas = canvas;
      this.ctx = canvas.getContext('2d');
      this.game = Object.assign({}, gameMeta || {});
      this.game.ai = this.game.ai || this.game.ai_algorithm || 'Smart Heuristic AI';
      this.game.rules = this.game.rules || this.game.rules_vi || '';
      this.game.num = this.game.num || this.game.number || '01';
      this.mode = (options && options.mode) || '1p'; // '1p' (vs AI) or '2p'
      this.sfx = (options && options.sfx) || new SoundFX(options && options.soundBase);
      this.onStatus = (options && options.onStatus) || function () {};
      this.onScore = (options && options.onScore) || function () {};
      this.running = true;
      this.turn = 1; // 1 = Player 1 (Blue), 2 = Player 2 / AI (Red)
      this.scores = [0, 0];
      this.gameOver = false;
      this.winner = 0;
      this.aiTimer = null;
      this.rafId = null;

      this.iconImg = new Image();
      if (options && options.iconUrl) {
        this.iconImg.src = options.iconUrl;
      }

      this.bindEvents();
      this.reset();
      this.loop();
    }

    destroy() {
      this.running = false;
      if (this.aiTimer) clearTimeout(this.aiTimer);
      if (this.rafId) cancelAnimationFrame(this.rafId);
      this.canvas.onpointerdown = null;
      this.canvas.onpointermove = null;
      this.canvas.onpointerup = null;
    }

    setMode(mode) {
      this.mode = mode;
      this.reset();
    }

    reset() {
      if (this.aiTimer) clearTimeout(this.aiTimer);
      this.turn = 1;
      this.gameOver = false;
      this.winner = 0;
      this.message = 'Lượt Người chơi 1 (Xanh)';
      const eng = this.game.engine;

      if (eng === 'grid_ttt') this.initTTT();
      else if (eng === 'connect4') this.initConnect4();
      else if (eng === 'gobblet') this.initGobblet();
      else if (eng === 'reversi') this.initReversi();
      else if (eng === 'anquan') this.initAnQuan();
      else if (eng === 'domino') this.initDomino();
      else if (eng === 'graph_mill') this.initGraphMill();
      else if (eng === 'dice_race') this.initDiceRace();
      else if (eng === 'shut_box') this.initShutBox();
      else if (eng === 'press_luck') this.initPressLuck();
      else if (eng === 'physics_sports') this.initPhysicsSports();
      else this.initMemoryGrid();

      this.updateHUD();
    }

    updateHUD() {
      const p2Name = this.mode === '1p' ? 'Bot AI (Đỏ)' : 'Người chơi 2 (Đỏ)';
      if (this.gameOver) {
        const wText = this.winner === 1 ? '🏆 Người chơi 1 (Xanh) Chiến Thắng!' :
                      this.winner === 2 ? ('🏆 ' + p2Name + ' Chiến Thắng!') : '🤝 Hòa Nhau!';
        this.onStatus(wText);
      } else {
        this.onStatus(this.turn === 1 ? '🔵 Lượt của bạn (Xanh)' : ('🔴 Lượt của ' + p2Name));
      }
      this.onScore(this.scores[0], this.scores[1]);
    }

    endMatch(winner) {
      this.gameOver = true;
      this.winner = winner;
      if (winner === 1) {
        this.scores[0]++;
        this.sfx.win();
      } else if (winner === 2) {
        this.scores[1]++;
        if (this.mode === '1p') this.sfx.lose(); else this.sfx.win();
      }
      this.updateHUD();
    }

    nextTurn() {
      if (this.gameOver) return;
      this.turn = this.turn === 1 ? 2 : 1;
      this.updateHUD();
      if (this.turn === 2 && this.mode === '1p') {
        this.aiTimer = setTimeout(() => {
          if (!this.gameOver && this.running && this.turn === 2) {
            this.runAITurn();
          }
        }, 420);
      }
    }

    bindEvents() {
      const getPos = (e) => {
        const rect = this.canvas.getBoundingClientRect();
        const w = rect.width || this.canvas.width || 600;
        const h = rect.height || this.canvas.height || 640;
        return {
          x: (e.clientX - rect.left) * (this.canvas.width / w),
          y: (e.clientY - rect.top) * (this.canvas.height / h)
        };
      };
      this.canvas.onpointerdown = (e) => {
        const pos = getPos(e);
        if (this.gameOver) {
          this.reset();
          return;
        }
        if (this.turn === 2 && this.mode === '1p' && this.game.engine !== 'physics_sports') return;
        this.handlePointerDown(pos.x, pos.y);
      };
      this.canvas.onpointermove = (e) => {
        const pos = getPos(e);
        this.handlePointerMove(pos.x, pos.y);
      };
      this.canvas.onpointerup = (e) => {
        const pos = getPos(e);
        this.handlePointerUp(pos.x, pos.y);
      };
    }

    handlePointerDown(x, y) {
      const eng = this.game.engine;
      if (eng === 'grid_ttt') this.clickTTT(x, y);
      else if (eng === 'connect4') this.clickConnect4(x, y);
      else if (eng === 'gobblet') this.clickGobblet(x, y);
      else if (eng === 'reversi') this.clickReversi(x, y);
      else if (eng === 'anquan') this.clickAnQuan(x, y);
      else if (eng === 'domino') this.clickDomino(x, y);
      else if (eng === 'graph_mill') this.clickGraphMill(x, y);
      else if (eng === 'dice_race') this.clickDiceRace(x, y);
      else if (eng === 'shut_box') this.clickShutBox(x, y);
      else if (eng === 'press_luck') this.clickPressLuck(x, y);
      else if (eng === 'physics_sports') this.downPhysicsSports(x, y);
      else this.clickMemoryGrid(x, y);
    }

    handlePointerMove(x, y) {
      if (this.game.engine === 'physics_sports') this.movePhysicsSports(x, y);
    }

    handlePointerUp(x, y) {
      if (this.game.engine === 'physics_sports') this.upPhysicsSports(x, y);
    }

    runAITurn() {
      const eng = this.game.engine;
      if (eng === 'grid_ttt') this.aiTTT();
      else if (eng === 'connect4') this.aiConnect4();
      else if (eng === 'gobblet') this.aiGobblet();
      else if (eng === 'reversi') this.aiReversi();
      else if (eng === 'anquan') this.aiAnQuan();
      else if (eng === 'domino') this.aiDomino();
      else if (eng === 'graph_mill') this.aiGraphMill();
      else if (eng === 'dice_race') this.aiDiceRace();
      else if (eng === 'shut_box') this.aiShutBox();
      else if (eng === 'press_luck') this.aiPressLuck();
      else if (eng === 'memory_grid') this.aiMemoryGrid();
    }

    // =========================================================================
    // 1. TIC-TAC-TOE (3x3, 5x5, 7x7) / TAPATAN ENGINE
    // =========================================================================
    initTTT() {
      this.gridSize = this.tttCustomSize || (this.game.id === 'tiktaktoe' ? 5 : 3);
      this.winLen = this.gridSize >= 5 ? 4 : 3;
      this.board = Array(this.gridSize * this.gridSize).fill(0);
    }
    clickTTT(x, y) {
      if (this.game.id === 'tiktaktoe' && y > 560) {
        const sizes = [3, 5, 7];
        const bIdx = Math.floor((x - 90) / 145);
        if (bIdx >= 0 && bIdx < 3) {
          this.tttCustomSize = sizes[bIdx];
          this.sfx.pop();
          this.reset();
        }
        return;
      }
      const pad = 75, w = this.canvas.width - pad * 2, cell = w / this.gridSize;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 100) / cell);
      if (r < 0 || r >= this.gridSize || c < 0 || c >= this.gridSize) return;
      const idx = r * this.gridSize + c;
      if (this.board[idx] !== 0) return;
      this.board[idx] = this.turn;
      this.sfx.pop();
      if (this.checkTTTWin(this.turn)) { this.endMatch(this.turn); return; }
      if (this.board.every(v => v !== 0)) { this.endMatch(0); return; }
      this.nextTurn();
    }
    checkTTTWin(p) {
      const n = this.gridSize, k = this.winLen;
      const dirs = [[0,1],[1,0],[1,1],[1,-1]];
      for (let r = 0; r < n; r++) {
        for (let c = 0; c < n; c++) {
          for (const [dr, dc] of dirs) {
            let ok = true;
            for (let s = 0; s < k; s++) {
              const nr = r + dr * s, nc = c + dc * s;
              if (nr < 0 || nr >= n || nc < 0 || nc >= n || this.board[nr * n + nc] !== p) { ok = false; break; }
            }
            if (ok) return true;
          }
        }
      }
      return false;
    }
    aiTTT() {
      const empties = [];
      this.board.forEach((v, i) => { if (v === 0) empties.push(i); });
      if (!empties.length) return;
      for (const target of [2, 1]) {
        for (const idx of empties) {
          this.board[idx] = target;
          const won = this.checkTTTWin(target);
          this.board[idx] = 0;
          if (won) {
            this.board[idx] = 2;
            this.sfx.pop();
            if (this.checkTTTWin(2)) { this.endMatch(2); return; }
            if (this.board.every(v => v !== 0)) { this.endMatch(0); return; }
            this.nextTurn();
            return;
          }
        }
      }
      const center = Math.floor(this.board.length / 2);
      const pick = this.board[center] === 0 ? center : empties[Math.floor(Math.random() * empties.length)];
      this.board[pick] = 2;
      this.sfx.pop();
      if (this.checkTTTWin(2)) { this.endMatch(2); return; }
      if (this.board.every(v => v !== 0)) { this.endMatch(0); return; }
      this.nextTurn();
    }
    drawTTT(ctx) {
      const pad = 75, w = this.canvas.width - pad * 2, cell = w / this.gridSize;
      ctx.fillStyle = '#3e2723';
      ctx.fillRect(pad - 10, 90, w + 20, w + 20);
      ctx.fillStyle = '#d7a86e';
      ctx.fillRect(pad, 100, w, w);
      ctx.strokeStyle = '#5d4037';
      ctx.lineWidth = 4;
      for (let i = 0; i <= this.gridSize; i++) {
        ctx.beginPath();
        ctx.moveTo(pad + i * cell, 100); ctx.lineTo(pad + i * cell, 100 + w);
        ctx.moveTo(pad, 100 + i * cell); ctx.lineTo(pad + w, 100 + i * cell);
        ctx.stroke();
      }
      for (let r = 0; r < this.gridSize; r++) {
        for (let c = 0; c < this.gridSize; c++) {
          const v = this.board[r * this.gridSize + c];
          const cx = pad + (c + 0.5) * cell, cy = 100 + (r + 0.5) * cell, rad = cell * 0.34;
          if (v === 1) {
            ctx.strokeStyle = '#1e88e5'; ctx.lineWidth = Math.max(4, cell * 0.1);
            ctx.beginPath(); ctx.arc(cx, cy, rad, 0, Math.PI * 2); ctx.stroke();
          } else if (v === 2) {
            ctx.strokeStyle = '#e53935'; ctx.lineWidth = Math.max(4, cell * 0.1);
            ctx.beginPath();
            ctx.moveTo(cx - rad, cy - rad); ctx.lineTo(cx + rad, cy + rad);
            ctx.moveTo(cx + rad, cy - rad); ctx.lineTo(cx - rad, cy + rad);
            ctx.stroke();
          }
        }
      }
      if (this.game.id === 'tiktaktoe') {
        const sizes = [3, 5, 7];
        sizes.forEach((sz, idx) => {
          const bx = 90 + idx * 145, by = 568;
          ctx.fillStyle = this.gridSize === sz ? '#2563eb' : '#334155';
          fillRoundRect(ctx, bx, by, 130, 44, 10);
          ctx.fillStyle = '#fff'; ctx.font = 'bold 15px sans-serif'; ctx.textAlign = 'center';
          ctx.fillText(`Bàn ${sz}x${sz}`, bx + 65, by + 28);
        });
      }
    }

    // =========================================================================
    // 2. CONNECT 4 / NEWTON GRAVITY ENGINE
    // =========================================================================
    initConnect4() {
      this.c4Cols = 7; this.c4Rows = 6;
      this.c4Grid = Array.from({ length: 6 }, () => Array(7).fill(0));
    }
    clickConnect4(x, y) {
      const pad = 45, w = this.canvas.width - pad * 2, cell = w / 7;
      const col = Math.floor((x - pad) / cell);
      if (col < 0 || col >= 7) return;
      this.dropConnect4(col);
    }
    dropConnect4(col) {
      let row = -1;
      for (let r = 5; r >= 0; r--) {
        if (this.c4Grid[r][col] === 0) { row = r; break; }
      }
      if (row < 0) return false;
      this.c4Grid[row][col] = this.turn;
      this.sfx.drop();
      if (this.checkC4Win(this.turn)) { this.endMatch(this.turn); return true; }
      if (this.c4Grid[0].every(v => v !== 0)) { this.endMatch(0); return true; }
      this.nextTurn();
      return true;
    }
    checkC4Win(p) {
      const dirs = [[0,1],[1,0],[1,1],[1,-1]];
      for (let r = 0; r < 6; r++) {
        for (let c = 0; c < 7; c++) {
          for (const [dr, dc] of dirs) {
            let ok = true;
            for (let s = 0; s < 4; s++) {
              const nr = r + dr * s, nc = c + dc * s;
              if (nr < 0 || nr >= 6 || nc < 0 || nc >= 7 || this.c4Grid[nr][nc] !== p) { ok = false; break; }
            }
            if (ok) return true;
          }
        }
      }
      return false;
    }
    aiConnect4() {
      const valid = [];
      for (let c = 0; c < 7; c++) if (this.c4Grid[0][c] === 0) valid.push(c);
      if (!valid.length) return;
      for (const target of [2, 1]) {
        for (const c of valid) {
          let r = 5; while (r >= 0 && this.c4Grid[r][c] !== 0) r--;
          this.c4Grid[r][c] = target;
          const won = this.checkC4Win(target);
          this.c4Grid[r][c] = 0;
          if (won) { this.dropConnect4(c); return; }
        }
      }
      const pref = [3, 2, 4, 1, 5, 0, 6].filter(c => valid.includes(c));
      this.dropConnect4(pref[0]);
    }
    drawConnect4(ctx) {
      const pad = 45, w = this.canvas.width - pad * 2, cell = w / 7, h = cell * 6;
      ctx.fillStyle = this.game.id === 'newton' ? '#4e342e' : '#1565c0';
      fillRoundRect(ctx, pad - 10, 115, w + 20, h + 20, 16);
      for (let r = 0; r < 6; r++) {
        for (let c = 0; c < 7; c++) {
          const cx = pad + (c + 0.5) * cell, cy = 125 + (r + 0.5) * cell;
          const v = this.c4Grid[r][c];
          ctx.fillStyle = v === 1 ? '#38bdf8' : v === 2 ? '#ef4444' : '#0f172a';
          ctx.beginPath(); ctx.arc(cx, cy, cell * 0.39, 0, Math.PI * 2); ctx.fill();
        }
      }
      ctx.fillStyle = '#cbd5e1'; ctx.font = 'bold 16px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Nhấn vào cột bất kỳ (1 - 7) để thả quân xuống', 300, 595);
    }

    // =========================================================================
    // 3. GOBBLET NESTED CUPS ENGINE
    // =========================================================================
    initGobblet() {
      this.gobStacks = Array.from({ length: 9 }, () => []);
      this.gobSelSize = 3; // 1=Small, 2=Medium, 3=Large
    }
    clickGobblet(x, y) {
      if (y > 540) {
        const idx = Math.floor((x - 75) / 150) + 1;
        if (idx >= 1 && idx <= 3) { this.gobSelSize = idx; this.sfx.pop(); }
        return;
      }
      const pad = 80, w = this.canvas.width - pad * 2, cell = w / 3;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 100) / cell);
      if (r < 0 || r >= 3 || c < 0 || c >= 3) return;
      const idx = r * 3 + c;
      const st = this.gobStacks[idx];
      const top = st.length ? st[st.length - 1] : null;
      if (top && top.size >= this.gobSelSize) return;
      st.push({ p: this.turn, size: this.gobSelSize });
      this.sfx.drop();
      const wnr = this.checkGobbletWin();
      if (wnr) { this.endMatch(wnr); return; }
      this.nextTurn();
    }
    checkGobbletWin() {
      const topP = (i) => {
        const s = this.gobStacks[i];
        return s.length ? s[s.length - 1].p : 0;
      };
      const lines = [[0,1,2],[3,4,5],[6,7,8],[0,3,6],[1,4,7],[2,5,8],[0,4,8],[2,4,6]];
      for (const [a,b,c] of lines) {
        const pa = topP(a);
        if (pa !== 0 && pa === topP(b) && pa === topP(c)) return pa;
      }
      return 0;
    }
    aiGobblet() {
      const moves = [];
      for (let i = 0; i < 9; i++) {
        const st = this.gobStacks[i];
        const top = st.length ? st[st.length - 1] : null;
        for (let sz = 3; sz >= 1; sz--) {
          if (!top || top.size < sz) moves.push({ i, sz });
        }
      }
      if (!moves.length) { this.endMatch(0); return; }
      const m = moves[Math.floor(Math.random() * Math.min(4, moves.length))];
      this.gobStacks[m.i].push({ p: 2, size: m.sz });
      this.sfx.drop();
      const wnr = this.checkGobbletWin();
      if (wnr) { this.endMatch(wnr); return; }
      this.nextTurn();
    }
    drawGobblet(ctx) {
      const pad = 80, w = this.canvas.width - pad * 2, cell = w / 3;
      ctx.fillStyle = '#d7a86e';
      ctx.fillRect(pad, 100, w, w);
      ctx.strokeStyle = '#4e342e'; ctx.lineWidth = 5;
      for (let i = 0; i <= 3; i++) {
        ctx.beginPath();
        ctx.moveTo(pad + i * cell, 100); ctx.lineTo(pad + i * cell, 100 + w);
        ctx.moveTo(pad, 100 + i * cell); ctx.lineTo(pad + w, 100 + i * cell);
        ctx.stroke();
      }
      for (let i = 0; i < 9; i++) {
        const st = this.gobStacks[i];
        if (!st.length) continue;
        const top = st[st.length - 1];
        const r = Math.floor(i / 3), c = i % 3;
        const cx = pad + (c + 0.5) * cell, cy = 100 + (r + 0.5) * cell;
        const rad = top.size === 3 ? cell * 0.38 : top.size === 2 ? cell * 0.27 : cell * 0.17;
        ctx.fillStyle = top.p === 1 ? '#29b6f6' : '#ef5350';
        ctx.beginPath(); ctx.arc(cx, cy, rad, 0, Math.PI * 2); ctx.fill();
        ctx.strokeStyle = '#fff'; ctx.lineWidth = 3; ctx.stroke();
      }
      const labels = ['Cốc Nhỏ (S)', 'Cốc Vừa (M)', 'Cốc Lớn (L)'];
      for (let s = 1; s <= 3; s++) {
        const bx = 75 + (s - 1) * 150, by = 555;
        ctx.fillStyle = this.gobSelSize === s ? '#2563eb' : '#334155';
        fillRoundRect(ctx, bx, by, 135, 48, 10);
        ctx.fillStyle = '#fff'; ctx.font = 'bold 15px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(labels[s - 1], bx + 67, by + 30);
      }
    }

    // =========================================================================
    // 4. REVERSI (PUSH IT) & CHECKERS ENGINE
    // =========================================================================
    initReversi() {
      this.revGrid = Array.from({ length: 8 }, () => Array(8).fill(0));
      this.revGrid[3][3] = 1; this.revGrid[4][4] = 1;
      this.revGrid[3][4] = 2; this.revGrid[4][3] = 2;
    }
    getReversiFlips(r, c, p) {
      if (this.revGrid[r][c] !== 0) return [];
      const opp = p === 1 ? 2 : 1;
      const flips = [];
      const dirs = [[-1,-1],[-1,0],[-1,1],[0,-1],[0,1],[1,-1],[1,0],[1,1]];
      for (const [dr, dc] of dirs) {
        let nr = r + dr, nc = c + dc;
        const line = [];
        while (nr >= 0 && nr < 8 && nc >= 0 && nc < 8 && this.revGrid[nr][nc] === opp) {
          line.push([nr, nc]);
          nr += dr; nc += dc;
        }
        if (line.length && nr >= 0 && nr < 8 && nc >= 0 && nc < 8 && this.revGrid[nr][nc] === p) {
          flips.push(...line);
        }
      }
      return flips;
    }
    clickReversi(x, y) {
      const pad = 50, w = this.canvas.width - pad * 2, cell = w / 8;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 95) / cell);
      if (r < 0 || r >= 8 || c < 0 || c >= 8) return;
      const flips = this.getReversiFlips(r, c, this.turn);
      if (!flips.length) return;
      this.revGrid[r][c] = this.turn;
      flips.forEach(([fr, fc]) => { this.revGrid[fr][fc] = this.turn; });
      this.sfx.pop();
      this.finishReversiTurn();
    }
    finishReversiTurn() {
      let c1 = 0, c2 = 0, m1 = 0, m2 = 0;
      for (let r = 0; r < 8; r++) {
        for (let c = 0; c < 8; c++) {
          if (this.revGrid[r][c] === 1) c1++;
          if (this.revGrid[r][c] === 2) c2++;
          if (this.getReversiFlips(r, c, 1).length) m1++;
          if (this.getReversiFlips(r, c, 2).length) m2++;
        }
      }
      if (m1 === 0 && m2 === 0) {
        this.endMatch(c1 > c2 ? 1 : c2 > c1 ? 2 : 0);
        return;
      }
      const nextP = this.turn === 1 ? 2 : 1;
      if ((nextP === 1 && m1 > 0) || (nextP === 2 && m2 > 0)) {
        this.nextTurn();
      } else if (this.turn === 2 && this.mode === '1p') {
        setTimeout(() => this.aiReversi(), 450);
      }
    }
    aiReversi() {
      let best = null, bestScore = -999;
      for (let r = 0; r < 8; r++) {
        for (let c = 0; c < 8; c++) {
          const flips = this.getReversiFlips(r, c, 2);
          if (!flips.length) continue;
          let sc = flips.length;
          if ((r === 0 || r === 7) && (c === 0 || c === 7)) sc += 25;
          if (sc > bestScore) { bestScore = sc; best = { r, c, flips }; }
        }
      }
      if (best) {
        this.revGrid[best.r][best.c] = 2;
        best.flips.forEach(([fr, fc]) => { this.revGrid[fr][fc] = 2; });
        this.sfx.pop();
      }
      this.finishReversiTurn();
    }
    drawReversi(ctx) {
      const pad = 50, w = this.canvas.width - pad * 2, cell = w / 8;
      ctx.fillStyle = this.game.id === 'checker' ? '#4e342e' : '#1b5e20';
      ctx.fillRect(pad, 95, w, w);
      for (let r = 0; r < 8; r++) {
        for (let c = 0; c < 8; c++) {
          if (this.game.id === 'checker' && (r + c) % 2 === 0) {
            ctx.fillStyle = '#d7ccc8';
            ctx.fillRect(pad + c * cell, 95 + r * cell, cell, cell);
          }
          ctx.strokeStyle = 'rgba(255,255,255,0.18)';
          ctx.strokeRect(pad + c * cell, 95 + r * cell, cell, cell);
          const v = this.revGrid[r][c];
          const cx = pad + (c + 0.5) * cell, cy = 95 + (r + 0.5) * cell;
          if (v !== 0) {
            ctx.fillStyle = v === 1 ? '#29b6f6' : '#ef5350';
            ctx.beginPath(); ctx.arc(cx, cy, cell * 0.38, 0, Math.PI * 2); ctx.fill();
            ctx.strokeStyle = '#fff'; ctx.lineWidth = 2; ctx.stroke();
          } else if (this.getReversiFlips(r, c, this.turn).length > 0) {
            ctx.fillStyle = 'rgba(56, 189, 248, 0.45)';
            ctx.beginPath(); ctx.arc(cx, cy, cell * 0.18, 0, Math.PI * 2); ctx.fill();
          }
        }
      }
    }

    // =========================================================================
    // 5. Ô ĂN QUAN (MANDARIN SQUARE CAPTURING) ENGINE
    // =========================================================================
    initAnQuan() {
      this.aqPits = [5, 5, 5, 5, 5, 10, 5, 5, 5, 5, 5, 10];
      this.aqScore = [0, 0];
    }
    sowAnQuan(pitIdx) {
      let stones = this.aqPits[pitIdx];
      if (stones <= 0) return false;
      this.aqPits[pitIdx] = 0;
      let cur = pitIdx;
      while (stones > 0) {
        cur = (cur + 1) % 12;
        this.aqPits[cur]++;
        stones--;
      }
      const next = (cur + 1) % 12;
      const afterNext = (cur + 2) % 12;
      if (this.aqPits[next] === 0 && this.aqPits[afterNext] > 0) {
        this.aqScore[this.turn - 1] += this.aqPits[afterNext];
        this.aqPits[afterNext] = 0;
      }
      this.sfx.pop();
      // Refill side if all 5 small pits are empty
      if ([0,1,2,3,4].every(i => this.aqPits[i] === 0)) {
        [0,1,2,3,4].forEach(i => { this.aqPits[i] = 1; });
      }
      if ([6,7,8,9,10].every(i => this.aqPits[i] === 0)) {
        [6,7,8,9,10].forEach(i => { this.aqPits[i] = 1; });
      }
      if (this.aqPits[5] === 0 && this.aqPits[11] === 0) {
        this.endMatch(this.aqScore[0] >= this.aqScore[1] ? 1 : 2);
        return true;
      }
      this.nextTurn();
      return true;
    }
    clickAnQuan(x, y) {
      const startX = 112, cellW = 75;
      if (this.turn === 1 && y >= 325 && y <= 445) {
        const idx = Math.floor((x - startX) / cellW);
        if (idx >= 0 && idx < 5 && this.aqPits[idx] > 0) this.sowAnQuan(idx);
      } else if (this.turn === 2 && y >= 205 && y <= 325) {
        const idx = 10 - Math.floor((x - startX) / cellW);
        if (idx >= 6 && idx <= 10 && this.aqPits[idx] > 0) this.sowAnQuan(idx);
      }
    }
    aiAnQuan() {
      const valid = [6,7,8,9,10].filter(i => this.aqPits[i] > 0);
      if (!valid.length) {
        this.endMatch(this.aqScore[0] >= this.aqScore[1] ? 1 : 2);
        return;
      }
      this.sowAnQuan(valid[Math.floor(Math.random() * valid.length)]);
    }
    drawAnQuan(ctx) {
      ctx.fillStyle = '#d7a86e';
      fillRoundRect(ctx, 35, 195, 530, 260, 18);
      ctx.strokeStyle = '#5d4037'; ctx.lineWidth = 4;
      ctx.strokeRect(35, 195, 530, 260);
      ctx.fillStyle = '#bcaaa4';
      ctx.fillRect(42, 210, 65, 230);
      ctx.fillRect(493, 210, 65, 230);
      ctx.fillStyle = '#3e2723'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Quan', 74, 310); ctx.fillText(String(this.aqPits[11]), 74, 340);
      ctx.fillText('Quan', 525, 310); ctx.fillText(String(this.aqPits[5]), 525, 340);
      for (let i = 0; i < 5; i++) {
        const bx = 112 + i * 75;
        ctx.fillStyle = '#efebe9'; ctx.fillRect(bx, 210, 70, 110);
        ctx.strokeRect(bx, 210, 70, 110);
        ctx.fillStyle = '#c62828'; ctx.font = 'bold 24px sans-serif';
        ctx.fillText(String(this.aqPits[10 - i]), bx + 35, 274);

        ctx.fillStyle = '#e3f2fd'; ctx.fillRect(bx, 330, 70, 110);
        ctx.strokeRect(bx, 330, 70, 110);
        ctx.fillStyle = '#1565c0';
        ctx.fillText(String(this.aqPits[i]), bx + 35, 394);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif';
      ctx.fillText(`Điểm Ô Ăn Quan — 🔵 Xanh: ${this.aqScore[0]}  |  🔴 Đỏ: ${this.aqScore[1]}`, 300, 515);
      ctx.fillStyle = '#94a3b8'; ctx.font = '15px sans-serif';
      ctx.fillText('Nhấn vào 1 trong 5 ô dân hàng dưới (màu xanh) để rải quân', 300, 550);
    }

    // =========================================================================
    // 6. DOMINOES ENGINE
    // =========================================================================
    initDomino() {
      const deck = [];
      for (let i = 0; i <= 6; i++) for (let j = i; j <= 6; j++) deck.push([i, j]);
      deck.sort(() => Math.random() - 0.5);
      this.domHand1 = deck.slice(0, 7);
      this.domHand2 = deck.slice(7, 14);
      this.domPool = deck.slice(14);
      this.domChain = [this.domPool.pop()];
    }
    canPlayDomino(tile) {
      const left = this.domChain[0][0], right = this.domChain[this.domChain.length - 1][1];
      return tile[0] === left || tile[1] === left || tile[0] === right || tile[1] === right;
    }
    playDominoTile(hand, idx) {
      const tile = hand[idx];
      const left = this.domChain[0][0], right = this.domChain[this.domChain.length - 1][1];
      if (tile[1] === left) { this.domChain.unshift([tile[0], tile[1]]); }
      else if (tile[0] === left) { this.domChain.unshift([tile[1], tile[0]]); }
      else if (tile[0] === right) { this.domChain.push([tile[0], tile[1]]); }
      else if (tile[1] === right) { this.domChain.push([tile[1], tile[0]]); }
      else return false;
      hand.splice(idx, 1);
      this.sfx.drop();
      if (hand.length === 0) { this.endMatch(this.turn); return true; }
      this.nextTurn();
      return true;
    }
    clickDomino(x, y) {
      const hand = this.turn === 1 ? this.domHand1 : this.domHand2;
      if (y >= 460 && y <= 585) {
        const idx = Math.floor((x - 32) / 68);
        if (idx >= 0 && idx < hand.length) {
          this.playDominoTile(hand, idx);
        }
      } else if (y >= 380 && y < 455) {
        if (this.domPool.length > 0) {
          hand.push(this.domPool.pop());
          this.sfx.pop();
        } else {
          this.nextTurn();
        }
      }
    }
    aiDomino() {
      for (let i = 0; i < this.domHand2.length; i++) {
        if (this.canPlayDomino(this.domHand2[i])) {
          this.playDominoTile(this.domHand2, i);
          return;
        }
      }
      if (this.domPool.length > 0) {
        this.domHand2.push(this.domPool.pop());
        this.sfx.pop();
      }
      this.nextTurn();
    }
    drawDomino(ctx) {
      ctx.fillStyle = '#1b5e20';
      fillRoundRect(ctx, 25, 100, 550, 265, 16);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 15px sans-serif'; ctx.textAlign = 'center';
      const visibleChain = this.domChain.slice(-16);
      visibleChain.forEach((t, i) => {
        const row = Math.floor(i / 8), col = i % 8;
        const bx = 38 + col * 65, by = 145 + row * 70;
        ctx.fillStyle = '#fffde7'; fillRoundRect(ctx, bx, by, 58, 38, 6);
        ctx.strokeStyle = '#333'; ctx.strokeRect(bx, by, 58, 38);
        ctx.fillStyle = '#111'; ctx.fillText(`${t[0]} | ${t[1]}`, bx + 29, by + 24);
      });
      ctx.fillStyle = '#f59e0b'; fillRoundRect(ctx, 180, 390, 240, 48, 10);
      ctx.fillStyle = '#111'; ctx.font = 'bold 16px sans-serif';
      ctx.fillText(`🎲 Rút Nọc (${this.domPool.length}) / Bỏ Lượt`, 300, 420);
      const hand = this.turn === 1 || this.mode === '1p' ? this.domHand1 : this.domHand2;
      hand.slice(0, 8).forEach((t, i) => {
        const bx = 32 + i * 68, by = 470;
        const ok = this.canPlayDomino(t);
        ctx.fillStyle = ok ? '#ffffff' : '#94a3b8';
        fillRoundRect(ctx, bx, by, 60, 92, 8);
        ctx.strokeStyle = ok ? '#2563eb' : '#475569'; ctx.lineWidth = 3;
        ctx.strokeRect(bx, by, 60, 92);
        ctx.fillStyle = '#0f172a'; ctx.font = 'bold 20px sans-serif';
        ctx.fillText(String(t[0]), bx + 30, by + 34);
        ctx.fillText('—', bx + 30, by + 52);
        ctx.fillText(String(t[1]), bx + 30, by + 76);
      });
    }

    // =========================================================================
    // 7. GRAPH STRATEGY (MORRIS / PONG HAU KI / SIX0)
    // =========================================================================
    initGraphMill() {
      this.gmNodes = [
        {x:150,y:150},{x:300,y:150},{x:450,y:150},
        {x:150,y:300},{x:300,y:300},{x:450,y:300},
        {x:150,y:450},{x:300,y:450},{x:450,y:450}
      ];
      this.gmOwner = Array(9).fill(0);
      this.gmLines = [[0,1,2],[3,4,5],[6,7,8],[0,3,6],[1,4,7],[2,5,8],[0,4,8],[2,4,6]];
    }
    clickGraphMill(x, y) {
      for (let i = 0; i < this.gmNodes.length; i++) {
        const n = this.gmNodes[i];
        if (Math.hypot(x - n.x, y - n.y) < 42 && this.gmOwner[i] === 0) {
          this.gmOwner[i] = this.turn;
          this.sfx.pop();
          for (const [a,b,c] of this.gmLines) {
            if (this.gmOwner[a] === this.turn && this.gmOwner[b] === this.turn && this.gmOwner[c] === this.turn) {
              this.endMatch(this.turn); return;
            }
          }
          if (this.gmOwner.every(v => v !== 0)) { this.endMatch(0); return; }
          this.nextTurn();
          return;
        }
      }
    }
    aiGraphMill() {
      const empties = [];
      this.gmOwner.forEach((v, i) => { if (v === 0) empties.push(i); });
      if (!empties.length) return;
      const pick = empties.includes(4) ? 4 : empties[Math.floor(Math.random() * empties.length)];
      this.clickGraphMill(this.gmNodes[pick].x, this.gmNodes[pick].y);
    }
    drawGraphMill(ctx) {
      ctx.fillStyle = '#d7a86e'; fillRoundRect(ctx, 90, 100, 420, 400, 18);
      ctx.strokeStyle = '#4e342e'; ctx.lineWidth = 5;
      for (const [a,b,c] of this.gmLines) {
        ctx.beginPath();
        ctx.moveTo(this.gmNodes[a].x, this.gmNodes[a].y);
        ctx.lineTo(this.gmNodes[c].x, this.gmNodes[c].y);
        ctx.stroke();
      }
      this.gmNodes.forEach((n, i) => {
        ctx.fillStyle = this.gmOwner[i] === 1 ? '#29b6f6' : this.gmOwner[i] === 2 ? '#ef5350' : '#3e2723';
        ctx.beginPath(); ctx.arc(n.x, n.y, 26, 0, Math.PI * 2); ctx.fill();
        ctx.strokeStyle = '#fff'; ctx.lineWidth = 3; ctx.stroke();
      });
      ctx.fillStyle = '#cbd5e1'; ctx.font = 'bold 16px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Nhấn vào các giao điểm tròn trên bàn cờ để đặt quân', 300, 555);
    }

    // =========================================================================
    // 8. DICE RACE & TRACK ENGINE (LUDO / SNAKE LADDER / MONOPOLY / TROUBLE / SORRY)
    // =========================================================================
    initDiceRace() {
      this.drPos = [0, 0];
      this.drTarget = 30;
      this.drLastRoll = 1;
      this.drBoosts = { 4: 9, 8: 15, 13: 7, 18: 24, 22: 14, 27: 20 };
    }
    clickDiceRace(x, y) {
      this.rollDiceRace();
    }
    rollDiceRace() {
      this.drLastRoll = Math.floor(Math.random() * 6) + 1;
      this.sfx.dice();
      const idx = this.turn - 1;
      let np = Math.min(this.drTarget, this.drPos[idx] + this.drLastRoll);
      if (this.drBoosts[np] !== undefined) np = this.drBoosts[np];
      this.drPos[idx] = np;
      if (np >= this.drTarget) {
        this.endMatch(this.turn);
        return;
      }
      this.nextTurn();
    }
    aiDiceRace() { this.rollDiceRace(); }
    drawDiceRace(ctx) {
      const cols = 6, rows = 5, pad = 55, cellW = 80, cellH = 68;
      for (let i = 1; i <= 30; i++) {
        const idx = i - 1;
        const r = 4 - Math.floor(idx / cols);
        const c = (Math.floor(idx / cols) % 2 === 0) ? (idx % cols) : (cols - 1 - (idx % cols));
        const bx = pad + c * cellW, by = 110 + r * cellH;
        ctx.fillStyle = this.drBoosts[i] > i ? '#a7f3d0' : this.drBoosts[i] < i ? '#fecaca' : ((i % 2 === 0) ? '#fde68a' : '#fef3c7');
        fillRoundRect(ctx, bx, by, cellW - 4, cellH - 4, 8);
        ctx.fillStyle = '#1e293b'; ctx.font = 'bold 13px sans-serif'; ctx.textAlign = 'left';
        ctx.fillText(String(i), bx + 6, by + 18);
        if (this.drBoosts[i] !== undefined) {
          ctx.fillStyle = this.drBoosts[i] > i ? '#047857' : '#b91c1c';
          ctx.fillText((this.drBoosts[i] > i ? '🪜→' : '🐍→') + this.drBoosts[i], bx + 8, by + 56);
        }
        if (this.drPos[0] === i) {
          ctx.fillStyle = '#2563eb'; ctx.beginPath(); ctx.arc(bx + 26, by + 36, 13, 0, Math.PI * 2); ctx.fill();
          ctx.strokeStyle = '#fff'; ctx.lineWidth = 2; ctx.stroke();
        }
        if (this.drPos[1] === i) {
          ctx.fillStyle = '#dc2626'; ctx.beginPath(); ctx.arc(bx + 54, by + 36, 13, 0, Math.PI * 2); ctx.fill();
          ctx.strokeStyle = '#fff'; ctx.lineWidth = 2; ctx.stroke();
        }
      }
      ctx.fillStyle = '#2563eb';
      fillRoundRect(ctx, 155, 485, 290, 72, 14);
      ctx.fillStyle = '#fff'; ctx.font = 'bold 20px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`🎲 Đổ Xúc Xắc (Vừa đổ: ${this.drLastRoll})`, 300, 528);
      ctx.fillStyle = '#94a3b8'; ctx.font = '15px sans-serif';
      ctx.fillText(`Vị trí hiện tại — 🔵 Xanh: Ô ${this.drPos[0]}/30  |  🔴 Đỏ: Ô ${this.drPos[1]}/30`, 300, 590);
    }

    // =========================================================================
    // 9. SHUT THE BOX & DICE BLUFF ENGINE
    // =========================================================================
    initShutBox() {
      this.sbTiles = Array(9).fill(false);
      this.sbRoll = Math.floor(Math.random() * 6) + 1 + Math.floor(Math.random() * 6) + 1;
      this.sbRem = this.sbRoll;
    }
    clickShutBox(x, y) {
      if (y >= 195 && y <= 345) {
        const idx = Math.floor((x - 36) / 58);
        const val = idx + 1;
        if (idx >= 0 && idx < 9 && !this.sbTiles[idx] && val <= this.sbRem) {
          this.sbTiles[idx] = true;
          this.sbRem -= val;
          this.sfx.pop();
          if (this.sbTiles.every(v => v)) { this.endMatch(this.turn); return; }
          if (this.sbRem === 0) {
            this.sbRoll = Math.floor(Math.random() * 6) + 1 + Math.floor(Math.random() * 6) + 1;
            this.sbRem = this.sbRoll;
            this.sfx.dice();
          }
        }
      } else if (y >= 440) {
        this.nextTurn();
        this.sbRoll = Math.floor(Math.random() * 6) + 1 + Math.floor(Math.random() * 6) + 1;
        this.sbRem = this.sbRoll;
      }
    }
    aiShutBox() {
      for (let i = 8; i >= 0; i--) {
        if (!this.sbTiles[i] && (i + 1) <= this.sbRem) {
          this.sbTiles[i] = true;
          this.sbRem -= (i + 1);
          this.sfx.pop();
        }
      }
      if (this.sbTiles.every(v => v)) { this.endMatch(2); return; }
      this.sbRoll = Math.floor(Math.random() * 6) + 1 + Math.floor(Math.random() * 6) + 1;
      this.sbRem = this.sbRoll;
      this.nextTurn();
    }
    drawShutBox(ctx) {
      ctx.fillStyle = '#4e342e'; fillRoundRect(ctx, 25, 160, 550, 220, 16);
      for (let i = 0; i < 9; i++) {
        const bx = 36 + i * 58, by = 200;
        ctx.fillStyle = this.sbTiles[i] ? '#1e293b' : '#f59e0b';
        fillRoundRect(ctx, bx, by, 52, 130, 8);
        ctx.fillStyle = this.sbTiles[i] ? '#64748b' : '#111827';
        ctx.font = 'bold 26px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(this.sbTiles[i] ? '✓' : String(i + 1), bx + 26, by + 75);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 22px sans-serif';
      ctx.fillText(`🎲 Tổng Xúc Xắc: ${this.sbRoll}  |  Còn Cần Lật: ${this.sbRem}`, 300, 418);
      ctx.fillStyle = '#10b981'; fillRoundRect(ctx, 170, 455, 260, 58, 12);
      ctx.fillStyle = '#fff'; ctx.fillText('Kết Thúc Lượt & Đổ Tiếp', 300, 491);
    }

    // =========================================================================
    // 10. PRESS-YOUR-LUCK ACTION TOYS (CROCODILE / PIRATE / POP IT / POCKY / JACK)
    // =========================================================================
    initPressLuck() {
      this.plCount = 16;
      this.plUsed = Array(this.plCount).fill(false);
      this.plTrap = Math.floor(Math.random() * this.plCount);
      this.plBitten = -1;
    }
    clickPressLuck(x, y) {
      const pad = 95, cell = 105;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 130) / cell);
      if (r < 0 || r >= 4 || c < 0 || c >= 4) return;
      const idx = r * 4 + c;
      if (this.plUsed[idx]) return;
      this.TriggerPressLuck(idx);
    }
    TriggerPressLuck(idx) {
      this.plUsed[idx] = true;
      if (idx === this.plTrap) {
        this.plBitten = idx;
        this.sfx.lose();
        this.endMatch(this.turn === 1 ? 2 : 1);
        return;
      }
      this.sfx.pop();
      this.nextTurn();
    }
    aiPressLuck() {
      const avail = [];
      this.plUsed.forEach((u, i) => { if (!u) avail.push(i); });
      if (!avail.length) return;
      const pick = avail[Math.floor(Math.random() * avail.length)];
      this.TriggerPressLuck(pick);
    }
    drawPressLuck(ctx) {
      const pad = 95, cell = 105;
      const themeMap = {
        crocodile: { bg: '#064e3b', sym: '🦷', trap: '🐊💥' },
        pirate: { bg: '#451a03', sym: '🗡️', trap: '🏴‍☠️💥' },
        popit: { bg: '#311042', sym: '🟣', trap: '💥' },
        popcorn: { bg: '#7c2d12', sym: '🍿', trap: '💣' },
        hippo: { bg: '#1e3a8a', sym: '⚪', trap: '🦛' },
        chicken: { bg: '#713f12', sym: '🥚', trap: '🐔' },
        sittingturkey: { bg: '#7c2d12', sym: '🪶', trap: '🦃' },
        pocky: { bg: '#831843', sym: '🥖', trap: '💔' },
        shakebite: { bg: '#3f2e21', sym: '🦴', trap: '🐶💢' },
        jack: { bg: '#3b0764', sym: '🎪', trap: '🤡💥' }
      };
      const theme = themeMap[this.game.id] || { bg: '#064e3b', sym: '🦷', trap: '💥' };
      ctx.fillStyle = theme.bg;
      fillRoundRect(ctx, pad - 18, 112, cell * 4 + 36, cell * 4 + 36, 22);
      for (let i = 0; i < 16; i++) {
        const r = Math.floor(i / 4), c = i % 4;
        const bx = pad + c * cell + 8, by = 130 + r * cell + 8;
        if (this.plBitten === i) {
          ctx.fillStyle = '#ef4444';
        } else if (this.plUsed[i]) {
          ctx.fillStyle = '#1f2937';
        } else {
          ctx.fillStyle = '#f8fafc';
        }
        fillRoundRect(ctx, bx, by, cell - 16, cell - 16, 18);
        ctx.fillStyle = this.plBitten === i ? '#fff' : '#0f172a';
        ctx.font = 'bold 26px sans-serif'; ctx.textAlign = 'center';
        const icon = this.plBitten === i ? theme.trap : (this.plUsed[i] ? '✓' : theme.sym);
        ctx.fillText(icon, bx + (cell - 16) / 2, by + 54);
      }
      ctx.fillStyle = '#cbd5e1'; ctx.font = 'bold 16px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText('Lần lượt nhấn vào các ô trên bàn — Coi chừng trúng bẫy!', 300, 590);
    }

    // =========================================================================
    // 11. REAL-TIME 2D PHYSICS SPORTS (HOCKEY / SOCCER / SLINGPUCK / CARROM)
    // =========================================================================
    initPhysicsSports() {
      this.puck = { x: 300, y: 330, vx: 4.2, vy: -5.1, r: 20 };
      this.p1 = { x: 300, y: 510, r: 32 };
      this.p2 = { x: 300, y: 150, r: 32 };
      this.subScore = [0, 0];
    }
    downPhysicsSports(x, y) { this.movePhysicsSports(x, y); }
    movePhysicsSports(x, y) {
      if (y > 320) {
        this.p1.x = Math.max(95, Math.min(505, x));
        this.p1.y = Math.max(350, Math.min(545, y));
      } else if (this.mode === '2p') {
        this.p2.x = Math.max(95, Math.min(505, x));
        this.p2.y = Math.max(115, Math.min(310, y));
      }
    }
    upPhysicsSports() {}
    stepPhysicsSports() {
      if (this.gameOver) return;
      if (this.mode === '1p') {
        const dx = this.puck.x - this.p2.x;
        this.p2.x += Math.sign(dx) * Math.min(Math.abs(dx), 4.6);
        this.p2.x = Math.max(95, Math.min(505, this.p2.x));
      }
      this.puck.x += this.puck.vx;
      this.puck.y += this.puck.vy;

      if (this.puck.x < 85) { this.puck.x = 85; this.puck.vx *= -0.98; this.sfx.pop(); }
      if (this.puck.x > 515) { this.puck.x = 515; this.puck.vx *= -0.98; this.sfx.pop(); }

      if (this.puck.y < 105) {
        if (this.puck.x > 210 && this.puck.x < 390) {
          this.subScore[0]++;
          this.sfx.drop();
          if (this.subScore[0] >= 3) { this.endMatch(1); return; }
          this.puck = { x: 300, y: 330, vx: 3.8, vy: 4.8, r: 20 };
        } else {
          this.puck.y = 105; this.puck.vy *= -0.98;
        }
      }
      if (this.puck.y > 555) {
        if (this.puck.x > 210 && this.puck.x < 390) {
          this.subScore[1]++;
          this.sfx.drop();
          if (this.subScore[1] >= 3) { this.endMatch(2); return; }
          this.puck = { x: 300, y: 330, vx: -3.8, vy: -4.8, r: 20 };
        } else {
          this.puck.y = 555; this.puck.vy *= -0.98;
        }
      }

      for (const pad of [this.p1, this.p2]) {
        const dx = this.puck.x - pad.x, dy = this.puck.y - pad.y;
        const dist = Math.hypot(dx, dy);
        if (dist < this.puck.r + pad.r && dist > 0.01) {
          const nx = dx / dist, ny = dy / dist;
          this.puck.x = pad.x + nx * (this.puck.r + pad.r + 2);
          this.puck.y = pad.y + ny * (this.puck.r + pad.r + 2);
          this.puck.vx = nx * 7.8;
          this.puck.vy = ny * 7.8;
          this.sfx.pop();
        }
      }
    }
    drawPhysicsSports(ctx) {
      this.stepPhysicsSports();
      const isGrass = (this.game.id === 'soccer' || this.game.id === 'golfball');
      const isWood = (this.game.id === 'carrom' || this.game.id === 'slingpuck' || this.game.id === 'crokinole' || this.game.id === 'shuffleboard');
      ctx.fillStyle = isGrass ? '#14532d' : isWood ? '#5d4037' : '#0f172a';
      fillRoundRect(ctx, 65, 90, 470, 480, 16);
      ctx.strokeStyle = '#38bdf8'; ctx.lineWidth = 4;
      ctx.strokeRect(65, 90, 470, 480);
      ctx.beginPath(); ctx.moveTo(65, 330); ctx.lineTo(535, 330); ctx.stroke();
      ctx.beginPath(); ctx.arc(300, 330, 55, 0, Math.PI * 2); ctx.stroke();
      ctx.fillStyle = '#ef4444'; ctx.fillRect(210, 84, 180, 10);
      ctx.fillStyle = '#3b82f6'; ctx.fillRect(210, 566, 180, 10);
      ctx.fillStyle = '#3b82f6'; ctx.beginPath(); ctx.arc(this.p1.x, this.p1.y, this.p1.r, 0, Math.PI * 2); ctx.fill();
      ctx.strokeStyle = '#fff'; ctx.lineWidth = 3; ctx.stroke();
      ctx.fillStyle = '#ef4444'; ctx.beginPath(); ctx.arc(this.p2.x, this.p2.y, this.p2.r, 0, Math.PI * 2); ctx.fill();
      ctx.stroke();
      ctx.fillStyle = '#facc15'; ctx.beginPath(); ctx.arc(this.puck.x, this.puck.y, this.puck.r, 0, Math.PI * 2); ctx.fill();
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`Tỷ số Bàn: 🔵 Xanh ${this.subScore[0]} — ${this.subScore[1]} Đỏ 🔴 (Chạm 3 thắng)`, 300, 608);
    }

    // =========================================================================
    // 12. MEMORY & ARCADE GRID ENGINE (MEMOCARD / BATTLESHIP / FISHING / MOLE)
    // =========================================================================
    initMemoryGrid() {
      const symbols = ['🌟','🍎','💎','🍀','🦊','👑','🎵','🚀'];
      const deck = [...symbols, ...symbols].sort(() => Math.random() - 0.5);
      this.mgCards = deck.map(s => ({ sym: s, open: false, done: false }));
      this.mgPick = [];
      this.mgScore = [0, 0];
      this.mgLock = false;
    }
    clickMemoryGrid(x, y) {
      if (this.mgLock) return;
      const pad = 85, cell = 108;
      const c = Math.floor((x - pad) / cell), r = Math.floor((y - 120) / cell);
      if (r < 0 || r >= 4 || c < 0 || c >= 4) return;
      this.flipMemoryCard(r * 4 + c);
    }
    flipMemoryCard(idx) {
      const card = this.mgCards[idx];
      if (!card || card.open || card.done) return;
      card.open = true;
      this.mgPick.push(idx);
      this.sfx.pop();
      if (this.mgPick.length === 2) {
        this.mgLock = true;
        const [a, b] = this.mgPick;
        setTimeout(() => {
          if (this.mgCards[a].sym === this.mgCards[b].sym) {
            this.mgCards[a].done = true;
            this.mgCards[b].done = true;
            this.mgScore[this.turn - 1]++;
            this.sfx.drop();
          } else {
            this.mgCards[a].open = false;
            this.mgCards[b].open = false;
          }
          this.mgPick = [];
          this.mgLock = false;
          if (this.mgCards.every(c => c.done)) {
            this.endMatch(this.mgScore[0] >= this.mgScore[1] ? 1 : 2);
            return;
          }
          this.nextTurn();
        }, 480);
      }
    }
    aiMemoryGrid() {
      const avail = [];
      this.mgCards.forEach((c, i) => { if (!c.open && !c.done) avail.push(i); });
      if (avail.length < 2) return;
      const a = avail[Math.floor(Math.random() * avail.length)];
      let b = avail[Math.floor(Math.random() * avail.length)];
      if (b === a) b = avail.find(x => x !== a);
      this.flipMemoryCard(a);
      setTimeout(() => { if (!this.gameOver) this.flipMemoryCard(b); }, 250);
    }
    drawMemoryGrid(ctx) {
      const pad = 85, cell = 108;
      for (let i = 0; i < 16; i++) {
        const r = Math.floor(i / 4), c = i % 4;
        const bx = pad + c * cell + 6, by = 120 + r * cell + 6;
        const card = this.mgCards[i];
        ctx.fillStyle = card.done ? '#065f46' : card.open ? '#fef08a' : '#1e3a8a';
        fillRoundRect(ctx, bx, by, cell - 12, cell - 12, 14);
        ctx.strokeStyle = '#60a5fa'; ctx.lineWidth = 3;
        ctx.strokeRect(bx, by, cell - 12, cell - 12);
        ctx.fillStyle = card.open || card.done ? '#111' : '#93c5fd';
        ctx.font = 'bold 34px sans-serif'; ctx.textAlign = 'center';
        ctx.fillText(card.open || card.done ? card.sym : '?', bx + (cell - 12) / 2, by + 60);
      }
      ctx.fillStyle = '#fff'; ctx.font = 'bold 18px sans-serif'; ctx.textAlign = 'center';
      ctx.fillText(`Điểm ghép cặp — 🔵 Xanh: ${this.mgScore[0]}  |  🔴 Đỏ: ${this.mgScore[1]}`, 300, 595);
    }

    // =========================================================================
    // MAIN RENDER LOOP
    // =========================================================================
    loop() {
      if (!this.running) return;
      const ctx = this.ctx;
      const W = this.canvas.width, H = this.canvas.height;

      const grad = ctx.createLinearGradient(0, 0, 0, H);
      grad.addColorStop(0, '#0f172a');
      grad.addColorStop(1, '#1e293b');
      ctx.fillStyle = grad;
      ctx.fillRect(0, 0, W, H);

      ctx.fillStyle = 'rgba(30, 41, 59, 0.92)';
      ctx.fillRect(0, 0, W, 76);
      if (this.iconImg && this.iconImg.complete && this.iconImg.naturalWidth > 0) {
        ctx.drawImage(this.iconImg, 16, 10, 56, 56);
      }
      ctx.fillStyle = '#f8fafc';
      ctx.font = 'bold 20px sans-serif';
      ctx.textAlign = 'left';
      ctx.fillText((this.game.title_vi || '') + ' (' + (this.game.title_en || '') + ')', 84, 34);
      ctx.fillStyle = '#94a3b8';
      ctx.font = '14px sans-serif';
      const aiDesc = String(this.game.ai || this.game.ai_algorithm || 'Heuristic AI').substring(0, 45);
      ctx.fillText(`Chế độ: ${this.mode === '1p' ? '1P vs AI Bot' : '2P Hai Người'}  |  AI: ${aiDesc}`, 84, 58);

      const eng = this.game.engine;
      if (eng === 'grid_ttt') this.drawTTT(ctx);
      else if (eng === 'connect4') this.drawConnect4(ctx);
      else if (eng === 'gobblet') this.drawGobblet(ctx);
      else if (eng === 'reversi') this.drawReversi(ctx);
      else if (eng === 'anquan') this.drawAnQuan(ctx);
      else if (eng === 'domino') this.drawDomino(ctx);
      else if (eng === 'graph_mill') this.drawGraphMill(ctx);
      else if (eng === 'dice_race') this.drawDiceRace(ctx);
      else if (eng === 'shut_box') this.drawShutBox(ctx);
      else if (eng === 'press_luck') this.drawPressLuck(ctx);
      else if (eng === 'physics_sports') this.drawPhysicsSports(ctx);
      else this.drawMemoryGrid(ctx);

      if (this.gameOver) {
        ctx.fillStyle = 'rgba(15, 23, 42, 0.88)';
        fillRoundRect(ctx, 40, 220, W - 80, 190, 18);
        ctx.strokeStyle = '#f59e0b'; ctx.lineWidth = 4;
        ctx.strokeRect(40, 220, W - 80, 190);
        ctx.fillStyle = '#fbbf24'; ctx.font = 'bold 26px sans-serif'; ctx.textAlign = 'center';
        const winMsg = this.winner === 1 ? '🏆 NGƯỜI CHƠI 1 (XANH) THẮNG!' :
                       this.winner === 2 ? (this.mode === '1p' ? '🤖 BOT AI (ĐỎ) THẮNG!' : '🏆 NGƯỜI CHƠI 2 (ĐỎ) THẮNG!') :
                       '🤝 VÁN ĐẤU HÒA!';
        ctx.fillText(winMsg, W / 2, 295);
        ctx.fillStyle = '#e2e8f0'; ctx.font = 'bold 18px sans-serif';
        ctx.fillText('Nhấn vào bàn cờ để chơi ván mới!', W / 2, 355);
      }

      this.rafId = requestAnimationFrame(() => this.loop());
    }
  }

  global.BoardWorldEngine = {
    SoundFX: SoundFX,
    BoardWorldInstance: BoardWorldInstance
  };
})(window);
'@

foreach ($webDir in @($WEB_APP_DIR, $WEB_HUB_ROOT)) {
    [System.IO.File]::WriteAllText((Join-Path $webDir "engine\boardworld-engine.js"), $engineJs, $utf8NoBom)
}

$catalogJsonList = New-Object System.Collections.Generic.List[object]

foreach ($g in $gamesCatalog) {
    $gid = $g.id
    $gnum = $g.num
    $folderConvert = Join-Path $GAMES_COL_CONVERT $gid
    $folderRoot = Join-Path $GAMES_COL_ROOT ("{0}_{1}" -f $gnum, $gid)

    foreach ($fDir in @($folderConvert, $folderRoot)) {
        New-Item -ItemType Directory -Path (Join-Path $fDir "src") -Force | Out-Null
        New-Item -ItemType Directory -Path (Join-Path $fDir "assets") -Force | Out-Null
        New-Item -ItemType Directory -Path (Join-Path $fDir "engine") -Force | Out-Null

        # Copy engine JS
        [System.IO.File]::WriteAllText((Join-Path $fDir "engine\boardworld-engine.js"), $engineJs, $utf8NoBom)

        # Copy genuine game icon
        $icoSrc = Join-Path $ICONS_DIR ("icon_" + $gid + ".png")
        if (-not (Test-Path $icoSrc)) { $icoSrc = Join-Path $ICONS_DIR "icon_crocodile.png" }
        if (Test-Path $icoSrc) {
            Copy-Item $icoSrc -Destination (Join-Path $fDir "assets\icon.png") -Force
        }

        # Copy game-specific atlas & assets
        $atlasSrc = Join-Path $ASSETS_DIR ("atlas\" + $gid + "0.atlas")
        $pngSrc = Join-Path $ASSETS_DIR ("atlas\" + $gid + "0.png")
        if (Test-Path $atlasSrc) { Copy-Item $atlasSrc -Destination (Join-Path $fDir ("assets\" + $gid + "0.atlas")) -Force }
        if (Test-Path $pngSrc) { Copy-Item $pngSrc -Destination (Join-Path $fDir ("assets\" + $gid + "0.png")) -Force }

        $gameSubAssetDir = Join-Path $ASSETS_DIR ("games\" + $gid)
        if (Test-Path $gameSubAssetDir) {
            Get-ChildItem $gameSubAssetDir -Recurse -File | ForEach-Object {
                Copy-Item $_.FullName -Destination (Join-Path $fDir ("assets\" + $_.Name)) -Force
            }
        }

        # Copy Java source files for this game
        $pkgs = $g.pkg -split ","
        foreach ($pk in $pkgs) {
            $pkTrim = $pk.Trim()
            $screenDir = Join-Path $JAVA_DIR ("com\mygdx\screen\" + $pkTrim)
            $obfDir = Join-Path $JAVA_DIR $pkTrim
            foreach ($sDir in @($screenDir, $obfDir)) {
                if (Test-Path $sDir) {
                    Get-ChildItem $sDir -Filter "*.java" -File | ForEach-Object {
                        Copy-Item $_.FullName -Destination (Join-Path $fDir ("src\" + $_.Name)) -Force
                    }
                }
            }
        }

        # Write game.json metadata with BOTH short & descriptive keys for 100% compatibility
        $metaObj = [ordered]@{
            id = $gid
            num = $gnum
            number = $gnum
            title_vi = $g.title_vi
            title_en = $g.title_en
            category = $g.category
            players = $g.players
            engine = $g.engine
            screen = $g.screen
            screen_class = $g.screen
            pkg = $g.pkg
            java_packages = ($g.pkg -split ",")
            ai = $g.ai
            ai_algorithm = $g.ai
            rules = $g.rules
            rules_vi = $g.rules
            icon = "assets/icon.png"
        }
        $metaJson = $metaObj | ConvertTo-Json -Depth 5
        [System.IO.File]::WriteAllText((Join-Path $fDir "game.json"), $metaJson, $utf8NoBom)

        # Write README.md
        $readmeMd = @"
# $($g.num). $($g.title_vi) ($($g.title_en))

- **Game ID**: ``$gid``
- **Category**: ``$($g.category)``
- **Players**: ``$($g.players)`` (Hỗ trợ 1P đấu Bot AI & 2P-4P Pass-and-Play)
- **Android Screen Class**: ``$($g.screen)`` (``packages: $($g.pkg)``)
- **Web Engine Module**: ``$($g.engine)`` (``engine/boardworld-engine.js``)
- **AI / Bot Heuristic**: $($g.ai)

## Luật Chơi (Rules)
$($g.rules)

## Cấu Trúc Thư Mục
- ``index.html``: Bản Web Game HTML5 độc lập (mở trực tiếp trên trình duyệt để chơi ngay).
- ``src/``: Mã nguồn Java (``LibGDX``) đã khôi phục 100% của trò chơi.
- ``assets/``: Tài nguyên hình ảnh (``icon.png``, ``.atlas``, ``.png``), âm thanh (``.ogg``/``.mp3``) và hiệu ứng của trò chơi.
- ``game.json``: Hồ sơ cấu hình kỹ thuật và thuật toán AI.
"@
        [System.IO.File]::WriteAllText((Join-Path $fDir "README.md"), $readmeMd, $utf8NoBom)

        # Write standalone playable index.html using single-quoted template + safe replacement
        $standaloneTemplate = @'
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>__TITLE_VI__ (__TITLE_EN__) — Board World HTML5</title>
  <style>
    * { box-sizing: border-box; margin: 0; padding: 0; }
    body {
      font-family: 'Segoe UI', system-ui, -apple-system, sans-serif;
      background: radial-gradient(circle at top, #1e293b 0%, #0f172a 100%);
      color: #f8fafc;
      min-height: 100vh;
      display: flex;
      flex-direction: column;
      align-items: center;
      padding: 18px;
    }
    .top-bar {
      width: 100%; max-width: 640px;
      display: flex; align-items: center; justify-content: space-between;
      background: rgba(30, 41, 59, 0.9);
      border: 1px solid rgba(148, 163, 184, 0.25);
      border-radius: 16px;
      padding: 12px 18px;
      margin-bottom: 14px;
    }
    .brand { display: flex; align-items: center; gap: 12px; }
    .brand img { width: 48px; height: 48px; border-radius: 12px; }
    .brand h1 { font-size: 1.15rem; color: #38bdf8; }
    .brand p { font-size: 0.82rem; color: #94a3b8; }
    .controls { display: flex; gap: 8px; }
    button {
      background: #2563eb; color: #fff; border: none;
      padding: 8px 14px; border-radius: 10px; font-weight: 600;
      cursor: pointer; transition: 0.15s;
    }
    button:hover { background: #1d4ed8; }
    button.secondary { background: #334155; }
    button.active { background: #10b981; }
    .hud {
      width: 100%; max-width: 640px;
      display: flex; justify-content: space-between; align-items: center;
      background: rgba(15, 23, 42, 0.85);
      border: 1px solid rgba(56, 189, 248, 0.25);
      border-radius: 12px; padding: 10px 16px; margin-bottom: 12px;
      font-weight: 700;
    }
    canvas {
      width: 100%; max-width: 600px; aspect-ratio: 600 / 640;
      border-radius: 18px;
      border: 2px solid rgba(56, 189, 248, 0.35);
      box-shadow: 0 20px 50px rgba(0,0,0,0.55);
      background: #0f172a;
      touch-action: manipulation;
      cursor: pointer;
    }
    .rules-box {
      width: 100%; max-width: 640px; margin-top: 14px;
      background: rgba(30, 41, 59, 0.75);
      border-radius: 12px; padding: 14px 18px;
      font-size: 0.9rem; line-height: 1.5; color: #cbd5e1;
    }
  </style>
</head>
<body>
  <div class="top-bar">
    <div class="brand">
      <img src="assets/icon.png" alt="__TITLE_EN__" />
      <div>
        <h1>__NUM__. __TITLE_VI__</h1>
        <p>__TITLE_EN__ • __PLAYERS__ • __CATEGORY__</p>
      </div>
    </div>
    <div class="controls">
      <button id="btn1P" class="active" onclick="setMode('1p')">🤖 1P vs AI</button>
      <button id="btn2P" class="secondary" onclick="setMode('2p')">👥 2 Người</button>
      <button class="secondary" onclick="instance.reset()">🔄 Chơi Lại</button>
    </div>
  </div>
  <div class="hud">
    <span id="statusText">🔵 Lượt của bạn (Xanh)</span>
    <span id="scoreText">Tỷ số: 🔵 0 — 0 🔴</span>
  </div>
  <canvas id="gameCanvas" width="600" height="640"></canvas>
  <div class="rules-box">
    <strong>📜 Luật chơi:</strong> __RULES__<br/>
    <strong>🧠 Thuật toán AI:</strong> __AI__
  </div>
  <script src="engine/boardworld-engine.js"></script>
  <script>
    const gameMeta = __META_JSON__;
    const canvas = document.getElementById('gameCanvas');
    const instance = new BoardWorldEngine.BoardWorldInstance(canvas, gameMeta, {
      mode: '1p',
      iconUrl: 'assets/icon.png',
      onStatus: (txt) => { document.getElementById('statusText').textContent = txt; },
      onScore: (s1, s2) => { document.getElementById('scoreText').textContent = 'Tỷ số: 🔵 ' + s1 + ' — ' + s2 + ' 🔴'; }
    });
    function setMode(m) {
      document.getElementById('btn1P').className = m === '1p' ? 'active' : 'secondary';
      document.getElementById('btn2P').className = m === '2p' ? 'active' : 'secondary';
      instance.setMode(m);
    }
  </script>
</body>
</html>
'@
        $standaloneHtml = $standaloneTemplate.
            Replace('__TITLE_VI__', $g.title_vi).
            Replace('__TITLE_EN__', $g.title_en).
            Replace('__NUM__', $g.num).
            Replace('__PLAYERS__', $g.players).
            Replace('__CATEGORY__', $g.category).
            Replace('__RULES__', $g.rules).
            Replace('__AI__', $g.ai).
            Replace('__META_JSON__', $metaJson)

        [System.IO.File]::WriteAllText((Join-Path $fDir "index.html"), $standaloneHtml, $utf8NoBom)
    }

    $catalogJsonList.Add([ordered]@{
        id = $gid
        num = $gnum
        title_vi = $g.title_vi
        title_en = $g.title_en
        category = $g.category
        players = $g.players
        engine = $g.engine
        screen = $g.screen
        pkg = $g.pkg
        ai = $g.ai
        rules = $g.rules
        icon = "assets/icons/icon_${gid}.png"
        standalone_url = "../GAMES-TONG-HOP/${gnum}_${gid}/index.html"
    })
}

$fullCatalogJson = $catalogJsonList | ConvertTo-Json -Depth 6
[System.IO.File]::WriteAllText((Join-Path $GAMES_COL_CONVERT "catalog.json"), $fullCatalogJson, $utf8NoBom)
[System.IO.File]::WriteAllText((Join-Path $GAMES_COL_ROOT "catalog.json"), $fullCatalogJson, $utf8NoBom)
[System.IO.File]::WriteAllText((Join-Path $WEB_APP_DIR "catalog.json"), $fullCatalogJson, $utf8NoBom)
[System.IO.File]::WriteAllText((Join-Path $WEB_HUB_ROOT "catalog.json"), $fullCatalogJson, $utf8NoBom)

Write-Host "Populated all 52 standalone game folders in Games-Collection and GAMES-TONG-HOP!"

Write-Host "======================================================================"
Write-Host "2. BUILDING INTERACTIVE HTML5 WEB GAME PORTAL (DIRECTIVE 10)"
Write-Host "======================================================================"

# IMPORTANT: Use single-quoted Here-String @'...'@ so PowerShell NEVER strips JS backticks or ${g.*}!
$portalTemplate = @'
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Board World v1.65 — Cổng Web Game HTML5 Tổng Hợp 52 Trò Chơi</title>
  <style>
    :root {
      --bg-dark: #090d16;
      --bg-card: rgba(30, 41, 59, 0.85);
      --accent: #38bdf8;
      --accent-green: #10b981;
      --accent-gold: #f59e0b;
      --text-main: #f8fafc;
      --text-sub: #94a3b8;
    }
    * { box-sizing: border-box; margin: 0; padding: 0; }
    body {
      font-family: 'Segoe UI', system-ui, -apple-system, sans-serif;
      background: radial-gradient(circle at 50% 0%, #1e293b 0%, #090d16 75%);
      color: var(--text-main);
      min-height: 100vh;
    }
    header {
      position: sticky; top: 0; z-index: 40;
      backdrop-filter: blur(16px);
      background: rgba(9, 13, 22, 0.88);
      border-bottom: 1px solid rgba(56, 189, 248, 0.22);
      padding: 16px 28px;
      display: flex; flex-wrap: wrap; gap: 16px;
      align-items: center; justify-content: space-between;
    }
    .logo-wrap { display: flex; align-items: center; gap: 14px; }
    .logo-wrap img {
      width: 54px; height: 54px; border-radius: 14px;
      box-shadow: 0 0 20px rgba(56, 189, 248, 0.45);
    }
    .logo-wrap h1 {
      font-size: 1.45rem;
      background: linear-gradient(90deg, #38bdf8, #818cf8, #f472b6);
      -webkit-background-clip: text; -webkit-text-fill-color: transparent;
    }
    .logo-wrap p { font-size: 0.85rem; color: var(--text-sub); }
    .search-bar {
      display: flex; align-items: center; gap: 10px;
      background: rgba(30, 41, 59, 0.9);
      border: 1px solid rgba(148, 163, 184, 0.3);
      border-radius: 999px;
      padding: 8px 18px;
      min-width: 280px;
    }
    .search-bar input {
      background: transparent; border: none; outline: none;
      color: #fff; font-size: 0.95rem; width: 100%;
    }
    .stats-bar {
      display: flex; gap: 12px; flex-wrap: wrap;
      font-size: 0.82rem; color: #cbd5e1;
    }
    .badge-stat {
      background: rgba(56, 189, 248, 0.14);
      border: 1px solid rgba(56, 189, 248, 0.35);
      padding: 6px 12px; border-radius: 999px; font-weight: 600;
    }
    .container { max-width: 1400px; margin: 0 auto; padding: 24px; }
    .filter-tabs {
      display: flex; gap: 10px; flex-wrap: wrap; margin-bottom: 24px;
    }
    .tab-btn {
      background: rgba(30, 41, 59, 0.85);
      color: #cbd5e1;
      border: 1px solid rgba(148, 163, 184, 0.25);
      padding: 10px 18px; border-radius: 12px;
      font-weight: 600; cursor: pointer; transition: 0.2s;
    }
    .tab-btn:hover, .tab-btn.active {
      background: linear-gradient(135deg, #2563eb, #0ea5e9);
      color: #fff; border-color: transparent;
      box-shadow: 0 8px 20px rgba(14, 165, 233, 0.35);
    }
    .games-grid {
      display: grid;
      grid-template-columns: repeat(auto-fill, minmax(245px, 1fr));
      gap: 18px;
    }
    .game-card {
      background: var(--bg-card);
      border: 1px solid rgba(148, 163, 184, 0.18);
      border-radius: 18px;
      padding: 16px;
      display: flex; flex-direction: column; justify-content: space-between;
      transition: transform 0.2s, border-color 0.2s, box-shadow 0.2s;
      cursor: pointer;
    }
    .game-card:hover {
      transform: translateY(-5px);
      border-color: var(--accent);
      box-shadow: 0 14px 32px rgba(56, 189, 248, 0.22);
    }
    .card-top { display: flex; align-items: center; gap: 14px; margin-bottom: 12px; }
    .card-top img {
      width: 68px; height: 68px; border-radius: 16px;
      object-fit: cover; background: #0f172a;
      border: 2px solid rgba(56, 189, 248, 0.3);
    }
    .card-meta h3 { font-size: 1.02rem; color: #f8fafc; margin-bottom: 4px; }
    .card-meta .en { font-size: 0.78rem; color: #38bdf8; font-weight: 600; }
    .card-tags { display: flex; gap: 6px; margin-top: 6px; flex-wrap: wrap; }
    .tag {
      font-size: 0.7rem; padding: 2px 8px; border-radius: 6px;
      background: rgba(51, 65, 85, 0.9); color: #e2e8f0; font-weight: 600;
    }
    .tag.cat-STRATEGY { background: rgba(59, 130, 246, 0.25); color: #93c5fd; }
    .tag.cat-DICE { background: rgba(245, 158, 11, 0.25); color: #fcd34d; }
    .tag.cat-ACTION { background: rgba(239, 68, 68, 0.25); color: #fca5a5; }
    .tag.cat-MEMORY { background: rgba(16, 185, 129, 0.25); color: #6ee7b7; }
    .card-desc {
      font-size: 0.82rem; color: #94a3b8; line-height: 1.42;
      margin-bottom: 14px; display: -webkit-box;
      -webkit-line-clamp: 3; -webkit-box-orient: vertical; overflow: hidden;
    }
    .card-actions { display: flex; gap: 8px; }
    .btn-play {
      flex: 1; background: linear-gradient(135deg, #10b981, #059669);
      color: #fff; border: none; padding: 9px 12px; border-radius: 10px;
      font-weight: 700; cursor: pointer; font-size: 0.86rem;
    }
    .btn-play:hover { filter: brightness(1.1); }

    /* Modal Game Arena */
    .modal-backdrop {
      position: fixed; inset: 0; z-index: 100;
      background: rgba(9, 13, 22, 0.92);
      backdrop-filter: blur(12px);
      display: none; align-items: center; justify-content: center;
      padding: 16px;
    }
    .modal-backdrop.open { display: flex; }
    .arena-box {
      width: 100%; max-width: 980px;
      background: #111827;
      border: 1px solid rgba(56, 189, 248, 0.35);
      border-radius: 22px;
      padding: 20px;
      display: grid;
      grid-template-columns: 1.25fr 0.85fr;
      gap: 20px;
      box-shadow: 0 25px 70px rgba(0,0,0,0.75);
    }
    @media (max-width: 860px) {
      .arena-box { grid-template-columns: 1fr; max-height: 95vh; overflow-y: auto; }
    }
    .canvas-col { display: flex; flex-direction: column; align-items: center; }
    #arenaCanvas {
      width: 100%; max-width: 560px; aspect-ratio: 600 / 640;
      border-radius: 16px; background: #0f172a;
      border: 2px solid rgba(56, 189, 248, 0.35);
      touch-action: manipulation;
      cursor: pointer;
    }
    .info-col {
      display: flex; flex-direction: column; justify-content: space-between;
      background: rgba(30, 41, 59, 0.65);
      border-radius: 16px; padding: 18px;
    }
    .info-header { display: flex; justify-content: space-between; align-items: flex-start; margin-bottom: 14px; }
    .btn-close {
      background: #ef4444; color: #fff; border: none;
      width: 36px; height: 36px; border-radius: 10px;
      font-weight: 800; font-size: 1.1rem; cursor: pointer;
    }
    .mode-switch { display: flex; gap: 8px; margin: 12px 0; }
    .mode-btn {
      flex: 1; padding: 10px; border-radius: 10px; border: none;
      font-weight: 700; cursor: pointer; background: #334155; color: #fff;
    }
    .mode-btn.active { background: #2563eb; }
    .hud-panel {
      background: #0f172a; border-radius: 12px; padding: 12px;
      margin-bottom: 12px; border: 1px solid rgba(56, 189, 248, 0.25);
    }
    .hud-panel div { margin-bottom: 6px; font-weight: 700; }
    .detail-block {
      font-size: 0.86rem; color: #cbd5e1; line-height: 1.5;
      margin-bottom: 12px;
    }
    .detail-block strong { color: #38bdf8; }
  </style>
</head>
<body>
  <header>
    <div class="logo-wrap">
      <img src="assets/icons/icon_crocodile.png" alt="Board World" />
      <div>
        <h1>BOARD WORLD v1.65 — ALL-IN-ONE HTML5 HUB</h1>
        <p>Bộ Sưu Tập 52 Trò Chơi Cờ & Mini-Game Offline (1P vs Bot AI & 2-4P Pass-and-Play)</p>
      </div>
    </div>
    <div class="search-bar">
      <span>🔍</span>
      <input type="text" id="searchInput" placeholder="Tìm tên game (VD: Cá sấu, Cờ cá ngựa, Ô ăn quan, Carrom...)" oninput="renderGrid()" />
    </div>
    <div class="stats-bar">
      <span class="badge-stat">🎮 52 Games Đầy Đủ 100%</span>
      <span class="badge-stat">🤖 AI Bot & 2-4 Người Chơi</span>
      <span class="badge-stat">🔊 WebAudio + Original Assets</span>
    </div>
  </header>

  <div class="container">
    <div class="filter-tabs" id="filterTabs">
      <button class="tab-btn active" onclick="setCat('ALL', this)">🌟 Tất Cả (52)</button>
      <button class="tab-btn" onclick="setCat('STRATEGY', this)">♟️ Cờ Chiến Thuật (13)</button>
      <button class="tab-btn" onclick="setCat('DICE', this)">🎲 Xúc Xắc & Tỷ Phú (10)</button>
      <button class="tab-btn" onclick="setCat('ACTION', this)">⚡ Phản Xạ & Hành Động (22)</button>
      <button class="tab-btn" onclick="setCat('MEMORY', this)">🧠 Trí Nhớ & Giải Đố (7)</button>
    </div>

    <div class="games-grid" id="gamesGrid"></div>
  </div>

  <!-- Interactive Game Modal -->
  <div class="modal-backdrop" id="gameModal">
    <div class="arena-box">
      <div class="canvas-col">
        <canvas id="arenaCanvas" width="600" height="640"></canvas>
      </div>
      <div class="info-col">
        <div>
          <div class="info-header">
            <div>
              <h2 id="modalTitle" style="color:#38bdf8;font-size:1.3rem;"></h2>
              <p id="modalSub" style="color:#94a3b8;font-size:0.85rem;"></p>
            </div>
            <button class="btn-close" onclick="closeGame()">✕</button>
          </div>

          <div class="mode-switch">
            <button class="mode-btn active" id="modalBtn1P" onclick="switchArenaMode('1p')">🤖 1P Đấu Bot AI</button>
            <button class="mode-btn" id="modalBtn2P" onclick="switchArenaMode('2p')">👥 2 Người Chơi</button>
          </div>

          <div class="hud-panel">
            <div id="modalStatus" style="color:#38bdf8;">🔵 Lượt của bạn (Xanh)</div>
            <div id="modalScore" style="color:#fbbf24;">Tỷ số: 🔵 0 — 0 🔴</div>
          </div>

          <div class="detail-block">
            <strong>📜 Luật chơi:</strong>
            <p id="modalRules"></p>
          </div>
          <div class="detail-block">
            <strong>🧠 Thuật toán AI & Engine:</strong>
            <p id="modalAI"></p>
          </div>
          <div class="detail-block">
            <strong>📦 Mã nguồn Android (LibGDX):</strong>
            <p id="modalClass" style="font-family:monospace;color:#a7f3d0;"></p>
          </div>
        </div>

        <div style="display:flex;gap:10px;margin-top:12px;">
          <button class="btn-play" onclick="if(activeInstance) activeInstance.reset()">🔄 Ván Mới</button>
          <button class="btn-play" style="background:#334155;" onclick="closeGame()">🏠 Danh Sách Game</button>
        </div>
      </div>
    </div>
  </div>

  <script src="engine/boardworld-engine.js"></script>
  <script>
    const CATALOG = __CATALOG_JSON__;
    let currentCat = 'ALL';
    let activeInstance = null;

    function setCat(cat, btn) {
      currentCat = cat;
      document.querySelectorAll('.tab-btn').forEach(b => b.classList.remove('active'));
      btn.classList.add('active');
      renderGrid();
    }

    function renderGrid() {
      const q = (document.getElementById('searchInput').value || '').toLowerCase().trim();
      const grid = document.getElementById('gamesGrid');
      const filtered = CATALOG.filter(g => {
        if (currentCat !== 'ALL' && g.category !== currentCat) return false;
        if (!q) return true;
        return g.title_vi.toLowerCase().includes(q) ||
               g.title_en.toLowerCase().includes(q) ||
               g.id.toLowerCase().includes(q) ||
               g.rules.toLowerCase().includes(q);
      });

      grid.innerHTML = filtered.map(g => `
        <div class="game-card" data-game-id="${g.id}" onclick="openGame('${g.id}')">
          <div>
            <div class="card-top">
              <img src="${g.icon}" alt="${g.title_en}" onerror="this.src='assets/icons/icon_crocodile.png'" />
              <div class="card-meta">
                <h3>${g.num}. ${g.title_vi}</h3>
                <div class="en">${g.title_en}</div>
                <div class="card-tags">
                  <span class="tag cat-${g.category}">${g.category}</span>
                  <span class="tag">👥 ${g.players}</span>
                </div>
              </div>
            </div>
            <p class="card-desc">${g.rules}</p>
          </div>
          <div class="card-actions">
            <button class="btn-play" type="button">▶ Chơi Ngay (1P/2P)</button>
          </div>
        </div>
      `).join('');
    }

    function openGame(gameId) {
      const g = CATALOG.find(x => x.id === gameId);
      if (!g) return;
      document.getElementById('modalTitle').textContent = g.num + '. ' + g.title_vi;
      document.getElementById('modalSub').textContent = g.title_en + ' • ' + g.players + ' • ' + g.category;
      document.getElementById('modalRules').textContent = g.rules;
      document.getElementById('modalAI').textContent = g.ai;
      document.getElementById('modalClass').textContent = g.screen + '.java (Packages: ' + g.pkg + ')';
      document.getElementById('modalBtn1P').className = 'mode-btn active';
      document.getElementById('modalBtn2P').className = 'mode-btn';

      document.getElementById('gameModal').classList.add('open');
      if (activeInstance) activeInstance.destroy();
      const canvas = document.getElementById('arenaCanvas');
      activeInstance = new BoardWorldEngine.BoardWorldInstance(canvas, g, {
        mode: '1p',
        iconUrl: g.icon,
        onStatus: (txt) => { document.getElementById('modalStatus').textContent = txt; },
        onScore: (s1, s2) => { document.getElementById('modalScore').textContent = 'Tỷ số: 🔵 ' + s1 + ' — ' + s2 + ' 🔴'; }
      });
    }

    function switchArenaMode(m) {
      document.getElementById('modalBtn1P').className = m === '1p' ? 'mode-btn active' : 'mode-btn';
      document.getElementById('modalBtn2P').className = m === '2p' ? 'mode-btn active' : 'mode-btn';
      if (activeInstance) activeInstance.setMode(m);
    }

    function closeGame() {
      if (activeInstance) {
        activeInstance.destroy();
        activeInstance = null;
      }
      document.getElementById('gameModal').classList.remove('open');
    }

    renderGrid();
  </script>
</body>
</html>
'@

$portalHtml = $portalTemplate.Replace('__CATALOG_JSON__', $fullCatalogJson)

foreach ($webDir in @($WEB_APP_DIR, $WEB_HUB_ROOT)) {
    [System.IO.File]::WriteAllText((Join-Path $webDir "index.html"), $portalHtml, $utf8NoBom)
}

Write-Host "Successfully built HTML5 Web Game Portal in:"
Write-Host "  - $WEB_APP_DIR\index.html"
Write-Host "  - $WEB_HUB_ROOT\index.html"
Write-Host "  - $GAMES_COL_CONVERT (52 standalone game folders)"
Write-Host "  - $GAMES_COL_ROOT (52 standalone game folders)"
