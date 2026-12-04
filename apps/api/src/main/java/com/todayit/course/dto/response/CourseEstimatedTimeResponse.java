package com.todayit.course.dto.response;

import com.todayit.course.service.model.CourseEstimatedTimeResult;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

/**
 * 코스 예상시간 조회 응답 DTO입니다.
 *
 * @param totalStayMinutes 저장된 방문별 체류시간 합계(분), 미입력·미확정 시 null
 * @param totalTravelMinutes 저장된 장소 간 이동시간 합계(분), 미확인 시 null
 * @param estimatedTotalMinutes 총 예상시간(체류시간 + 이동시간, 분), 미확정 시 null
 * @param basedOnVersion 예상시간이 기준하는 코스 버전
 * @param calculatedAt 예상시간 계산 시각, 미계산 시 null
 * @param expiresAt 예상시간 만료 시각, 미계산 시 null
 */
@Schema(description = "코스 예상시간 조회 응답")
public record CourseEstimatedTimeResponse(
    @Schema(
            description = "저장된 방문별 체류시간 합계(분)입니다. 방문 장소가 없거나 체류시간이 미입력된 장소가 있으면 null입니다.",
            example = "120",
            nullable = true)
        Integer totalStayMinutes,
    @Schema(
            description = "저장된 장소 간 이동시간 합계(분)입니다. 미확인 상태이면 null이며 0분으로 대체하지 않습니다.",
            example = "25",
            nullable = true)
        Integer totalTravelMinutes,
    @Schema(
            description =
                "총 예상시간(체류시간 합계 + 이동시간 합계, 분)입니다. 필수 값이 미입력·미확인이면 null이며, 만료된 값은 참고용으로 기존 값을 표시합니다.",
            example = "145",
            nullable = true)
        Integer estimatedTotalMinutes,
    @Schema(description = "예상시간이 기준하는 코스 버전입니다.", example = "2") long basedOnVersion,
    @Schema(
            description = "예상시간이 계산된 시각입니다. 미계산 상태이면 null입니다.",
            example = "2026-11-15T10:05:00",
            nullable = true)
        LocalDateTime calculatedAt,
    @Schema(
            description = "예상시간 캐시 만료 시각입니다. 미계산 상태이면 null입니다.",
            example = "2026-11-16T10:05:00",
            nullable = true)
        LocalDateTime expiresAt) {

  /**
   * 서비스 결과 모델로부터 응답 DTO를 생성합니다.
   *
   * @param result 코스 예상시간 조회 결과 모델
   * @return 코스 예상시간 조회 응답 DTO
   */
  public static CourseEstimatedTimeResponse from(CourseEstimatedTimeResult result) {
    return new CourseEstimatedTimeResponse(
        result.totalStayMinutes(),
        result.totalTravelMinutes(),
        result.estimatedTotalMinutes(),
        result.basedOnVersion(),
        result.calculatedAt(),
        result.expiresAt());
  }
}
