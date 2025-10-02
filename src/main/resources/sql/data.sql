INSERT INTO board (title, content) VALUES ('한국', '첫 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('햔국', '두 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('중국', '세 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('일본', '네 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('딸기', '다섯 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('오렌지', '여섯 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('오롄지', '일곱 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('한국', '첫 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('햔국', '두 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('중국', '세 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('일본', '네 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('딸기', '다섯 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('오렌지', '여섯 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('오롄지', '일곱 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('한국', '첫 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('햔국', '두 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('중국', '세 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('일본', '네 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('딸기', '다섯 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('오렌지', '여섯 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('오롄지', '일곱 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('한국', '첫 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('햔국', '두 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('중국', '세 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('일본', '네 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('딸기', '다섯 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('오렌지', '여섯 번째 게시글 내용');
INSERT INTO board (title, content) VALUES ('오롄지', '일곱 번째 게시글 내용');


INSERT INTO weather_info (region_code, weather_code) VALUES ('11', 'SU'); -- 서울 맑음
INSERT INTO weather_info (region_code, weather_code) VALUES ('26', 'RN'); -- 부산 비

INSERT INTO favorite_menu (menu_id, user_id, order_index)
VALUES ('2311', 'admin', '1'),
       ('2312', 'admin', '2'),
       ('2313', 'test', '1');



-- 대분류 메뉴 삽입
INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES (2000, '통계 분석', '/statistics', NULL, 1, TRUE);


-- 통계 분석 중분류 메뉴 삽입
INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
       (2100, '장비 수집 정보', '/equipment-collection/vds', 2000, 2, TRUE),
       (2200, '장비 운영 정보', '/equipment-operation', 2000, 2, TRUE),
       (2300, '장비 제어', '/equipment-control', 2000, 2, FALSE),
       (2400, '장비 교통 정보', '/equipment-traffic', 2000, 2, TRUE),
       (2500, '보고서', '/report', 2000, 2, TRUE),
       (2600, '모니터링', '/monitoring', 2000, 2, TRUE);


-- 소분류 메뉴 삽입
-- [장비 수집 정보]
INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
       (2110, 'VDS 정보1', '/vds', 2100, 3, TRUE),
       (2120, 'DSRC 정보2', '/dsrc', 2100, 3, TRUE),
       (2130, 'AVC 정보3', '/avc', 2100, 3, TRUE),
       (2150, '상세 분석4', '/detail', 2100, 3, TRUE)
;


-- [장비 운영 정보]
INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2210, '통신 가동률 통계', '/communication-availability', 2200, 3, TRUE),
    (2220, '데이터 가동률 통계', '/data-availability', 2200, 3, TRUE),
    (2230, '상태항목 통계', '/status-category', 2200, 3, TRUE)
;

-- [장비 제어]
INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2310, '장비제어이력', '/hist', 2300, 3, FALSE)
;

-- [장비 교통 정보]
INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2410, '교통분석', '/equipment-traffic', 2400, 3, TRUE),
    (2420, '돌발정보', '/equipment-traffic', 2400, 3, TRUE)
;

-- [보고서]
INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2510, '교통정보', '/MAKE_URL', 2500, 3, TRUE),
    (2520, '교통현황 상황보고', '/MAKE_URL', 2500, 3, TRUE),
    (2530, 'VMS 운영', '/MAKE_URL', 2500, 3, TRUE),
    (2540, 'VDS 정보', '/MAKE_URL', 2500, 3, TRUE)
;

-- [모니터링]
INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2610, 'VDS 모니터링', '/MAKE_URL', 2600, 3, TRUE),
    (2620, 'AVC 모니터링', '/MAKE_URL', 2600, 3, TRUE),
    (2630, 'DSRC 모니터링', '/MAKE_URL', 2600, 3, TRUE)
;

-- 소메뉴 아래 - 실제 메뉴
-- [VDS]
INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2111, '원시 데이터', '/equipment-collection/vds', 2110, 4, TRUE),
    (2112, '시간대별 소통정보', '/equipment-collection/vds/traffic-info-by-time', 2110, 4, TRUE),
    (2113, '일/요일/월별 소통정보', '/equipment-collection/vds/traffic-info-by-day-week-month', 2110, 4, TRUE),
    (2114, '램프 교통량 정보', '/equipment-collection/vds/ramp-traffic-info', 2110, 4, TRUE),
    (2115, 'VDS 집중관리', '/equipment-collection/vds/vds-focus-management', 2110, 4, TRUE)
;

-- [DSRC]
INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2121, '원시 데이터', '/equipment-collection/dsrc', 2120, 4, TRUE),
    (2122, '시간대별 소통정보', '/equipment-collection/dsrc/traffic-info-by-time', 2120, 4, TRUE),
    (2123, '일/요일/월별 소통정보', '/equipment-collection/dsrc/traffic-info-by-day-week-month', 2120, 4, TRUE)
;

-- [AVC]
INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2131, '일자별 원시자료', '/equipment-collection/avc', 2130, 4, TRUE),
    (2132, '시간대/차로/차종별 통계', '/equipment-collection/avc/statistics', 2130, 4, TRUE),
    (2133, 'AVC 일마감 조회', '/equipment-collection/avc/daily-closure', 2130, 4, TRUE)
;

-- [상세분석]
INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2151, 'DSRC-VDS 비교', '/equipment-collection/detail/dsrc-vds-compare', 2150, 4, TRUE),
    (2152, 'VDS 교통량분석', '/equipment-collection/detail/traffic-analyze', 2150, 4, TRUE),
    (2153, 'VDS 교통량 상세분석', '/equipment-collection/detail/deep-traffic-analyze', 2150, 4, TRUE),
    (2154, '휴게소 체류시간', '/equipment-collection/detail/rest-area-dwell-time', 2150, 4, TRUE),
    (2155, 'JC단위방향 이용률', '/equipment-collection/detail/jc-directioanl-usage-rate', 2150, 4, TRUE)
;



INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2211, '통신가동이력(지사/노선별)', '/equipment-operation/communication-availability/branch', 2210, 4, TRUE),
    (2212, '통신가동이력(시설물별)', '/equipment-operation/communication-availability/facility', 2210, 4, TRUE)
;

INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2221, '데이터 가동이력(지사/노선별)', '/equipment-operation/data-availability/branch', 2220, 4, TRUE),
    (2222, '데이터 가동이력(시설물별)', '/equipment-operation/data-availability/facility', 2220, 4, TRUE)
;

INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2231, '설비상태 항목 통계(지사/노선별)', '/equipment-operation/status-category/branch', 2230, 4, TRUE),
    (2232, '설비상태 항목 통계(시설물별)', '/equipment-operation/status-category/facility', 2230, 4, TRUE)
;



INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2311, 'VMS', '/equipment-control', 2310, 4, TRUE),
    (2312, 'LCS', '/test', 2310, 4, TRUE),
    (2313, '비상방송', '/test', 2310, 4, TRUE),
    (2314, '긴급전화', '/branch', 2310, 4, TRUE),
    (2315, '원클릭', '/line', 2310, 4, TRUE),
    (2316, '터널 프로세스', '/facility', 2310, 4, TRUE),
    (2317, '진입차단표지판', '/facility', 2310, 4, TRUE)
