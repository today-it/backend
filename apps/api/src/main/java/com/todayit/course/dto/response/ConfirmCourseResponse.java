package com.todayit.course.dto.response;

import com.todayit.course.entity.CourseStatus;
import com.todayit.course.entity.CourseVisibility;
import com.todayit.course.service.model.ConfirmCourseResult;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 코스 최종 확정 응답 DTO입니다.
 *
 * @param courseId 확정된 코스 식별자
 * @param title 생성 및 저장된 코스 제목
 * @param themes 선택 및 저장된 콘셉트 목록 (최대 2개)
 * @param courseSummary 생성 및 저장된 코스 소개글
 * @param status 확정 후 코스 상태 (ACTIVE)
 * @param visibility 설정된 공개 범위
 * @param confirmedAt 확정 및 저장 완료 시각
 * @param beforeVisit 방문 전 유의사항 목록 (최대 5개, 없으면 빈 배열)
 */
@Schema(description = "코스 최종 확정 응답")
public record ConfirmCourseResponse(
    @Schema(description = "확정된 코스 식별자입니다.", example = "101") int courseId,
    @Schema(description = "생성 및 저장된 코스 제목입니다 (40자 이내).", example = "성수 카페 외 1곳 코스") String title,
    @Schema(description = "허용 콘셉트 내에서 선택된 콘셉트 목록입니다 (최대 2개).", example = "[\"로맨틱\", \"감성적\"]")
        List<String> themes,
    @Schema(
            description = "생성 및 저장된 코스 소개글입니다 (350자 이내).",
            example = "성수 카페 -> 서울숲 순서로 둘러보는 데이트 코스입니다.")
        String courseSummary,
    @Schema(description = "확정 후 코스 상태입니다.", example = "ACTIVE") CourseStatus status,
    @Schema(description = "요청한 공개 범위입니다.", example = "PUBLIC") CourseVisibility visibility,
    @Schema(description = "확정 및 저장 완료 시각입니다.", example = "2026-11-15T10:30:00")
        LocalDateTime confirmedAt,
    @Schema(description = "방문 전 유의사항 목록입니다 (최대 5개, 각 100자 이내, 없으면 빈 배열).", example = "[]")
        List<String> beforeVisit) {

  /**
   * 콘셉트 목록과 방문 전 유의사항 목록을 방어적으로 복사합니다.
   *
   * @param courseId 확정된 코스 식별자
   * @param title 생성 및 저장된 코스 제목
   * @param themes 선택 및 저장된 콘셉트 목록
   * @param courseSummary 생성 및 저장된 코스 소개글
   * @param status 확정 후 코스 상태
   * @param visibility 설정된 공개 범위
   * @param confirmedAt 확정 및 저장 완료 시각
   * @param beforeVisit 방문 전 유의사항 목록
   */
  public ConfirmCourseResponse {
    themes = themes == null ? List.of() : List.copyOf(themes);
    beforeVisit = beforeVisit == null ? List.of() : List.copyOf(beforeVisit);
  }

  /**
   * 서비스 결과 모델로부터 응답 DTO를 생성합니다.
   *
   * @param result 코스 최종 확정 결과 모델
   * @return 코스 최종 확정 응답 DTO
   */
  public static ConfirmCourseResponse from(ConfirmCourseResult result) {
    return new ConfirmCourseResponse(
        result.courseId(),
        result.title(),
        result.themes(),
        result.courseSummary(),
        result.status(),
        result.visibility(),
        result.confirmedAt(),
        result.beforeVisit());
  }
}
