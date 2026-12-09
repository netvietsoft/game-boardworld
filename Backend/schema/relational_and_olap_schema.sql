-- ============================================================================
-- NEXTAI BOARD WORLD (technology.nextai.boardworld v1.65)
-- RELATIONAL (OLTP) & OLAP STAR-SCHEMA DATABASE SPECIFICATION
-- Brand Ecosystem: next, nextai, next.ai, nextai.solution, nextai.technology, nextai.global
-- ============================================================================

PRAGMA foreign_keys = ON;

-- ============================================================================
-- PART 1: RELATIONAL OLTP TABLES (Operational Store)
-- ============================================================================

CREATE TABLE IF NOT EXISTS boardgame_catalog (
    game_id INTEGER PRIMARY KEY,
    game_code TEXT NOT NULL UNIQUE,
    num_code TEXT NOT NULL,
    title_vi TEXT NOT NULL,
    title_en TEXT NOT NULL,
    category TEXT NOT NULL,
    players_supported TEXT NOT NULL,
    engine_type TEXT NOT NULL,
    screen_class TEXT NOT NULL,
    ai_algorithm TEXT NOT NULL,
    rules_summary TEXT NOT NULL,
    icon_path TEXT NOT NULL,
    is_active INTEGER NOT NULL DEFAULT 1,
    nextai_namespace TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS player_game_stats (
    game_code TEXT PRIMARY KEY,
    is_favorite INTEGER NOT NULL DEFAULT 0,
    match_played_count INTEGER NOT NULL DEFAULT 0,
    win_count INTEGER NOT NULL DEFAULT 0,
    total_play_time_sec REAL NOT NULL DEFAULT 0.0,
    selected_difficulty INTEGER NOT NULL DEFAULT 1,
    elo_rating INTEGER NOT NULL DEFAULT 1200,
    high_score INTEGER NOT NULL DEFAULT 0,
    current_streak INTEGER NOT NULL DEFAULT 0,
    best_streak INTEGER NOT NULL DEFAULT 0,
    last_played_at TEXT,
    FOREIGN KEY (game_code) REFERENCES boardgame_catalog(game_code)
);

CREATE TABLE IF NOT EXISTS iap_products (
    product_sku TEXT PRIMARY KEY,
    nextai_constant TEXT NOT NULL,
    product_type TEXT NOT NULL,
    token_amount INTEGER NOT NULL DEFAULT 0,
    grants_no_ads INTEGER NOT NULL DEFAULT 1,
    price_usd REAL NOT NULL,
    ui_label TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS ad_unit_configs (
    ad_unit_id TEXT PRIMARY KEY,
    network_provider TEXT NOT NULL,
    platform TEXT NOT NULL,
    ad_format TEXT NOT NULL,
    role_in_ladder TEXT NOT NULL,
    is_test_key INTEGER NOT NULL DEFAULT 1,
    fixed_floor_us_cpm REAL NOT NULL DEFAULT 1.50,
    fixed_floor_row_cpm REAL NOT NULL DEFAULT 0.80
);

CREATE TABLE IF NOT EXISTS remote_config_params (
    param_key TEXT PRIMARY KEY,
    param_value TEXT NOT NULL,
    value_type TEXT NOT NULL,
    description TEXT NOT NULL,
    updated_at TEXT NOT NULL
);

-- ============================================================================
-- PART 2: OLAP STAR-SCHEMA (Analytical Warehouse)
-- ============================================================================

CREATE TABLE IF NOT EXISTS dim_date (
    date_id INTEGER PRIMARY KEY,
    full_date TEXT NOT NULL UNIQUE,
    day_of_week INTEGER NOT NULL,
    day_name TEXT NOT NULL,
    is_weekend INTEGER NOT NULL,
    month INTEGER NOT NULL,
    quarter INTEGER NOT NULL,
    year INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS dim_game (
    game_key INTEGER PRIMARY KEY,
    game_code TEXT NOT NULL UNIQUE,
    title_en TEXT NOT NULL,
    category TEXT NOT NULL,
    engine_type TEXT NOT NULL,
    supports_multiplayer INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS dim_geo (
    geo_key INTEGER PRIMARY KEY AUTOINCREMENT,
    country_iso TEXT NOT NULL UNIQUE,
    region_group TEXT NOT NULL,
    tier INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS dim_device_profile (
    device_key INTEGER PRIMARY KEY AUTOINCREMENT,
    device_model TEXT NOT NULL,
    os_version TEXT NOT NULL,
    screen_resolution TEXT NOT NULL,
    ram_gb REAL NOT NULL
);

CREATE TABLE IF NOT EXISTS fact_game_session (
    session_id INTEGER PRIMARY KEY AUTOINCREMENT,
    date_id INTEGER NOT NULL,
    game_key INTEGER NOT NULL,
    geo_key INTEGER NOT NULL,
    device_key INTEGER NOT NULL,
    session_uuid TEXT NOT NULL UNIQUE,
    duration_seconds INTEGER NOT NULL,
    mode_played TEXT NOT NULL,
    ai_difficulty INTEGER NOT NULL,
    outcome TEXT NOT NULL,
    tokens_consumed INTEGER NOT NULL DEFAULT 0,
    hints_used INTEGER NOT NULL DEFAULT 0,
    FOREIGN KEY (date_id) REFERENCES dim_date(date_id),
    FOREIGN KEY (game_key) REFERENCES dim_game(game_key),
    FOREIGN KEY (geo_key) REFERENCES dim_geo(geo_key),
    FOREIGN KEY (device_key) REFERENCES dim_device_profile(device_key)
);

CREATE TABLE IF NOT EXISTS fact_ad_impression (
    impression_id INTEGER PRIMARY KEY AUTOINCREMENT,
    date_id INTEGER NOT NULL,
    geo_key INTEGER NOT NULL,
    ad_unit_id TEXT NOT NULL,
    ad_format TEXT NOT NULL,
    network_provider TEXT NOT NULL,
    ecpm_usd REAL NOT NULL,
    estimated_revenue_usd REAL NOT NULL,
    completed_view INTEGER NOT NULL DEFAULT 1,
    FOREIGN KEY (date_id) REFERENCES dim_date(date_id),
    FOREIGN KEY (geo_key) REFERENCES dim_geo(geo_key),
    FOREIGN KEY (ad_unit_id) REFERENCES ad_unit_configs(ad_unit_id)
);

-- Indices for OLAP slicing
CREATE INDEX IF NOT EXISTS idx_fact_session_game_date ON fact_game_session(game_key, date_id);
CREATE INDEX IF NOT EXISTS idx_fact_ad_date_format ON fact_ad_impression(date_id, ad_format);