;


INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2411, '국도소통정보', '/MAKE_URL', 2410, 4, TRUE),
    (2412, '콘존단위 정체변환 전망', '/MAKE_URL', 2410, 4, TRUE)
;

INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2421, '유형별 돌발정보', '/MAKE_URL', 2420, 4, TRUE),
    (2422, '문자정보', '/MAKE_URL', 2420, 4, TRUE),
    (2423, '정체 돌발분석', '/MAKE_URL', 2420, 4, TRUE),
    (2424, '역주행분석', '/MAKE_URL', 2420, 4, TRUE)
;


INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2511, '유고상황 처리일지', '/MAKE_URL', 2510, 4, TRUE),
    (2512, '각길 가변차로제 운영일지', '/MAKE_URL', 2510, 4, TRUE),
    (2513, '문자정보 이력조회(건별)', '/MAKE_URL', 2510, 4, TRUE)
;

INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2521, '이시각 교통현황 보고서', '/MAKE_URL', 2520, 4, TRUE),
    (2522, '일일교통 상황보고', '/MAKE_URL', 2520, 4, TRUE),
    (2523, '고속도로 상황보고', '/MAKE_URL', 2520, 4, TRUE)
;


INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2531, 'VMS 홍보문안 표출이력', '/MAKE_URL', 2530, 4, TRUE)
;

INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2541, 'VDS 가공데이터 비교', '/MAKE_URL', 2540, 4, TRUE)
;


INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2611, 'VDS 이상장비 조회', '/MAKE_URL', 2610, 4, TRUE),
    (2612, 'VDS 품질지표 분석', '/MAKE_URL', 2610, 4, TRUE),
    (2613, 'VDS 이상장비 교통량 분석', '/MAKE_URL', 2610, 4, TRUE)
;

INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2621, 'AVC 이상증상 모니터링', '/MAKE_URL', 2620, 4, TRUE),
    (2622, 'AVC 품질지표 분석', '/MAKE_URL', 2620, 4, TRUE)
;

INSERT INTO menu_new (menu_id, menu_name, url, parent_id, level, is_used)
VALUES
    (2631, 'DSRC 이상장비 품질지표 분석', '/MAKE_URL', 2630, 4, TRUE)
;

INSERT INTO attfl_mgmt (attfl_id, mgmt_type, use_yn, rgst_dttm)
VALUES ('FILE001', 'DEFAULT', 'Y', CURRENT_TIMESTAMP);

INSERT INTO attfl_mgmt (attfl_id, mgmt_type, use_yn, rgst_dttm)
VALUES ('FILE002', 'DEFAULT', 'Y', CURRENT_TIMESTAMP);

INSERT INTO attfl_mgmt (attfl_id, mgmt_type, use_yn, rgst_dttm)
VALUES ('FILE003', 'DEFAULT', 'Y', CURRENT_TIMESTAMP);


INSERT INTO attfl_mgmt_detl (
    attfl_id, attfl_seq, file_mgmt_type, file_mgmt_detl_type,
    file_save_path, save_file_nm, ortx_file_nm,
    file_type_info, attfl_istc, use_yn, rgst_dttm
) VALUES (
             'FILE001', 1, 'TYPE_A', 'SUB_TYPE_A',
             '/images/common/', 'test.png', 'weather_sunny.png',
             'image/png', 'ETC_INFO_001', 'Y', CURRENT_TIMESTAMP
         );

INSERT INTO attfl_mgmt_detl (
    attfl_id, attfl_seq, file_mgmt_type, file_mgmt_detl_type,
    file_save_path, save_file_nm, ortx_file_nm,
    file_type_info, attfl_istc, use_yn, rgst_dttm
) VALUES (
             'FILE002', 2, 'TYPE_A', 'SUB_TYPE_A',
             '/images/common/', 'weather_sunny.png', 'weather_sunny.png',
             'image/png', 'ETC_INFO_001', 'Y', CURRENT_TIMESTAMP
         );

INSERT INTO attfl_mgmt_detl (
    attfl_id, attfl_seq, file_mgmt_type, file_mgmt_detl_type,
    file_save_path, save_file_nm, ortx_file_nm,
    file_type_info, attfl_istc, use_yn, rgst_dttm
) VALUES (
             'FILE003', 3, 'TYPE_A', 'SUB_TYPE_A',
             '/images/common/', 'weather_rainy.png', 'weather_rainy.png',
             'image/png', 'ETC_INFO_001', 'Y', CURRENT_TIMESTAMP
         );
