# AGENTS.md — HIẾN PHÁP DÀNH CHO TẤT CẢ AI AGENT (CANONICAL RUNTIME LAW)

> **Chuẩn áp dụng:** Development Workspace Standard V2.1.2  
> **Dự án:** Board World (`com.boardworld` v1.65)  
> **Nguồn Meta-Standard:** `E:\Decompiler\GAME\OFFLINE\com.boardworld\VAN-HANH\Development_Workspace_Standard_V2.1_Design_Gated 29-9-2026.txt`  

---

## 1. THỨ TỰ KHỞI ĐỘNG BẮT BUỘC (START PROTOCOL)

Mọi AI Agent trước khi thực hiện bất kỳ thao tác nào trong dự án BẮT BUỘC thực hiện đúng thứ tự 18 bước:

1. Đọc `README.md`.
2. Đọc `AGENTS.md` (file này).
3. Đọc `Docs/rules.md`.
4. Đọc `PROJECT_ERROR.md` và tìm theo module, tag, error signature, dependency của task.
5. Đọc `ACQUIREMENTS.md` và áp dụng các entry `VALIDATED` / `STANDARD` liên quan.
6. Đọc tài liệu Kiến trúc liên quan trong `Docs/Architecture/` và `Docs/ADR/`.
7. Đọc SPEC và Task Record của task trong `.ai/tasks/` hoặc `VAN-HANH/NHIEM-VU/`.
8. Kiểm tra `.ai/locks.json`.
9. Kiểm tra `git status`.
10. Kiểm tra branch/worktree đang làm việc.
11. Không sửa file ngoài phạm vi (`files_allowed`) của task.
12. Không bắt đầu code nếu chưa hiểu rõ `acceptance_criteria`.
13. Được phép sử dụng mã nguồn, cấu trúc và tài nguyên đã decompile từ `E:\Decompiler\GAME\OFFLINE\com.boardworld\SOURCE`.
14. Được phép sử dụng các thư viện khai báo trong `LIBRARY.MD`.
15. Chỉ bắt buộc comment/Javadoc/docstring cho public API, business rule phức tạp, thuật toán AI/vật lý khó hiểu, security-critical logic và quyết định không hiển nhiên (giải thích **WHY**, contract và risk, không lặp lại **WHAT**).
16. Đọc và cập nhật `UPDATETODOS.md` cùng `Tasksrequiring.md`.
17. Thiết lập bộ nhớ vận hành: `PROJECT_MEMORY.md` lưu bối cảnh hiện hành; `TASK_LOG.md` ghi tiến độ task; `PROJECT_ERROR.md` và `ACQUIREMENTS.md` lưu tri thức bền vững.
18. Trước khi kết thúc task, đánh giá và cập nhật `PROJECT_ERROR.md` / `ACQUIREMENTS.md`, nộp báo cáo tại `VAN-HANH/AGENT-BAO-CAO/` theo đúng định dạng `<Agent_X>- Name_<Bao-cao-so-x>` và vượt qua 6 Cổng Phản Biện của **Agent 13** tại `VAN-HANH/PHAN-BIEN/`.

---

## 2. 24 LUẬT CỨNG (HARD RULES)

1. Không bao giờ sửa code/config/data khi chưa có `TASK ID` (hoặc `INCIDENT ID` khi hotfix khẩn cấp).
2. Không bao giờ sửa file ngoài phạm vi task được giao.
3. Không bao giờ sửa file đang bị khóa trong `.ai/locks.json`.
4. Không bao giờ commit trực tiếp vào nhánh `main`.
5. Không bao giờ sửa kết quả kỳ vọng của test chỉ để làm test "xanh".
6. Không bao giờ xóa test đang fail.
7. Không bao giờ skip/disable test khi chưa có phê duyệt rõ ràng.
8. Không bao giờ tắt lint, typecheck hoặc security scan.
9. Không bao giờ cài thêm thư viện ngoài `LIBRARY.MD` khi chưa có lý do và ADR.
10. Không bao giờ thay đổi kiến trúc khi chưa có ADR.
11. Không bao giờ thay đổi database schema khi chưa có migration và rollback.
12. Không bao giờ làm lộ secret, private key, token trong code, log hoặc project memory.
13. Không bao giờ tự động chạy lệnh Git hủy diệt (`git reset --hard`, `git clean -fd`).
14. Không bao giờ `git push --force`.
15. Luôn chạy kiểm chứng (`verify.sh` / `run_all_verifications.py`) trước khi checkpoint commit.
16. Luôn cập nhật trạng thái task và `UPDATETODOS.md`.
17. Luôn cập nhật `Docs/Changelog/CHANGELOG.md` cho các thay đổi có ý nghĩa.
18. Luôn tạo hồ sơ bàn giao (`.ai/handoffs/`) trước khi kết thúc phiên làm việc.
19. Dừng vòng lặp tự sửa lỗi (Loop Guard) sau tối đa 5 lần thử (`max_fix_cycles: 5`).
20. Không bao giờ đoán hoặc bịa đặt trạng thái dự án; phải kiểm tra code/docs/state thực tế. Tuyệt đối cấm báo cáo láo.
21. Luôn đọc `PROJECT_ERROR.md` và `ACQUIREMENTS.md` trước khi lập kế hoạch hoặc sửa code.
22. Không bao giờ đánh dấu lỗi là `RESOLVED` khi chưa có phép kiểm chứng lặp lại được và cơ chế phòng ngừa (guardrail).
23. Luôn cập nhật tri thức dự án bền vững trong cùng đợt thay đổi khi phát hiện lỗi hoặc bài học có giá trị tái sử dụng.
24. Mọi tuyên bố hoàn thành trong quá trình tái dựng Game/App phải phân biệt rõ `OBSERVED`, `INFERRED`, `NEW_DESIGN` và phải vượt qua kiểm toán đối kháng 6 cổng của **Agent 13**.

---

## 3. THỨ TỰ ƯU TIÊN KHI XUNG ĐỘT (PRECEDENCE)

1. Security / Legal / Compliance hiện hành & Chỉ đạo của Chủ tịch Tony.
2. Meta-Standard tại `VAN-HANH/Development_Workspace_Standard_V2.1_Design_Gated 29-9-2026.txt`.
3. `AGENTS.md` và `Docs/rules.md`.
4. Approved ADR / Contract / Spec / Human-Approved Design (`DESIGN-0001`).
5. Test và hành vi đã xác minh trên phiên bản hiện tại.
6. `ACQUIREMENTS.md` (`STANDARD` / `VALIDATED`) và `PROJECT_ERROR.md` (`RESOLVED`).
