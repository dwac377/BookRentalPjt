-- 기존 db_library에서 도서 등록일 컬럼이 b_lag_date인 경우 한 번만 실행한다.
ALTER TABLE db_library.tbl_book RENAME COLUMN b_lag_date TO b_reg_date;
