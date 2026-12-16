ALTER TABLE place_job_run ADD COLUMN provider VARCHAR NOT NULL DEFAULT 'TOUR_API';
ALTER TABLE place_job_run ALTER COLUMN provider DROP DEFAULT;
COMMENT ON COLUMN place_job_run.provider IS '정기 수집·적재 또는 재처리를 실행한 공급원 코드';
