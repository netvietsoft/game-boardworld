package n7;

import com.ironsource.U3;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, String> f68321a;

    public d() {
        HashMap map = new HashMap();
        this.f68321a = map;
        map.put("game_list_1p", "[{\"id\":\"countrush\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"snakeio\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"wavedash\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"colorcards\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"helixball\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"ballrunner\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"fruit\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"tilematch\",\"badge\":\"\",\"visible\":true},{\"id\":\"noithu\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"bubbleshooter\",\"badge\":\"\",\"visible\":true},{\"id\":\"popit\",\"badge\":\"\",\"visible\":true},{\"id\":\"numbermerger\",\"badge\":\"\",\"visible\":true},{\"id\":\"blockpuzzle\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"sudoku\",\"badge\":\"\",\"visible\":true},{\"id\":\"dominos\",\"badge\":\"\",\"visible\":true},{\"id\":\"solitaire\",\"badge\":\"\",\"visible\":true},{\"id\":\"spidersolitaire\",\"badge\":\"\",\"visible\":true}]");
        map.put("game_list_2p", "[{\"id\":\"bowling\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"hexablock\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"rider\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"penalty\",\"badge\":\"NEW\",\"visible\":true},{\"id\":\"eightball\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"carom\",\"badge\":\"\",\"visible\":true},{\"id\":\"tanks\",\"badge\":\"\",\"visible\":true},{\"id\":\"boomber\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"tiktak\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"gobblet\",\"badge\":\"\",\"visible\":true},{\"id\":\"slotcars\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"crashit\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"spike\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"broken\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"throwball\",\"badge\":\"\",\"visible\":true},{\"id\":\"seabattle\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"cannon\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"shipbattle\",\"badge\":\"\",\"visible\":true},{\"id\":\"memoryblock\",\"badge\":\"\",\"visible\":true},{\"id\":\"memory\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"brainstack\",\"badge\":\"\",\"visible\":true},{\"id\":\"stack\",\"badge\":\"\",\"visible\":true},{\"id\":\"wrestle\",\"badge\":\"\",\"visible\":true},{\"id\":\"soccer\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"tennis\",\"badge\":\"\",\"visible\":true},{\"id\":\"basketrandom\",\"badge\":\"\",\"visible\":true},{\"id\":\"basketball\",\"badge\":\"\",\"visible\":true},{\"id\":\"boxing\",\"badge\":\"\",\"visible\":true},{\"id\":\"findmatch\",\"badge\":\"\",\"visible\":true},{\"id\":\"connect4\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"ludo\",\"badge\":\"\",\"visible\":true},{\"id\":\"snakeladder\",\"badge\":\"\",\"visible\":true},{\"id\":\"gravityrun\",\"badge\":\"\",\"visible\":true},{\"id\":\"lumber\",\"badge\":\"\",\"visible\":true},{\"id\":\"backgammon\",\"badge\":\"\",\"visible\":true},{\"id\":\"go\",\"badge\":\"\",\"visible\":true},{\"id\":\"pirate\",\"badge\":\"\",\"visible\":true},{\"id\":\"crocodile\",\"badge\":\"HOT\",\"visible\":true},{\"id\":\"checkers\",\"badge\":\"\",\"visible\":true},{\"id\":\"chess\",\"badge\":\"\",\"visible\":true},{\"id\":\"pingpong\",\"badge\":\"\",\"visible\":true},{\"id\":\"pacmaze\",\"badge\":\"\",\"visible\":true},{\"id\":\"pullrope\",\"badge\":\"\",\"visible\":true},{\"id\":\"hockey\",\"badge\":\"\",\"visible\":true},{\"id\":\"tapatan\",\"badge\":\"\",\"visible\":true},{\"id\":\"morris\",\"badge\":\"\",\"visible\":true},{\"id\":\"snakes\",\"badge\":\"\",\"visible\":true},{\"id\":\"handslap\",\"badge\":\"\",\"visible\":true},{\"id\":\"archery\",\"badge\":\"\",\"visible\":true},{\"id\":\"mathquiz\",\"badge\":\"\",\"visible\":true},{\"id\":\"disco\",\"badge\":\"\",\"visible\":true},{\"id\":\"knife\",\"badge\":\"\",\"visible\":true},{\"id\":\"pinball\",\"badge\":\"\",\"visible\":true},{\"id\":\"happyhorse\",\"badge\":\"\",\"visible\":true},{\"id\":\"sushi\",\"badge\":\"\",\"visible\":true},{\"id\":\"whack\",\"badge\":\"\",\"visible\":true},{\"id\":\"frog\",\"badge\":\"\",\"visible\":true},{\"id\":\"bird\",\"badge\":\"\",\"visible\":true}]");
    }

    @Override // n7.b
    public boolean a(String str, boolean z10) {
        d3.g.f64387a.log("DummyRemoteConfig", "Get Boolean key: " + str + ", default: " + z10);
        return z10;
    }

    @Override // n7.b
    public void b(String str, Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(entry.getKey());
                sb.append(U3.j.f49337b);
                sb.append(entry.getValue());
            }
        }
        d3.g.f64387a.log("DummyAnalytics", "Log Event: " + str + " (" + sb.toString() + ")");
    }

    @Override // n7.b
    public long c(String str, long j10) {
        d3.g.f64387a.log("DummyRemoteConfig", "Get Long key: " + str + ", default: " + j10);
        return j10;
    }

    @Override // n7.b
    public void d(String str, String str2, String str3, String str4, double d10, String str5) {
        d3.g.f64387a.log("DummyAnalytics", "Ghi nhận doanh thu quảng cáo (Giả lập): Platform=" + str + ", Source=" + str2 + ", Format=" + str3 + ", Unit=" + str4 + ", Value=" + d10 + " " + str5);
    }

    @Override // n7.b
    public void initialize() {
        d3.g.f64387a.log("DummyAnalytics", "Khởi tạo Analytics & Remote Config (Giả lập)");
    }
}
